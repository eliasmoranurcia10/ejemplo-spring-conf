package com.example.ejemplo_spring_conf.domain.repository;

import com.example.ejemplo_spring_conf.persistence.entity.Empleado;

import java.util.List;
import java.util.Optional;

public interface EmpleadoRepository {
    Optional<Empleado> findById(int id) throws Exception;
    List<Empleado> findAll() throws Exception;
    Empleado insert(Empleado empleado) throws Exception;
    int update(Empleado empleado) throws Exception;
    int delete(int id) throws Exception;
}
