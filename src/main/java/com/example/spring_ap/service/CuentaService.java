package com.example.spring_ap.service;

import com.example.spring_ap.entities.Cuenta;

import java.util.List;

// Capa de servicio para Cuentas: ejemplo de separación de lógica de negocio respecto al controlador
// (a diferencia de otros módulos del proyecto)
public interface CuentaService {

    List<Cuenta> findAll();

    Cuenta findOneById(Long id);

    Cuenta create(Cuenta cuenta);

    Cuenta update(Cuenta cuenta);

    boolean delete(Long id);

}