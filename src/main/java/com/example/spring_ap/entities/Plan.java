package com.example.spring_ap.entities;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "plan")
public class Plan implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    private String nombre;
    private Integer valoracion;

    @ManyToMany(mappedBy = "planes")
    private List<Cliente> clientes = new ArrayList<>();

    public Plan() {
    }

    public Plan(Integer id, String nombre, Integer valoracion) {
        this.id = id;
        this.nombre = nombre;
        this.valoracion = valoracion;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getValoracion() {
        return valoracion;
    }

    public void setValoracion(Integer valoracion) {
        this.valoracion = valoracion;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public void setClientes(List<Cliente> clientes) {
        this.clientes = clientes;
    }


    @Override
    public String toString() {
        return "Plan{" +
                "valoracion=" + valoracion +
                ", nombre='" + nombre + '\'' +
                ", id=" + id +
                '}';
    }
}