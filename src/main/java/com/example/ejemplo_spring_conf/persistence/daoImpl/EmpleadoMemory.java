package com.example.ejemplo_spring_conf.persistence.daoImpl;

import com.example.ejemplo_spring_conf.domain.repository.EmpleadoRepository;
import com.example.ejemplo_spring_conf.persistence.entity.Empleado;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository("memoryEmpleadoRepo")
public class EmpleadoMemory implements EmpleadoRepository {

    private final List<Empleado> empleados;

    public EmpleadoMemory() {
        empleados = new ArrayList<>();
        empleados.add(new Empleado(1, "Juan", "Bernal", 2500F));
        empleados.add(new Empleado(2, "Ana", "Torres", 2000F));
        empleados.add(new Empleado(3, "Luis", "Millones", 3500F));
        empleados.add(new Empleado(4, "Erick", "Elera", 2560F));
        empleados.add(new Empleado(5, "Nataniel", "Sanchez", 2665F));
        empleados.add(new Empleado(6, "José", "Quiroga", 6560F));
    }

    @Override
    public Optional<Empleado> findById(int id) throws Exception {
        return empleados.stream()
                .filter(e -> e.getId() == id)
                .findFirst();
    }

    @Override
    public List<Empleado> findAll() throws Exception {
        return empleados;
    }

    @Override
    public Empleado insert(Empleado empleado) throws Exception {
        empleados.add(empleado);
        return findById(empleado.getId()).get();
    }

    @Override
    public int update(Empleado empleado) throws Exception {
        int empleadoActualizado = 0;
        for (Empleado value : empleados) {
            if (empleado.getId() == value.getId()) {
                value.setNombres(empleado.getNombres());
                value.setApellidos(empleado.getApellidos());
                value.setSalario(empleado.getSalario());
                empleadoActualizado = 1;
                break;
            }
        }
        return empleadoActualizado;
    }

    @Override
    public int delete(int id) throws Exception {
        int eliminado = 0;

        for (int i = 0; i < empleados.size(); i++) {
            if(empleados.get(i).getId() == id) {
                empleados.remove(i);
                eliminado = 1;
                break;
            }
        }

         return eliminado;
    }
}
