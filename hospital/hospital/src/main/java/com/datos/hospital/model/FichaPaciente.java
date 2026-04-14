package com.datos.hospital.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="fichaPaciente")
public class FichaPaciente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    //LOS NOMBRES NUMERICOS SON DIFICILES DE ENTENDER
    //CAMBIAR A NOMBRES AUTO-EXPLICATIVOS
    @Column(name="datosPersonales", nullable = false, length = 100)
    private String datosPersonales;
    @Column(name="datosPersonales2", nullable = false, length = 100)
    private String datosPersonales2;
    @Column(name="datosPersonales3", nullable = false, length = 100)
    private String datosPersonales3;
    @Column(name="datosPersonales4", nullable = false, length = 100)
    private String datosPersonales4;
    @Column(name="datosPersonales5", nullable = false, length = 100)
    private String datosPersonales5;

    public FichaPaciente() {
    }

    public FichaPaciente(String datosPersonales, String datosPersonales2, String datosPersonales3, String datosPersonales4, String datosPersonales5) {
        this.datosPersonales = datosPersonales;
        this.datosPersonales2 = datosPersonales2;
        this.datosPersonales3 = datosPersonales3;
        this.datosPersonales4 = datosPersonales4;
        this.datosPersonales5 = datosPersonales5;
    }
}