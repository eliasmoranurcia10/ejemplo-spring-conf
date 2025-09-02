package com.example.ejemplo_spring_conf.domain.service;

import com.example.ejemplo_spring_conf.domain.repository.EmpleadoRepository;
import com.example.ejemplo_spring_conf.persistence.daoImpl.EmpleadoDaoImpl;
import com.example.ejemplo_spring_conf.persistence.entity.Empleado;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;

    public EmpleadoService(@Qualifier("empleadoDaoImpl") EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    public Optional<Empleado> findById(int id) throws Exception {
        return empleadoRepository.findById(id);
    }

    public List<Empleado> findAll() throws Exception {
        return empleadoRepository.findAll();
    }

    public Empleado insert(Empleado empleado) throws Exception {
        return empleadoRepository.insert(empleado);
    }

    public int update(Empleado empleado) throws Exception {
        return empleadoRepository.update(empleado);
    }

    public int delete(int id) throws Exception {
        return empleadoRepository.delete(id);
    }
}
