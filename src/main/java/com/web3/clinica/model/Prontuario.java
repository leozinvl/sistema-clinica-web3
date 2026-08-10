package com.web3.clinica.model;

public class Prontuario {

    private Integer codigo;
    private String descricao;
    private String observacao;

    private Consulta consulta;

    public Prontuario() {
    }

    public Prontuario(Integer codigo, String descricao, String observacao, Consulta consulta) {

        this.codigo = codigo;
        this.descricao = descricao;
        this.observacao = observacao;
        this.consulta = consulta;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public void setConsulta(Consulta consulta) {
        this.consulta = consulta;
    }
}
