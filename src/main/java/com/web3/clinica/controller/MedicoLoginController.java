package com.web3.clinica.controller;

import com.web3.clinica.model.Medico;
import com.web3.clinica.model.Consulta;
import com.web3.clinica.model.Prontuario;
import com.web3.clinica.model.Receituario;
import com.web3.clinica.model.ItemReceituario;
import com.web3.clinica.repository.ReceituarioRepository;
import com.web3.clinica.repository.ItemReceituarioRepository;
import com.web3.clinica.repository.MedicamentoRepository;
import com.web3.clinica.repository.ConsultaRepository;
import com.web3.clinica.repository.MedicoRepository;
import com.web3.clinica.repository.ProntuarioRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/area-medico")
public class MedicoLoginController {

    private final MedicoRepository medicoRepository;
    private final ConsultaRepository consultaRepository;
    private final ProntuarioRepository prontuarioRepository;
    private final ReceituarioRepository receituarioRepository;
    private final ItemReceituarioRepository itemReceituarioRepository;
    private final MedicamentoRepository medicamentoRepository;

    public MedicoLoginController(
            MedicoRepository medicoRepository,
            ConsultaRepository consultaRepository,
            ProntuarioRepository prontuarioRepository,
            ReceituarioRepository receituarioRepository,
            ItemReceituarioRepository itemReceituarioRepository,
            MedicamentoRepository medicamentoRepository) {

        this.medicoRepository = medicoRepository;
        this.consultaRepository = consultaRepository;
        this.prontuarioRepository = prontuarioRepository;
        this.receituarioRepository = receituarioRepository;
        this.itemReceituarioRepository = itemReceituarioRepository;
        this.medicamentoRepository = medicamentoRepository;
    }


    @GetMapping("/login")
    public String login() {
        return "medico-area/login";
    }


    @PostMapping("/login")
    public String autenticar(
            @RequestParam String crm,
            @RequestParam String senha,
            HttpSession session,
            Model model) {

        Medico medico =
                medicoRepository.autenticar(crm, senha);

        if (medico == null) {

            model.addAttribute(
                    "erro",
                    "CRM ou senha inválidos."
            );

            return "medico-area/login";
        }

        session.setAttribute(
                "medicoLogado",
                medico
        );

        return "redirect:/area-medico";
    }


    @GetMapping
    public String inicio(
            HttpSession session,
            Model model) {

        Medico medico =
                (Medico) session.getAttribute("medicoLogado");

        if (medico == null) {
            return "redirect:/area-medico/login";
        }

        model.addAttribute(
                "medico",
                medico
        );

        model.addAttribute(
                "consultas",
                consultaRepository.listarPendentesPorMedico(
                        medico.getCrm()
                )
        );

        return "medico-area/inicio";
    }


    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/area-medico/login";
    }

    @GetMapping("/consulta/{codigo}")
    public String visualizarConsulta(
            @PathVariable Integer codigo,
            HttpSession session,
            Model model) {

        Medico medico =
                (Medico) session.getAttribute("medicoLogado");

        if (medico == null) {
            return "redirect:/area-medico/login";
        }

        Consulta consulta =
                consultaRepository.buscarPorCodigo(codigo);


        if (!consulta.getMedico().getCrm().equals(medico.getCrm())) {
            return "redirect:/area-medico";
        }

        model.addAttribute(
                "consulta",
                consulta
        );

        model.addAttribute(
                "prontuario",
                new Prontuario()
        );

        return "medico-area/consulta";
    }

    @PostMapping("/prontuario/salvar")
    public String salvarProntuario(
            @ModelAttribute Prontuario prontuario,
            @RequestParam Integer consultaCodigo,
            HttpSession session) {

        Medico medico =
                (Medico) session.getAttribute("medicoLogado");

        if (medico == null) {
            return "redirect:/area-medico/login";
        }

        Consulta consulta =
                consultaRepository.buscarPorCodigo(consultaCodigo);

        if (!consulta.getMedico().getCrm().equals(medico.getCrm())) {
            return "redirect:/area-medico";
        }

        prontuarioRepository.salvar(
                prontuario,
                consultaCodigo
        );

        return "redirect:/area-medico";
    }

    @GetMapping("/historico")
    public String historico(
            HttpSession session,
            Model model) {

        Medico medico =
                (Medico) session.getAttribute("medicoLogado");

        if (medico == null) {
            return "redirect:/area-medico/login";
        }

        model.addAttribute(
                "medico",
                medico
        );

        model.addAttribute(
                "consultas",
                consultaRepository.listarRealizadasPorMedico(
                        medico.getCrm()
                )
        );

        return "medico-area/historico";
    }

    @GetMapping("/historico/{codigo}")
    public String visualizarHistorico(
            @PathVariable Integer codigo,
            HttpSession session,
            Model model) {

        Medico medico =
                (Medico) session.getAttribute("medicoLogado");

        if (medico == null) {
            return "redirect:/area-medico/login";
        }

        Consulta consulta =
                consultaRepository.buscarPorCodigo(codigo);

        if (!consulta.getMedico().getCrm().equals(medico.getCrm())) {
            return "redirect:/area-medico/historico";
        }

        Prontuario prontuario =
                prontuarioRepository.buscarPorConsulta(codigo);

        Receituario receituario =
                receituarioRepository.buscarPorProntuario(
                        prontuario.getCodigo()
                );

        model.addAttribute("consulta", consulta);
        model.addAttribute("prontuario", prontuario);
        model.addAttribute("receituario", receituario);

        if (receituario != null) {

            model.addAttribute(
                    "itensReceituario",
                    itemReceituarioRepository.listarPorReceituario(
                            receituario.getCodigo()
                    )
            );
        }

        return "medico-area/prontuario";
    }

    @GetMapping("/receituario/novo/{consultaCodigo}")
    public String novoReceituario(
            @PathVariable Integer consultaCodigo,
            HttpSession session,
            Model model) {

        Medico medico =
                (Medico) session.getAttribute("medicoLogado");

        if (medico == null) {
            return "redirect:/area-medico/login";
        }

        Consulta consulta =
                consultaRepository.buscarPorCodigo(consultaCodigo);


        if (!consulta.getMedico().getCrm().equals(medico.getCrm())) {
            return "redirect:/area-medico/historico";
        }

        Prontuario prontuario =
                prontuarioRepository.buscarPorConsulta(consultaCodigo);


        if (prontuario == null) {
            return "redirect:/area-medico";
        }


        Receituario existente =
                receituarioRepository.buscarPorProntuario(
                        prontuario.getCodigo()
                );

        if (existente != null) {
            return "redirect:/area-medico/historico/" + consultaCodigo;
        }

        model.addAttribute("consulta", consulta);
        model.addAttribute("prontuario", prontuario);
        model.addAttribute("receituario", new Receituario());

        return "medico-area/receituario-formulario";
    }

    @PostMapping("/receituario/salvar")
    public String salvarReceituario(
            @ModelAttribute Receituario receituario,
            @RequestParam Integer consultaCodigo,
            HttpSession session) {

        Medico medico =
                (Medico) session.getAttribute("medicoLogado");

        if (medico == null) {
            return "redirect:/area-medico/login";
        }

        Consulta consulta =
                consultaRepository.buscarPorCodigo(consultaCodigo);

        if (!consulta.getMedico().getCrm().equals(medico.getCrm())) {
            return "redirect:/area-medico/historico";
        }

        Prontuario prontuario =
                prontuarioRepository.buscarPorConsulta(consultaCodigo);

        if (prontuario == null) {
            return "redirect:/area-medico";
        }

        Receituario existente =
                receituarioRepository.buscarPorProntuario(
                        prontuario.getCodigo()
                );

        if (existente == null) {

            receituarioRepository.salvar(
                    receituario,
                    prontuario.getCodigo()
            );
        }

        return "redirect:/area-medico/historico/" + consultaCodigo;
    }

    @GetMapping("/receituario/{codigo}/item/novo")
    public String novoItemReceituario(
            @PathVariable Integer codigo,
            HttpSession session,
            Model model) {

        Medico medico =
                (Medico) session.getAttribute("medicoLogado");

        if (medico == null) {
            return "redirect:/area-medico/login";
        }

        model.addAttribute(
                "itemReceituario",
                new ItemReceituario()
        );

        model.addAttribute(
                "receituarioCodigo",
                codigo
        );

        model.addAttribute(
                "medicamentos",
                medicamentoRepository.listarTodos()
        );

        return "medico-area/item-receituario-formulario";
    }

    @PostMapping("/receituario/item/salvar")
    public String salvarItemReceituario(
            @ModelAttribute ItemReceituario itemReceituario,
            @RequestParam Integer receituarioCodigo,
            @RequestParam Integer medicamentoCodigo,
            HttpSession session) {

        Medico medico =
                (Medico) session.getAttribute("medicoLogado");

        if (medico == null) {
            return "redirect:/area-medico/login";
        }

        itemReceituarioRepository.salvar(
                itemReceituario,
                receituarioCodigo,
                medicamentoCodigo
        );

        return "redirect:/area-medico/historico";
    }

}