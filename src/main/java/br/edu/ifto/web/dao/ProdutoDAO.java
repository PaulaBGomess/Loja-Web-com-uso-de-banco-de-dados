package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Produto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {
    public List<Produto> listarTodos() throws SQLException {
        List<Produto> produtos = new ArrayList<>();
        try (Connection conexao = ConnectionFactory.conectar();
             PreparedStatement consulta = conexao.prepareStatement(
                     "SELECT id, nome, descricao, preco FROM produto WHERE ativo ORDER BY id");
             ResultSet resultado = consulta.executeQuery()) {
            while (resultado.next()) {
                produtos.add(lerProduto(resultado));
            }
        }
        return produtos;
    }

    public Produto buscarAtivo(int id) throws SQLException {
        try (Connection conexao = ConnectionFactory.conectar();
             PreparedStatement consulta = conexao.prepareStatement(
                     "SELECT id, nome, descricao, preco FROM produto WHERE id = ? AND ativo")) {
            consulta.setInt(1, id);
            try (ResultSet resultado = consulta.executeQuery()) {
                return resultado.next() ? lerProduto(resultado) : null;
            }
        }
    }

    private static Produto lerProduto(ResultSet resultado) throws SQLException {
        return new Produto(resultado.getInt("id"), resultado.getString("nome"),
                resultado.getString("descricao"), resultado.getBigDecimal("preco"));
    }
}
