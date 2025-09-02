package com.example.ejemplo_spring_conf.persistence.daoImpl;

import com.example.ejemplo_spring_conf.domain.repository.EmpleadoRepository;
import com.example.ejemplo_spring_conf.persistence.entity.Empleado;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class EmpleadoMemory implements EmpleadoRepository {
    @Override
    public Optional<Empleado> findById(int id) throws Exception {
        return Optional.of(new Empleado(1,"Elias","Moran", 4512.0F));
    }

    @Override
    public List<Empleado> findAll() throws Exception {
        // Crear lista
        List<Empleado> empleados = new ArrayList<>();

        // Agregar empleados
        empleados.add(new Empleado(1, "Juan", "Developer", 2500F));
        empleados.add(new Empleado(2, "Ana", "Tester", 2000F));
        empleados.add(new Empleado(3, "Luis", "Manager", 3500F));
        return empleados;
    }

    @Override
    public Empleado insert(Empleado e) throws Exception {
        return new Empleado(1, "Juan", "Toriba", 2500F);
    }

    @Override
    public int update(Empleado e) throws Exception {
        return 0;
    }

    @Override
    public int delete(int id) throws Exception {
        return 0;
    }
}
