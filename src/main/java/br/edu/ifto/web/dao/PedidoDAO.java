package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.ItemCarrinho;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PedidoDAO {
    public long gravar(int usuarioId, List<ItemCarrinho> itens, BigDecimal total) throws SQLException {
        try (Connection conexao = ConnectionFactory.conectar()) {
            conexao.setAutoCommit(false);
            try {
                long pedidoId = inserirPedido(conexao, usuarioId, total);
                inserirItens(conexao, pedidoId, itens);
                conexao.commit();
                return pedidoId;
            } catch (SQLException | RuntimeException erro) {
                try {
                    conexao.rollback();
                } catch (SQLException falhaRollback) {
                    erro.addSuppressed(falhaRollback);
                }
                throw erro;
            }
        }
    }

    private long inserirPedido(Connection conexao, int usuarioId, BigDecimal total) throws SQLException {
        try (PreparedStatement comando = conexao.prepareStatement(
                "INSERT INTO pedido (usuario_id, total) VALUES (?, ?) RETURNING id")) {
            comando.setInt(1, usuarioId);
            comando.setBigDecimal(2, total);
            try (ResultSet resultado = comando.executeQuery()) {
                if (!resultado.next()) {
                    throw new SQLException("O pedido não retornou um identificador.");
                }
                return resultado.getLong("id");
            }
        }
    }

    private void inserirItens(Connection conexao, long pedidoId, List<ItemCarrinho> itens) throws SQLException {
        try (PreparedStatement comando = conexao.prepareStatement(
                "INSERT INTO pedido_item (pedido_id, produto_id, quantidade, preco_unitario) VALUES (?, ?, ?, ?)")) {
            for (ItemCarrinho item : itens) {
                comando.setLong(1, pedidoId);
                comando.setInt(2, item.getProduto().getId());
                comando.setInt(3, item.getQuantidade());
                comando.setBigDecimal(4, item.getProduto().getPreco());
                comando.addBatch();
            }
            comando.executeBatch();
        }
    }
}
