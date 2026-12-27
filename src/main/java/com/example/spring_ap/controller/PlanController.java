package com.example.spring_ap.controller;

import com.example.spring_ap.entities.Cliente;
import com.example.spring_ap.entities.Plan;
import com.example.spring_ap.repository.ClienteRepository;
import com.example.spring_ap.repository.PlanRepositorio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class PlanController {

    private ClienteRepository clienteRepository;
    private PlanRepositorio planRepository;

    public PlanController(ClienteRepository clienteRepository, PlanRepositorio planRepositorio) {
        this.clienteRepository = clienteRepository;
        this.planRepository = planRepositorio;
    }

    // Asociar un plan a un cliente
    @GetMapping("/cliente-plan/add/{idCliente}/{idPlan}")
    public ResponseEntity<Object> addClientePlan(@PathVariable Long idCliente, @PathVariable Long idPlan ) {
        if (clienteRepository.existsById(idCliente))  {
            if (planRepository.existsById(idPlan)){
                Optional<Cliente> clienteOptional = clienteRepository.findById(idCliente);
                Optional<Plan> planOptional = planRepository.findById(idPlan);

                Cliente cliente = clienteOptional.get();
                Plan plan =planOptional.get();

                cliente.getPlanes().add(plan);
                clienteRepository.save(cliente);
                Map<String, String> map = Map.ofEntries(
                        Map.entry("message","successfully added"),
                        Map.entry("cliente_id", idCliente.toString()),
                        Map.entry("plan_id", idPlan.toString())
                );
                return ResponseEntity.ok(map);

            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No existe un plan con ese id");
            }

        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe un cliente con ese id");


        }
    }

    // Desasociar un plan de un cliente
    @GetMapping("/cliente-plan/remove/{idCliente}/{idPlan}")
    public ResponseEntity<Object> removeClientePlan(@PathVariable Long idCliente, @PathVariable Long idPlan) {
        Optional<Cliente> clienteOptional = clienteRepository.findById(idCliente);
        if (clienteOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existe un cliente con ese id");
        }

        Optional<Plan> planOptional = planRepository.findById(idPlan);
        if (planOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existe un plan con ese id");
        }

        Cliente cliente = clienteOptional.get();
        Plan plan = planOptional.get();

        cliente.getPlanes().remove(plan);
        clienteRepository.save(cliente);

        Map<String, String> map = Map.ofEntries(
                Map.entry("message", "successfully removed"),
                Map.entry("cliente_id", idCliente.toString()),
                Map.entry("plan_id", idPlan.toString())
        );
        return ResponseEntity.ok(map);
    }

    // Obtener los planes asociados a un cliente
    @GetMapping("/planes-by-cliente/{idCliente}")
    public ResponseEntity<Object> findPlanesbyCliente(@PathVariable Long idCliente) {
        Optional<Cliente> clienteOptional = clienteRepository.findById(idCliente);
        if (clienteOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existe un cliente con ese id");
        }

        List<Plan> planes = clienteOptional.get().getPlanes();
        if (planes == null || planes.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No hay planes asociados a este cliente");
        }

        return ResponseEntity.ok(planes);
    }

}