package com.web3.clinica.repository;

import com.web3.clinica.model.Medico;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MedicoRepository {

    private final JdbcTemplate jdbcTemplate;

    public MedicoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Medico> listarTodos() {

        String sql = """
                SELECT crm, nome, especialidade, contato, senha
                FROM medico
                ORDER BY nome
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            Medico medico = new Medico();

            medico.setCrm(rs.getString("crm"));
            medico.setNome(rs.getString("nome"));
            medico.setEspecialidade(rs.getString("especialidade"));
            medico.setContato(rs.getString("contato"));
            medico.setSenha(rs.getString("senha"));

            return medico;
        });
    }

    public Medico buscarPorCrm(String crm) {

        String sql = """
                SELECT crm, nome, especialidade, contato, senha
                FROM medico
                WHERE crm = ?
                """;

        return jdbcTemplate.queryForObject(
                sql,
                (rs, rowNum) -> {

                    Medico medico = new Medico();

                    medico.setCrm(rs.getString("crm"));
                    medico.setNome(rs.getString("nome"));
                    medico.setEspecialidade(rs.getString("especialidade"));
                    medico.setContato(rs.getString("contato"));
                    medico.setSenha(rs.getString("senha"));

                    return medico;
                },
                crm
        );
    }

    public void salvar(Medico medico) {

        String sql = """
                INSERT INTO medico
                (crm, nome, especialidade, contato, senha)
                VALUES (?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(
                sql,
                medico.getCrm(),
                medico.getNome(),
                medico.getEspecialidade(),
                medico.getContato(),
                medico.getSenha()
        );
    }

    public void atualizar(Medico medico) {

        String sql = """
                UPDATE medico
                SET nome = ?,
                    especialidade = ?,
                    contato = ?,
                    senha = ?
                WHERE crm = ?
                """;

        jdbcTemplate.update(
                sql,
                medico.getNome(),
                medico.getEspecialidade(),
                medico.getContato(),
                medico.getSenha(),
                medico.getCrm()
        );
    }

    public void excluir(String crm) {

        String sql = """
                DELETE FROM medico
                WHERE crm = ?
                """;

        jdbcTemplate.update(sql, crm);
    }

    public Medico autenticar(String crm, String senha) {

        String sql = """
            SELECT crm, nome, especialidade, contato, senha
            FROM medico
            WHERE crm = ?
              AND senha = ?
            """;

        List<Medico> medicos = jdbcTemplate.query(
                sql,
                (rs, rowNum) -> {

                    Medico medico = new Medico();

                    medico.setCrm(rs.getString("crm"));
                    medico.setNome(rs.getString("nome"));
                    medico.setEspecialidade(
                            rs.getString("especialidade")
                    );
                    medico.setContato(
                            rs.getString("contato")
                    );
                    medico.setSenha(
                            rs.getString("senha")
                    );

                    return medico;
                },
                crm,
                senha
        );

        if (medicos.isEmpty()) {
            return null;
        }

        return medicos.get(0);
    }
}