package com.web3.clinica.repository;

import com.web3.clinica.model.Consulta;
import com.web3.clinica.model.Medico;
import com.web3.clinica.model.Paciente;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ConsultaRepository {

    private final JdbcTemplate jdbcTemplate;

    public ConsultaRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Consulta> listarTodas() {

        String sql = """
                SELECT
                    c.codigo,
                    c.data_hora,
                    c.data_hora_volta,
                    c.observacao,
                
                    p.cpf AS paciente_cpf,
                    p.nome AS paciente_nome,
                    p.endereco AS paciente_endereco,
                    p.contato AS paciente_contato,
                    p.plano_saude AS paciente_plano_saude,
                
                    m.crm AS medico_crm,
                    m.nome AS medico_nome,
                    m.especialidade AS medico_especialidade,
                    m.contato AS medico_contato
                
                FROM consulta c
                
                INNER JOIN paciente p
                    ON c.paciente_cpf = p.cpf
                
                INNER JOIN medico m
                    ON c.medico_crm = m.crm
                
                ORDER BY c.data_hora
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            Paciente paciente = new Paciente();

            paciente.setCpf(rs.getString("paciente_cpf"));
            paciente.setNome(rs.getString("paciente_nome"));
            paciente.setEndereco(rs.getString("paciente_endereco"));
            paciente.setContato(rs.getString("paciente_contato"));
            paciente.setPlanoSaude(
                    rs.getString("paciente_plano_saude")
            );


            Medico medico = new Medico();

            medico.setCrm(rs.getString("medico_crm"));
            medico.setNome(rs.getString("medico_nome"));
            medico.setEspecialidade(
                    rs.getString("medico_especialidade")
            );
            medico.setContato(
                    rs.getString("medico_contato")
            );


            Consulta consulta = new Consulta();

            consulta.setCodigo(
                    rs.getInt("codigo")
            );

            consulta.setDataHora(
                    rs.getTimestamp("data_hora")
                            .toLocalDateTime()
            );

            if (rs.getTimestamp("data_hora_volta") != null) {

                consulta.setDataHoraVolta(
                        rs.getTimestamp("data_hora_volta")
                                .toLocalDateTime()
                );
            }

            consulta.setObservacao(
                    rs.getString("observacao")
            );

            consulta.setPaciente(paciente);
            consulta.setMedico(medico);

            return consulta;
        });
    }

    public void salvar(
            Consulta consulta,
            String pacienteCpf,
            String medicoCrm) {

        String sql = """
                INSERT INTO consulta
                (
                    data_hora,
                    data_hora_volta,
                    observacao,
                    paciente_cpf,
                    medico_crm
                )
                VALUES (?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(
                sql,
                consulta.getDataHora(),
                consulta.getDataHoraVolta(),
                consulta.getObservacao(),
                pacienteCpf,
                medicoCrm
        );
    }

    public Consulta buscarPorCodigo(Integer codigo) {

        String sql = """
            SELECT
                c.codigo,
                c.data_hora,
                c.data_hora_volta,
                c.observacao,

                p.cpf AS paciente_cpf,
                p.nome AS paciente_nome,
                p.endereco AS paciente_endereco,
                p.contato AS paciente_contato,
                p.plano_saude AS paciente_plano_saude,

                m.crm AS medico_crm,
                m.nome AS medico_nome,
                m.especialidade AS medico_especialidade,
                m.contato AS medico_contato

            FROM consulta c

            INNER JOIN paciente p
                ON c.paciente_cpf = p.cpf

            INNER JOIN medico m
                ON c.medico_crm = m.crm

            WHERE c.codigo = ?
            """;

        return jdbcTemplate.queryForObject(
                sql,
                (rs, rowNum) -> {

                    Paciente paciente = new Paciente();

                    paciente.setCpf(rs.getString("paciente_cpf"));
                    paciente.setNome(rs.getString("paciente_nome"));
                    paciente.setEndereco(rs.getString("paciente_endereco"));
                    paciente.setContato(rs.getString("paciente_contato"));
                    paciente.setPlanoSaude(
                            rs.getString("paciente_plano_saude")
                    );

                    Medico medico = new Medico();

                    medico.setCrm(rs.getString("medico_crm"));
                    medico.setNome(rs.getString("medico_nome"));
                    medico.setEspecialidade(
                            rs.getString("medico_especialidade")
                    );
                    medico.setContato(
                            rs.getString("medico_contato")
                    );

                    Consulta consulta = new Consulta();

                    consulta.setCodigo(rs.getInt("codigo"));

                    consulta.setDataHora(
                            rs.getTimestamp("data_hora")
                                    .toLocalDateTime()
                    );

                    if (rs.getTimestamp("data_hora_volta") != null) {
                        consulta.setDataHoraVolta(
                                rs.getTimestamp("data_hora_volta")
                                        .toLocalDateTime()
                        );
                    }

                    consulta.setObservacao(
                            rs.getString("observacao")
                    );

                    consulta.setPaciente(paciente);
                    consulta.setMedico(medico);

                    return consulta;
                },
                codigo
        );
    }

    public List<Consulta> listarPendentesPorMedico(String crm) {

        String sql = """
            SELECT
                c.codigo,
                c.data_hora,
                c.data_hora_volta,
                c.observacao,

                p.cpf AS paciente_cpf,
                p.nome AS paciente_nome,

                m.crm AS medico_crm,
                m.nome AS medico_nome,
                m.especialidade AS medico_especialidade

            FROM consulta c

            INNER JOIN paciente p
                ON c.paciente_cpf = p.cpf

            INNER JOIN medico m
                ON c.medico_crm = m.crm

            LEFT JOIN prontuario pr
                ON pr.consulta_codigo = c.codigo

            WHERE m.crm = ?
              AND pr.codigo IS NULL

            ORDER BY c.data_hora
            """;

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> {

                    Paciente paciente = new Paciente();

                    paciente.setCpf(rs.getString("paciente_cpf"));
                    paciente.setNome(rs.getString("paciente_nome"));

                    Medico medico = new Medico();

                    medico.setCrm(rs.getString("medico_crm"));
                    medico.setNome(rs.getString("medico_nome"));
                    medico.setEspecialidade(
                            rs.getString("medico_especialidade")
                    );

                    Consulta consulta = new Consulta();

                    consulta.setCodigo(rs.getInt("codigo"));

                    consulta.setDataHora(
                            rs.getTimestamp("data_hora")
                                    .toLocalDateTime()
                    );

                    if (rs.getTimestamp("data_hora_volta") != null) {
                        consulta.setDataHoraVolta(
                                rs.getTimestamp("data_hora_volta")
                                        .toLocalDateTime()
                        );
                    }

                    consulta.setObservacao(
                            rs.getString("observacao")
                    );

                    consulta.setPaciente(paciente);
                    consulta.setMedico(medico);

                    return consulta;
                },
                crm
        );
    }

    public List<Consulta> listarRealizadasPorMedico(String crm) {

        String sql = """
            SELECT
                c.codigo,
                c.data_hora,
                c.data_hora_volta,
                c.observacao,

                p.cpf AS paciente_cpf,
                p.nome AS paciente_nome,

                m.crm AS medico_crm,
                m.nome AS medico_nome,
                m.especialidade AS medico_especialidade

            FROM consulta c

            INNER JOIN paciente p
                ON c.paciente_cpf = p.cpf

            INNER JOIN medico m
                ON c.medico_crm = m.crm

            INNER JOIN prontuario pr
                ON pr.consulta_codigo = c.codigo

            WHERE m.crm = ?

            ORDER BY c.data_hora DESC
            """;

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> {

                    Paciente paciente = new Paciente();

                    paciente.setCpf(rs.getString("paciente_cpf"));
                    paciente.setNome(rs.getString("paciente_nome"));

                    Medico medico = new Medico();

                    medico.setCrm(rs.getString("medico_crm"));
                    medico.setNome(rs.getString("medico_nome"));
                    medico.setEspecialidade(
                            rs.getString("medico_especialidade")
                    );

                    Consulta consulta = new Consulta();

                    consulta.setCodigo(rs.getInt("codigo"));

                    consulta.setDataHora(
                            rs.getTimestamp("data_hora")
                                    .toLocalDateTime()
                    );

                    if (rs.getTimestamp("data_hora_volta") != null) {
                        consulta.setDataHoraVolta(
                                rs.getTimestamp("data_hora_volta")
                                        .toLocalDateTime()
                        );
                    }

                    consulta.setObservacao(
                            rs.getString("observacao")
                    );

                    consulta.setPaciente(paciente);
                    consulta.setMedico(medico);

                    return consulta;
                },
                crm
        );
    }
}