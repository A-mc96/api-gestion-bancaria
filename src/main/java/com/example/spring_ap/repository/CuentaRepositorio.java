package com.example.spring_ap.repository;

import com.example.spring_ap.entities.Cuenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface CuentaRepositorio extends JpaRepository<Cuenta, Long> {

    // Buscar cuentas asociadas a clientes cuyo apellido contenga la cadena indicada (JPQL)
    @Query("SELECT cu FROM Cuenta cu JOIN cu.cliente cl WHERE LOWER(cl.apellido) LIKE LOWER(CONCAT('%', ?1, '%'))")
    List<Cuenta> findCuentasByApellidoClienteJPQL(String apellido);
}