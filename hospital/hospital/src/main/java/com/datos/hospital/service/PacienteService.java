package com.datos.hospital.service;

import com.datos.hospital.model.Paciente;
import com.datos.hospital.repository.PacienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {
    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }
    public List<Paciente> listarTodos(){
        return pacienteRepository.findAll();
    }
    public Paciente guardar(Paciente paciente){
        return pacienteRepository.save(paciente);
    }
    public Paciente buscarPorNombre(String nombre){
        return pacienteRepository.findByNombre(nombre);
    }
}
