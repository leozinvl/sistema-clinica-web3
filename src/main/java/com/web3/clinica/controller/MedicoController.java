package com.web3.clinica.controller;

import com.web3.clinica.model.Medico;
import com.web3.clinica.repository.MedicoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/medicos")
public class MedicoController {

    private final MedicoRepository medicoRepository;

    public MedicoController(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }

    @GetMapping
    public String listar(Model model) {

        model.addAttribute(
                "medicos",
                medicoRepository.listarTodos()
        );

        return "medicos/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {

        model.addAttribute(
                "medico",
                new Medico()
        );

        return "medicos/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Medico medico) {

        medicoRepository.salvar(medico);

        return "redirect:/medicos";
    }

    @GetMapping("/editar/{crm}")
    public String editar(
            @PathVariable String crm,
            Model model) {

        Medico medico = medicoRepository.buscarPorCrm(crm);

        model.addAttribute("medico", medico);

        return "medicos/editar";
    }

    @PostMapping("/atualizar")
    public String atualizar(@ModelAttribute Medico medico) {

        medicoRepository.atualizar(medico);

        return "redirect:/medicos";
    }

    @GetMapping("/excluir/{crm}")
    public String excluir(
            @PathVariable String crm,
            RedirectAttributes redirectAttributes) {

        try {
            medicoRepository.excluir(crm);

            redirectAttributes.addFlashAttribute(
                    "sucesso",
                    "Médico excluído com sucesso!"
            );

        } catch (DataIntegrityViolationException e) {

            redirectAttributes.addFlashAttribute(
                    "erro",
                    "Não é possível excluir este médico, pois ele possui consultas cadastradas."
            );
        }

        return "redirect:/medicos";
    }
}
