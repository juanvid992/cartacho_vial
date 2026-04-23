
package com.gestion.proyectos.repositorio;

import com.gestion.proyectos.modelo.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;

// Esta interfaz se encarga de comunicarse con la base de datos
// JpaRepository ya trae métodos como guardar, listar y eliminar
public interface ProyectoRepositorio extends JpaRepository<Proyecto, Long> {
}
