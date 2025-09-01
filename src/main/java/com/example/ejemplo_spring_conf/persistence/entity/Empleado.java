package com.example.ejemplo_spring_conf.persistence.entity;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class Empleado {
    private Integer id;
    private String nombres;
    private String apellidos;
    private Float salario;

    public Empleado() {
    }

    public Empleado(String nombres, String apellidos, Float salario) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.salario = salario;
    }

    public Empleado(Integer id, String nombres, String apellidos, Float salario) {
        this.id = id;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "id=" + id +
                ", nombres='" + nombres + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", salary=" + salario +
                '}';
    }
}
