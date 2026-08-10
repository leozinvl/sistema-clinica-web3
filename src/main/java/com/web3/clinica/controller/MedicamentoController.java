package com.web3.clinica.controller;

import com.web3.clinica.model.Medicamento;
import com.web3.clinica.repository.MedicamentoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/medicamentos")
public class MedicamentoController {

    private final MedicamentoRepository medicamentoRepository;

    public MedicamentoController(MedicamentoRepository medicamentoRepository) {
        this.medicamentoRepository = medicamentoRepository;
    }

    @GetMapping
    public String listar(Model model) {

        model.addAttribute(
                "medicamentos",
                medicamentoRepository.listarTodos()
        );

        return "medicamentos/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {

        model.addAttribute(
                "medicamento",
                new Medicamento()
        );

        return "medicamentos/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Medicamento medicamento) {

        medicamentoRepository.salvar(medicamento);

        return "redirect:/medicamentos";
    }

    @GetMapping("/editar/{codigo}")
    public String editar(
            @PathVariable Integer codigo,
            Model model) {

        Medicamento medicamento =
                medicamentoRepository.buscarPorCodigo(codigo);

        model.addAttribute(
                "medicamento",
                medicamento
        );

        return "medicamentos/editar";
    }

    @PostMapping("/atualizar")
    public String atualizar(@ModelAttribute Medicamento medicamento) {

        medicamentoRepository.atualizar(medicamento);

        return "redirect:/medicamentos";
    }

    @GetMapping("/excluir/{codigo}")
    public String excluir(@PathVariable Integer codigo) {

        medicamentoRepository.excluir(codigo);

        return "redirect:/medicamentos";
    }
}
