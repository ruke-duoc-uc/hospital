package com.datos.hospital.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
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
    @Column(unique = true, length = 13, nullable = false)
    private String run;
    @Column(nullable = false)


}
