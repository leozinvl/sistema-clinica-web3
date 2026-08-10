package com.web3.clinica.repository;

import com.web3.clinica.model.Medicamento;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MedicamentoRepository {

    private final JdbcTemplate jdbcTemplate;

    public MedicamentoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public List<Medicamento> listarTodos() {

        String sql = """
                SELECT codigo, nome, dosagem, tipo_dosagem, descricao, observacao
                FROM medicamento
                ORDER BY nome
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            Medicamento medicamento = new Medicamento();

            medicamento.setCodigo(rs.getInt("codigo"));
            medicamento.setNome(rs.getString("nome"));
            medicamento.setDosagem(rs.getInt("dosagem"));
            medicamento.setTipoDosagem(rs.getString("tipo_dosagem"));
            medicamento.setDescricao(rs.getString("descricao"));
            medicamento.setObservacao(rs.getString("observacao"));

            return medicamento;
        });
    }


    public Medicamento buscarPorCodigo(Integer codigo) {

        String sql = """
                SELECT codigo, nome, dosagem, tipo_dosagem, descricao, observacao
                FROM medicamento
                WHERE codigo = ?
                """;

        return jdbcTemplate.queryForObject(
                sql,
                (rs, rowNum) -> {

                    Medicamento medicamento = new Medicamento();

                    medicamento.setCodigo(rs.getInt("codigo"));
                    medicamento.setNome(rs.getString("nome"));
                    medicamento.setDosagem(rs.getInt("dosagem"));
                    medicamento.setTipoDosagem(rs.getString("tipo_dosagem"));
                    medicamento.setDescricao(rs.getString("descricao"));
                    medicamento.setObservacao(rs.getString("observacao"));

                    return medicamento;
                },
                codigo
        );
    }


    public void salvar(Medicamento medicamento) {

        String sql = """
                INSERT INTO medicamento
                (nome, dosagem, tipo_dosagem, descricao, observacao)
                VALUES (?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(
                sql,
                medicamento.getNome(),
                medicamento.getDosagem(),
                medicamento.getTipoDosagem(),
                medicamento.getDescricao(),
                medicamento.getObservacao()
        );
    }


    public void atualizar(Medicamento medicamento) {

        String sql = """
                UPDATE medicamento
                SET nome = ?,
                    dosagem = ?,
                    tipo_dosagem = ?,
                    descricao = ?,
                    observacao = ?
                WHERE codigo = ?
                """;

        jdbcTemplate.update(
                sql,
                medicamento.getNome(),
                medicamento.getDosagem(),
                medicamento.getTipoDosagem(),
                medicamento.getDescricao(),
                medicamento.getObservacao(),
                medicamento.getCodigo()
        );
    }


    public void excluir(Integer codigo) {

        String sql = """
                DELETE FROM medicamento
                WHERE codigo = ?
                """;

        jdbcTemplate.update(sql, codigo);
    }
}
