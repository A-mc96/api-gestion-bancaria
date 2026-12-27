package com.example.spring_ap.entities;




import jakarta.persistence.*;

        import java.io.Serializable;

@Entity
@Table(name = "cuentas")
public class Cuenta implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name="codigo")
    private String codigo;

    @Column(name="saldo")
    private int saldo;

    @ManyToOne
    private Cliente cliente;

    public Cuenta() {
    }

    public Cuenta(Long id, String codigo, int saldo) {
        this.id = id;
        this.codigo = codigo;
        this.saldo = saldo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getSaldo() {
        return saldo;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "Cuenta{" +
                "id=" + id +
                ", codigo='" + codigo + '\'' +
                ", saldo=" + saldo +
                '}';
    }
}