package com.example.ejemplo_spring_conf.web.controller;

import com.example.ejemplo_spring_conf.domain.repository.EmpleadoRepository;
import com.example.ejemplo_spring_conf.domain.service.EmpleadoService;
import com.example.ejemplo_spring_conf.persistence.entity.Empleado;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/empleados")
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    public EmpleadoController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Empleado> getById(@PathVariable int id) throws Exception {
        Optional<Empleado> empleado = this.empleadoService.findById(id);
        return empleado.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/dao/{id}")
    public ResponseEntity<Empleado> getByIdByDaoImpl(@PathVariable int id) throws Exception {
        Optional<Empleado> empleado = this.empleadoService.findByIdByDaoImpl(id);
        return empleado.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/memory/{id}")
    public ResponseEntity<Empleado> getByIdByMemory(@PathVariable int id) throws Exception {
        Optional<Empleado> empleado = this.empleadoService.findByIdByMemory(id);
        return empleado.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // LISTAR

    @GetMapping
    public ResponseEntity<List<Empleado>> getAll() throws Exception {
        List<Empleado> empleados = this.empleadoService.findAll();
        return ResponseEntity.ok(empleados);
    }

    @GetMapping("/dao")
    public ResponseEntity<List<Empleado>> getAllByDaoImpl() throws Exception {
        List<Empleado> empleados = this.empleadoService.findAllByDaoImpl();
        return ResponseEntity.ok(empleados);
    }

    @GetMapping("/memory")
    public ResponseEntity<List<Empleado>> getAllByMemory() throws Exception {
        List<Empleado> empleados = this.empleadoService.findAllByMemory();
        return ResponseEntity.ok(empleados);
    }

    @PostMapping
    public ResponseEntity<Empleado> addEmpleado(
        @RequestBody Empleado empleado
    ) throws Exception {
        Empleado empleadoAgregado = this.empleadoService.insert(empleado);
        return ResponseEntity.status(HttpStatus.CREATED).body(empleadoAgregado);
    }

    @PutMapping
    public ResponseEntity<Void> updateEmpleado(
        @RequestBody Empleado empleado
    ) throws Exception {
        int filaActualizada = empleadoService.update(empleado);
        if (filaActualizada != 1) return ResponseEntity.notFound().build();
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) throws Exception {
        int filaEliminada = this.empleadoService.delete(id);
        if (filaEliminada != 1) return ResponseEntity.notFound().build();
        return ResponseEntity.ok().build();
    }

}
