package com.datos.hospital.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
@Entity
@Getter
@Setter
@Table(name = "paciente")
public class Paciente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    /*Column hace de comunicador entre los atributos de java y la base de
      datos. Permite aplicar cambios de metadatos (no se a que se refiere) y
      aplicar reglas a los atibutos ingresados  */
    //El run es unico para cada persona, por ende el atributo debe ser unico
    //Ademas no puede estar vacio se debe escribir con puntos, guion y digito verificador,
    @Column(name = "run",unique = true, length = 13, nullable = false)
    private String run;

    @Column(name = "nombre",nullable = false)
    private String nombre;

    @Column(name = "apellido",nullable = false)
    private String apellido;

    @Column(name = "fechaNacimiento",nullable = false)
    private Date fechaNacimiento;

    @Column(name = "correo",nullable = false)
    private String correo;

    public Paciente() {
    }
    //Hago el constructor sin lombok para adaptarlo manualmente, es este caso no incluyo "id"
    public Paciente(String run, String nombre, String apellido, Date fechaNacimiento, String correo) {
        this.run = run;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.correo = correo;
    }
}
