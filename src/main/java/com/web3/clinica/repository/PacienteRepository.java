package com.web3.clinica.repository;

import com.web3.clinica.model.Paciente;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public class PacienteRepository {

    private final JdbcTemplate jdbcTemplate;

    public PacienteRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public List<Paciente> listarTodos() {

        String sql = """
                SELECT cpf, nome, endereco, contato, plano_saude
                FROM paciente
                ORDER BY nome
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            Paciente paciente = new Paciente();

            paciente.setCpf(rs.getString("cpf"));
            paciente.setNome(rs.getString("nome"));
            paciente.setEndereco(rs.getString("endereco"));
            paciente.setContato(rs.getString("contato"));
            paciente.setPlanoSaude(rs.getString("plano_saude"));

            return paciente;
        });
    }


    public Paciente buscarPorCpf(String cpf) {

        String sql = """
                SELECT cpf, nome, endereco, contato, plano_saude
                FROM paciente
                WHERE cpf = ?
                """;

        return jdbcTemplate.queryForObject(
                sql,
                (rs, rowNum) -> {

                    Paciente paciente = new Paciente();

                    paciente.setCpf(rs.getString("cpf"));
                    paciente.setNome(rs.getString("nome"));
                    paciente.setEndereco(rs.getString("endereco"));
                    paciente.setContato(rs.getString("contato"));
                    paciente.setPlanoSaude(rs.getString("plano_saude"));

                    return paciente;
                },
                cpf
        );
    }


    public void salvar(Paciente paciente) {

        String sql = """
                INSERT INTO paciente
                (cpf, nome, endereco, contato, plano_saude)
                VALUES (?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(
                sql,
                paciente.getCpf(),
                paciente.getNome(),
                paciente.getEndereco(),
                paciente.getContato(),
                paciente.getPlanoSaude()
        );
    }


    public void atualizar(Paciente paciente) {

        String sql = """
                UPDATE paciente
                SET nome = ?, endereco = ?,
                contato = ?,
                plano_saude = ?
                WHERE cpf = ?
                """;

        jdbcTemplate.update(
                sql,
                paciente.getNome(),
                paciente.getEndereco(),
                paciente.getContato(),
                paciente.getPlanoSaude(),
                paciente.getCpf()
        );
    }


    public void excluir(String cpf) {

        String sql = """
                DELETE FROM paciente
                WHERE cpf = ?
                """;

        jdbcTemplate.update(sql, cpf);
    }
}
