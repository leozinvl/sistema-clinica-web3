package com.web3.clinica.repository;

import com.web3.clinica.model.Prontuario;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ProntuarioRepository {

    private final JdbcTemplate jdbcTemplate;

    public ProntuarioRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void salvar(Prontuario prontuario, Integer consultaCodigo) {

        String sql = """
                INSERT INTO prontuario
                (descricao, observacao, consulta_codigo)
                VALUES (?, ?, ?)
                """;

        jdbcTemplate.update(
                sql,
                prontuario.getDescricao(),
                prontuario.getObservacao(),
                consultaCodigo
        );
    }

    public Prontuario buscarPorConsulta(Integer consultaCodigo) {

        String sql = """
                SELECT codigo,
                       descricao,
                       observacao,
                       consulta_codigo
                FROM prontuario
                WHERE consulta_codigo = ?
                """;

        return jdbcTemplate.queryForObject(
                sql,
                (rs, rowNum) -> {

                    Prontuario prontuario = new Prontuario();

                    prontuario.setCodigo(
                            rs.getInt("codigo")
                    );

                    prontuario.setDescricao(
                            rs.getString("descricao")
                    );

                    prontuario.setObservacao(
                            rs.getString("observacao")
                    );

                    return prontuario;
                },
                consultaCodigo
        );
    }


}
