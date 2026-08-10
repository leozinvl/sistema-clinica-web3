package com.web3.clinica.controller;

import com.web3.clinica.model.Consulta;
import com.web3.clinica.repository.ConsultaRepository;
import com.web3.clinica.repository.MedicoRepository;
import com.web3.clinica.repository.PacienteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/consultas")
public class ConsultaController {

    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    public ConsultaController(
            ConsultaRepository consultaRepository,
            PacienteRepository pacienteRepository,
            MedicoRepository medicoRepository) {

        this.consultaRepository = consultaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
    }

    @GetMapping
    public String listar(Model model) {

        model.addAttribute(
                "consultas",
                consultaRepository.listarTodas()
        );

        return "consultas/lista";
    }

    @GetMapping("/nova")
    public String nova(Model model) {

        model.addAttribute(
                "consulta",
                new Consulta()
        );

        model.addAttribute(
                "pacientes",
                pacienteRepository.listarTodos()
        );

        model.addAttribute(
                "medicos",
                medicoRepository.listarTodos()
        );

        return "consultas/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(
            @ModelAttribute Consulta consulta,
            @RequestParam String pacienteCpf,
            @RequestParam String medicoCrm) {

        consultaRepository.salvar(
                consulta,
                pacienteCpf,
                medicoCrm
        );

        return "redirect:/consultas";
    }
}