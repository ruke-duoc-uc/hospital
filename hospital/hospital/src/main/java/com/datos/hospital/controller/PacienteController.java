package com.datos.hospital.controller;

import com.datos.hospital.model.Paciente;
import com.datos.hospital.service.PacienteService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class PacienteController {

    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @GetMapping
    public List<Paciente> listarTodos(){
        return pacienteService.listarTodos();
    }

    @PostMapping("/guardar")
    public Paciente guardar(Paciente paciente){
        return pacienteService.guardar(paciente);
    }

    @GetMapping("/nombre/{nombre}")
    public Paciente buscarPorNombre(@PathVariable String nombre){
        return pacienteService.buscarPorNombre(nombre);
    }
}
