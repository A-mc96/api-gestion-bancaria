package com.example.spring_ap.component;

import com.example.spring_ap.entities.Cliente;
import com.example.spring_ap.entities.Cuenta;
import com.example.spring_ap.entities.Plan;
import com.example.spring_ap.repository.ClienteRepository;
import com.example.spring_ap.repository.CuentaRepositorio;
import com.example.spring_ap.repository.PlanRepositorio;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeed implements ApplicationRunner {

    private final CuentaRepositorio cuentaRepositorio;
    private final ClienteRepository clienteRepositorio;
    private final PlanRepositorio planRepositorio;

    public DataSeed(
            CuentaRepositorio cuentaRepositorio,
            ClienteRepository clienteRepositorio,
            PlanRepositorio planRepositorio
    ) {
        this.cuentaRepositorio = cuentaRepositorio;
        this.clienteRepositorio = clienteRepositorio;
        this.planRepositorio = planRepositorio;
    }

    @Override
    public void run(ApplicationArguments args) {
        // Carga de clientes
        Cliente cli1 = new Cliente(null, "Alfonso", "Candeal", 88);
        Cliente cli2 = new Cliente(null,"Maria", "Gomez", 25);
        Cliente cli3 = new Cliente(null,"Iker", "Shunlder", 35);
        Cliente cli4 = new Cliente(null, "Guzman", "Garriga", 11);
        Cliente cli5 = new Cliente(null, "Marta", "Perez", 17);
        Cliente cli6 = new Cliente(null, "Zoe", "Perez", 23);
        Cliente cli7 = new Cliente(null, "Andrea", "Perez", 13);
        Cliente cli8 = new Cliente(null, "Andrea", "Auxili", 17);
        Cliente cli9 = new Cliente(null, "Andrea", "Zurriaga", 89);

        // Carga de cuentas
        Cuenta cta1 = new Cuenta(null, "RTFX300", 12000);
        Cuenta cta2 = new Cuenta(null, "GFH200", 4500);
        Cuenta cta3 = new Cuenta(null, "FGH852", 505);

        // Asociar cuentas y clientes
        cta1.setCliente(cli1);
        cta2.setCliente(cli1);
        cta3.setCliente(cli3);

        // Carga de planes
        Plan p1 = new Plan(null, "Plan ahorros", 7);
        Plan p2 = new Plan(null, "Plan pensiones", 5);
        Plan p3 = new Plan(null, "Plan Golden", 5);

        // Asociar planes a clientes
        cli1.getPlanes().add(p1);
        cli2.getPlanes().add(p3);
        cli3.getPlanes().add(p1);
        cli2.getPlanes().add(p1);
        cli4.getPlanes().add(p2);

        // Guardar planes
        planRepositorio.save(p1);
        planRepositorio.save(p2);
        planRepositorio.save(p3);

        //Guardamos clientes
        clienteRepositorio.save(cli1);
        clienteRepositorio.save(cli2);
        clienteRepositorio.save(cli3);
        clienteRepositorio.save(cli4);
        clienteRepositorio.save(cli5);
        clienteRepositorio.save(cli6);
        clienteRepositorio.save(cli7);
        clienteRepositorio.save(cli8);
        clienteRepositorio.save(cli9);

        //Guardamos cuentas
        cuentaRepositorio.save(cta1);
        cuentaRepositorio.save(cta2);
        cuentaRepositorio.save(cta3);
    }
}