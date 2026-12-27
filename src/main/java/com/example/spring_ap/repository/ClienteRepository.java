package com.example.spring_ap.repository;

import com.example.spring_ap.entities.Cliente;
import com.example.spring_ap.entities.Cuenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    // Buscar clientes por nombre exacto
    List<Cliente> findByNombre(String nombre);

    // Buscar clientes por nombre o apellido exacto ordenados por apellido ascendente
    List<Cliente> findByNombreOrApellidoOrderByApellidoAsc(String nombre, String apellido);

    // Buscar clientes cuyo apellido contenga la cadena indicada (sin distinguir mayúsculas/minúsculas)
    List<Cliente> findByApellidoContainingIgnoreCase(String apellido);

    // Obtener el cliente con menor edad
    Optional<Cliente> findFirstByOrderByEdadAsc();

    // Obtener los 3 clientes con mayor edad
    List<Cliente> findTop3ByOrderByEdadDesc();

    // Buscar clientes cuyo nombre o apellido contenga la cadena indicada (JPQL)
    @Query("select c from Cliente c where lower(c.nombre) like lower(concat('%', ?1, '%')) or lower(c.apellido) like lower(concat('%', ?1, '%'))")
    List<Cliente> findByNombreOrApellidoLike(String nombreApellido);

    // Buscar clientes mayores de 18 años cuyo nombre o apellido contenga la cadena indicada ordenados por apellido y nombre (JPQL)
    @Query("select c from Cliente c where c.edad >= 18 and (lower(c.nombre) like lower(concat('%', ?1, '%')) or lower(c.apellido) like lower(concat('%', ?1, '%'))) order by c.apellido asc, c.nombre asc")
    List<Cliente> findByNombreOrApellidoLikeAndMayorde18(String nombreApellido);

}