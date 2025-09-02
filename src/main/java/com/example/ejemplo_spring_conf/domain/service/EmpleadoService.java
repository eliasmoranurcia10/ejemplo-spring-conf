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

    private final EmpleadoRepository empleadoRepositoryDefault;
    private final EmpleadoRepository daoImplEmpleado;
    private final EmpleadoRepository memoryEmpleado;

    public EmpleadoService(
        EmpleadoRepository empleadoRepositoryDefault,
        @Qualifier("daoImplEmpleadoRepo") EmpleadoRepository daoImplEmpleado,
        @Qualifier("memoryEmpleadoRepo") EmpleadoRepository memoryEmpleado
    )
    {
        this.empleadoRepositoryDefault = empleadoRepositoryDefault;
        this.daoImplEmpleado = daoImplEmpleado;
        this.memoryEmpleado = memoryEmpleado;
    }

    // Encontrar por Id--------------------------------

    public Optional<Empleado> findById(int id) throws Exception {
        return empleadoRepositoryDefault.findById(id);
    }

    public Optional<Empleado> findByIdByDaoImpl(int id) throws Exception {
        return daoImplEmpleado.findById(id);
    }

    public Optional<Empleado> findByIdByMemory(int id) throws Exception {
        return memoryEmpleado.findById(id);
    }

    // listar ---------------------------------------------------

    public List<Empleado> findAll() throws Exception {
        return empleadoRepositoryDefault.findAll();
    }

    public List<Empleado> findAllByDaoImpl() throws Exception {
        return daoImplEmpleado.findAll();
    }

    public List<Empleado> findAllByMemory() throws Exception {
        return memoryEmpleado.findAll();
    }

    // insertar ------------------------------------------

    public Empleado insert(Empleado empleado) throws Exception {
        return empleadoRepositoryDefault.insert(empleado);
    }

    public int update(Empleado empleado) throws Exception {
        return empleadoRepositoryDefault.update(empleado);
    }

    public int delete(int id) throws Exception {
        return empleadoRepositoryDefault.delete(id);
    }
}
