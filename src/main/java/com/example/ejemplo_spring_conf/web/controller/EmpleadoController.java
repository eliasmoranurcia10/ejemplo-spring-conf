package com.example.ejemplo_spring_conf.web.controller;

import com.example.ejemplo_spring_conf.domain.dao.EmpleadoDao;
import com.example.ejemplo_spring_conf.persistence.entity.Empleado;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/empleados")
public class EmpleadoController {

    private final EmpleadoDao empleadoDao;

    public EmpleadoController(EmpleadoDao empleadoDao) {
        this.empleadoDao = empleadoDao;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Empleado> getById(@PathVariable int id) throws Exception {
        Optional<Empleado> empleado = this.empleadoDao.findById(id);
        return empleado.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Empleado>> getAll() throws Exception {
        List<Empleado> empleados = this.empleadoDao.findAll();
        return ResponseEntity.ok(empleados);
    }

    @PostMapping
    public ResponseEntity<Empleado> addEmpleado(
        @RequestBody Empleado empleado
    ) throws Exception {
        Empleado empleadoAgregado = this.empleadoDao.insert(empleado);
        return ResponseEntity.status(HttpStatus.CREATED).body(empleadoAgregado);
    }

    @PutMapping
    public ResponseEntity<Void> updateEmpleado(
        @RequestBody Empleado empleado
    ) throws Exception {
        int filaActualizada = empleadoDao.update(empleado);
        if (filaActualizada != 1) return ResponseEntity.notFound().build();
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) throws Exception {
        int filaEliminada = this.empleadoDao.delete(id);
        if (filaEliminada != 1) return ResponseEntity.notFound().build();
        return ResponseEntity.ok().build();
    }

}
