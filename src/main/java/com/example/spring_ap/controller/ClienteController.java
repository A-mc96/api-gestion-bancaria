package com.example.spring_ap.controller;

import com.example.spring_ap.entities.Cliente;
import com.example.spring_ap.entities.Cuenta;
import com.example.spring_ap.entities.Plan;
import com.example.spring_ap.repository.ClienteRepository;
import com.example.spring_ap.repository.CuentaRepositorio;
import com.example.spring_ap.repository.PlanRepositorio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class ClienteController {

    private ClienteRepository clienteRepository;
    private CuentaRepositorio cuentaRepository;
    private PlanRepositorio planRepository;

    public ClienteController(ClienteRepository clienteRepository, CuentaRepositorio cuentaRepository, PlanRepositorio planRepository) {
        this.clienteRepository = clienteRepository;
        this.cuentaRepository = cuentaRepository;
        this.planRepository = planRepository;
    }

    // Buscar un cliente por su ID
    @GetMapping("/cliente/{id}")
    public ResponseEntity<Object> findById(@PathVariable Long id) {
        if (clienteRepository.findById(id) != null) {
            return ResponseEntity.ok(clienteRepository.findById(id));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe una cuenta ese id");
        }
    }

    // Obtener el cliente asociado a una cuenta
    @GetMapping("/cliente-by-cuenta/{idCuenta}")
    public ResponseEntity<Object> findClienteByCuenta(@PathVariable Long idCuenta) {
        Optional<Cuenta> cuentaOptional = cuentaRepository.findById(idCuenta);

        if (cuentaOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existe una cuenta con ese id");
        }

        Cliente cliente = cuentaOptional.get().getCliente();
        if (cliente == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("La cuenta no tiene un cliente asociado");
        }

        return ResponseEntity.ok(cliente);
    }

    // Buscar clientes asociados a un plan
    @GetMapping("/clientes-by-plan/{idPlan}")
    public ResponseEntity<Object> findClientesByPlan(@PathVariable Long idPlan) {
        Optional<Plan> planOptional = planRepository.findById(idPlan);
        if (planOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existe un plan con ese id");
        }

        List<Cliente> clientes = planOptional.get().getClientes();
        if (clientes == null || clientes.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No hay clientes asociados a este plan");
        }

        return ResponseEntity.ok(clientes);
    }

    // Buscar clientes por nombre exacto (sensible a mayúsculas y minúsculas)
    @GetMapping("/clientes-by-nombre/{nombre}")
    public ResponseEntity<Object> findByNombre(@PathVariable String nombre){
        List<Cliente> clientes = clienteRepository.findByNombre(nombre);

        if (clientes == null || clientes.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No hay clientes con ese nombre");
        }

        return ResponseEntity.ok(clientes);
    }

    // Buscar clientes por nombre o apellido ordenados por apellido ascendente
    @GetMapping("/clientes-by-nombre-or-apellido/{nombreApellido}")
    public ResponseEntity<Object> findByNombreOrApellidoOrderByApellidoAsc(@PathVariable String nombreApellido){
        List<Cliente> clientes = clienteRepository.findByNombreOrApellidoOrderByApellidoAsc(nombreApellido, nombreApellido );

        if (clientes == null || clientes.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No hay clientes con ese nombre o apellido");
        }

        return ResponseEntity.ok(clientes);
    }

    // Buscar clientes cuyo apellido contenga la cadena indicada (ignorando mayúsculas/minúsculas)
    @GetMapping("/clientes-by-apellido-like/{apellido}")
    public ResponseEntity<Object> findByApellidoContainingIgnoreCase(@PathVariable String apellido) {
        List<Cliente> clientes = clienteRepository.findByApellidoContainingIgnoreCase(apellido);

        if (clientes == null || clientes.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No hay clientes cuyo apellido contenga: " + apellido);
        }

        return ResponseEntity.ok(clientes);
    }

    // Obtener el cliente más joven
    @GetMapping("/cliente-mas-joven")
    public ResponseEntity<Object> findClienteMasJoven() {
        Optional<Cliente> clienteOptional = clienteRepository.findFirstByOrderByEdadAsc();

        if (clienteOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No hay clientes registrados");
        }

        return ResponseEntity.ok(clienteOptional.get());
    }

    // Obtener los 3 clientes de mayor edad
    @GetMapping("/3-clientes-mayores")
    public ResponseEntity<Object> findTop3ByOrderByEdadDesc() {
        List<Cliente> clientes = clienteRepository.findTop3ByOrderByEdadDesc();

        if (clientes.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No hay clientes registrados");
        }

        return ResponseEntity.ok(clientes);
    }

    // Consultas JPQL

    // Buscar clientes cuyo nombre o apellido contenga la cadena indicada (ignorando mayúsculas/minúsculas)
    @GetMapping("/clientes-by-nombre-or-apellido-like/{nombreApellido}")
    public ResponseEntity<Object> findByNombreOrApellidoLike(@PathVariable String nombreApellido) {
        List<Cliente> clientes = clienteRepository.findByNombreOrApellidoLike(nombreApellido);

        if (clientes == null || clientes.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No hay clientes cuyo nombre o apellido contenga: " + nombreApellido);
        }

        return ResponseEntity.ok(clientes);
    }

    // Buscar clientes mayores de 18 años cuyo nombre o apellido contenga la cadena indicada
    @GetMapping("/clientes-by-nombre-or-apellido-like-mayor-18/{nombreApellido}")
    public ResponseEntity<Object> findByNombreOrApellidoLikeAndMayorde18(@PathVariable String nombreApellido) {
        List<Cliente> clientes = clienteRepository.findByNombreOrApellidoLikeAndMayorde18(nombreApellido);

        if (clientes == null || clientes.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No hay clientes cuyo nombre o apellido contenga: " + nombreApellido);
        }

        return ResponseEntity.ok(clientes);
    }

}