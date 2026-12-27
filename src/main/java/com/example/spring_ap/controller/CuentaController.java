package com.example.spring_ap.controller;


import com.example.spring_ap.entities.Cliente;
import com.example.spring_ap.entities.Cuenta;
import com.example.spring_ap.repository.ClienteRepository;
import com.example.spring_ap.repository.CuentaRepositorio;
import com.example.spring_ap.service.CuentaService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class CuentaController {
    private CuentaRepositorio repository;
    private CuentaService cuentaService;
    private ClienteRepository clienteRepository;


    public CuentaController(CuentaRepositorio repository, CuentaService cuentaService, ClienteRepository clienteRepository) {
        this.repository = repository;
        this.cuentaService = cuentaService;
        this.clienteRepository = clienteRepository;
    }

    // Obtener todas las cuentas
    @GetMapping("/cuentas")
    public List<Cuenta> findAll() {
        List<Cuenta> cuentas = cuentaService.findAll();
        return cuentas;
    }

    // Buscar una cuenta por su ID
    @GetMapping("/cuenta/{id}")
    public ResponseEntity<Object> findById(@PathVariable Long id) {
        if (cuentaService.findOneById(id) != null) {
            return ResponseEntity.ok(cuentaService.findOneById(id));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe una cuenta ese id");
        }
    }

    // Crear una nueva cuenta
    @PostMapping("/cuentaPost")
    public ResponseEntity<Object> create(@RequestBody Cuenta cuenta, @RequestHeader HttpHeaders headers) {
        System.out.println("User-Agent: " + headers.get("User-Agent"));
        System.out.println("Content-Type: " + headers.get("Content-T"));
        if (cuenta.getId() != null) {
            return ResponseEntity.<Cuenta>badRequest().body("ERROR: Debes enviar datos de una cuenta sin la id");

        } else {

            Cuenta newCuenta = cuentaService.create(cuenta);
            return ResponseEntity.ok(newCuenta);
        }


    }

    // Actualizar una cuenta existente por su ID
    @PutMapping("/updateCuenta/{id}")
    public ResponseEntity<Object> update(@PathVariable Long id, @RequestBody Cuenta cuenta) {
        cuenta.setId(id);
        Cuenta result = cuentaService.update(cuenta);

        if (result == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe una cuenta con ese id");
        }
        return ResponseEntity.ok(result);
    }


    // Eliminar una cuenta por su ID
    @DeleteMapping("/cuenta/{id}")

    public ResponseEntity<Object> delete(@PathVariable Long id) {

        if (!cuentaService.delete(id)) {
            return ResponseEntity.<Cuenta>badRequest().body("ERROR: No se encuentra ninguna cuenta con ese id, y por tanto no se puede borrar");
        } else {

            return ResponseEntity.noContent().build();
        }
    }


    // Buscar las cuentas asociadas a un cliente por su ID
    @GetMapping("/cuentas-by-cliente/{idCliente}")
    public ResponseEntity<Object> findCuentaByCliente(@PathVariable Long idCliente) {
        Optional<Cliente> clienteOptional = clienteRepository.findById(idCliente);
        if (clienteOptional.isEmpty()) {
            return ResponseEntity.badRequest().body("No hay ningun cliente con ese id");
        }
        List<Cuenta> cuentas = clienteOptional.get().getCuentas();

        if (cuentas == null || cuentas.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No hay cuentas asociadas a este cliente");
        }

        return ResponseEntity.ok(cuentas);
    }

    // Buscar cuentas de clientes cuyo apellido contenga la cadena indicada (JPQL)
    @GetMapping("/cuentas-by-cliente-apellido-like/{apellido}")
    public ResponseEntity<Object> findCuentasByApellidoClienteJPQL(@PathVariable String apellido) {
        List<Cuenta> cuentas = repository.findCuentasByApellidoClienteJPQL(apellido);

        if (cuentas == null || cuentas.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No hay clientes cuyo nombre o apellido contenga: " + apellido + " O el Cliente en particular no tine niguna cuenta asociada");
        }

        return ResponseEntity.ok(cuentas);
    }


}