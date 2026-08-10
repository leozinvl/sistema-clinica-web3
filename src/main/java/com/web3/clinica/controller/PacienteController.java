package com.web3.clinica.controller;

import com.web3.clinica.model.Paciente;
import com.web3.clinica.repository.PacienteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteRepository pacienteRepository;

    public PacienteController(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }


    @GetMapping
    public String listar(Model model) {

        model.addAttribute(
                "pacientes",
                pacienteRepository.listarTodos()
        );

        return "pacientes/lista";
    }


    @GetMapping("/novo")
    public String novo(Model model) {

        model.addAttribute(
                "paciente",
                new Paciente()
        );

        return "pacientes/formulario";
    }


    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Paciente paciente) {

        pacienteRepository.salvar(paciente);

        return "redirect:/pacientes";
    }


    @GetMapping("/editar/{cpf}")
    public String editar(
            @PathVariable String cpf,
            Model model) {

        Paciente paciente =
                pacienteRepository.buscarPorCpf(cpf);

        model.addAttribute(
                "paciente",
                paciente
        );

        return "pacientes/editar";
    }


    @PostMapping("/atualizar")
    public String atualizar(@ModelAttribute Paciente paciente) {

        pacienteRepository.atualizar(paciente);

        return "redirect:/pacientes";
    }


    @GetMapping("/excluir/{cpf}")
    public String excluir(
            @PathVariable String cpf,
            RedirectAttributes redirectAttributes) {

        try {
            pacienteRepository.excluir(cpf);

            redirectAttributes.addFlashAttribute(
                    "sucesso",
                    "Paciente excluído com sucesso!"
            );

        } catch (DataIntegrityViolationException e) {

            redirectAttributes.addFlashAttribute(
                    "erro",
                    "Não é possível excluir este paciente, pois ele possui consultas cadastradas."
            );
        }

        return "redirect:/pacientes";
    }
}
