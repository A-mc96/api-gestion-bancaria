package com.example.spring_ap.service;

import com.example.spring_ap.entities.Cuenta;
import com.example.spring_ap.repository.CuentaRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Implementación de CuentaService: encapsula el acceso al repositorio para Cuentas como alternativa a llamarlo
// directo desde el controlador
@Service
public class CuentaServiceImpl implements CuentaService {

    private CuentaRepositorio cuentaRepository;

    public CuentaServiceImpl(CuentaRepositorio cuentaRepository) {
        this.cuentaRepository = cuentaRepository;
    }

    @Override
    public List<Cuenta> findAll() {
        return cuentaRepository.findAll();
    }

    @Override
    public Cuenta findOneById(Long id) {
        Optional<Cuenta> cuentaOpt = cuentaRepository.findById(id);

        if (cuentaOpt.isPresent()) {
            return cuentaOpt.get();
        } else {
            return null;

        }

    }

    @Override
    public Cuenta create(Cuenta cuenta) {
        return cuentaRepository.save(cuenta);

    }

    @Override
    public Cuenta update(Cuenta cuenta) {
        if (!cuentaRepository.existsById(cuenta.getId())) {
            return null;
        } else {

            return cuentaRepository.save(cuenta);
        }
    }

    @Override
    public boolean delete(Long id) {
        if (cuentaRepository.existsById(id)) {
            cuentaRepository.deleteById(id);
            return true;
        } else {

            return false;
        }

    }

}