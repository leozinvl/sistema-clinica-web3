package com.web3.clinica.repository;

import com.web3.clinica.model.ItemReceituario;
import com.web3.clinica.model.Medicamento;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ItemReceituarioRepository {

    private final JdbcTemplate jdbcTemplate;

    public ItemReceituarioRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void salvar(
            ItemReceituario item,
            Integer receituarioCodigo,
            Integer medicamentoCodigo) {

        String sql = """
                INSERT INTO item_receituario
                (
                    dosagem,
                    intervalo_entre_doses,
                    observacao,
                    receituario_codigo,
                    medicamento_codigo
                )
                VALUES (?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(
                sql,
                item.getDosagem(),
                item.getIntervaloEntreDoses(),
                item.getObservacao(),
                receituarioCodigo,
                medicamentoCodigo
        );
    }

    public List<ItemReceituario> listarPorReceituario(
            Integer receituarioCodigo) {

        String sql = """
                SELECT
                    ir.codigo,
                    ir.dosagem,
                    ir.intervalo_entre_doses,
                    ir.observacao,

                    m.codigo AS medicamento_codigo,
                    m.nome AS medicamento_nome,
                    m.dosagem AS medicamento_dosagem,
                    m.tipo_dosagem AS medicamento_tipo_dosagem,
                    m.descricao AS medicamento_descricao,
                    m.observacao AS medicamento_observacao

                FROM item_receituario ir

                INNER JOIN medicamento m
                    ON ir.medicamento_codigo = m.codigo

                WHERE ir.receituario_codigo = ?

                ORDER BY ir.codigo
                """;

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> {

                    Medicamento medicamento =
                            new Medicamento();

                    medicamento.setCodigo(
                            rs.getInt("medicamento_codigo")
                    );

                    medicamento.setNome(
                            rs.getString("medicamento_nome")
                    );

                    medicamento.setDosagem(
                            rs.getInt("medicamento_dosagem")
                    );

                    medicamento.setTipoDosagem(
                            rs.getString("medicamento_tipo_dosagem")
                    );

                    medicamento.setDescricao(
                            rs.getString("medicamento_descricao")
                    );

                    medicamento.setObservacao(
                            rs.getString("medicamento_observacao")
                    );


                    ItemReceituario item =
                            new ItemReceituario();

                    item.setCodigo(
                            rs.getInt("codigo")
                    );

                    item.setDosagem(
                            rs.getInt("dosagem")
                    );

                    item.setIntervaloEntreDoses(
                            rs.getInt("intervalo_entre_doses")
                    );

                    item.setObservacao(
                            rs.getString("observacao")
                    );

                    item.setMedicamento(medicamento);

                    return item;
                },
                receituarioCodigo
        );
    }
}