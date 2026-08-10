package com.web3.clinica.model;

import java.time.LocalDateTime;

public class Consulta {

    private Integer codigo;
    private LocalDateTime dataHora;
    private LocalDateTime dataHoraVolta;
    private String observacao;

    private Paciente paciente;
    private Medico medico;

    public Consulta() {
    }

    public Consulta(Integer codigo, LocalDateTime dataHora, LocalDateTime dataHoraVolta,
                    String observacao, Paciente paciente, Medico medico) {

        this.codigo = codigo;
        this.dataHora = dataHora;
        this.dataHoraVolta = dataHoraVolta;
        this.observacao = observacao;
        this.paciente = paciente;
        this.medico = medico;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public LocalDateTime getDataHoraVolta() {
        return dataHoraVolta;
    }

    public void setDataHoraVolta(LocalDateTime dataHoraVolta) {
        this.dataHoraVolta = dataHoraVolta;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }
}
