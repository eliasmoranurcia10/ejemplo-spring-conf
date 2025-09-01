package com.example.ejemplo_spring_conf.domain.dao;

import com.example.ejemplo_spring_conf.persistence.entity.Empleado;

import java.util.List;
import java.util.Optional;

public interface EmpleadoDao {
    Optional<Empleado> findById(int id) throws Exception;
    List<Empleado> findAll() throws Exception;
    Empleado insert(Empleado e) throws Exception;
    int update(Empleado e) throws Exception;
    int delete(int id) throws Exception;
}
