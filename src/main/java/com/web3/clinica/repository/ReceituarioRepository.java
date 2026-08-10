package com.web3.clinica.repository;

import com.web3.clinica.model.Receituario;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ReceituarioRepository {

    private final JdbcTemplate jdbcTemplate;

    public ReceituarioRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Integer salvar(Receituario receituario, Integer prontuarioCodigo) {

        String sql = """
                INSERT INTO receituario
                (observacao, prontuario_codigo)
                VALUES (?, ?)
                """;

        jdbcTemplate.update(
                sql,
                receituario.getObservacao(),
                prontuarioCodigo
        );

        String sqlCodigo = """
                SELECT codigo
                FROM receituario
                WHERE prontuario_codigo = ?
                """;

        return jdbcTemplate.queryForObject(
                sqlCodigo,
                Integer.class,
                prontuarioCodigo
        );
    }

    public Receituario buscarPorProntuario(Integer prontuarioCodigo) {

        String sql = """
                SELECT codigo,
                       observacao,
                       prontuario_codigo
                FROM receituario
                WHERE prontuario_codigo = ?
                """;

        var lista = jdbcTemplate.query(
                sql,
                (rs, rowNum) -> {

                    Receituario receituario = new Receituario();

                    receituario.setCodigo(
                            rs.getInt("codigo")
                    );

                    receituario.setObservacao(
                            rs.getString("observacao")
                    );

                    return receituario;
                },
                prontuarioCodigo
        );

        if (lista.isEmpty()) {
            return null;
        }

        return lista.get(0);
    }
}
