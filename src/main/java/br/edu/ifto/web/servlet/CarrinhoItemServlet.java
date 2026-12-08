package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.ProdutoDAO;
import br.edu.ifto.web.model.Produto;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/carrinho/itens")
public class CarrinhoItemServlet extends HttpServlet {
    private final ProdutoDAO produtos = new ProdutoDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        Integer id = lerId(request);
        if (id == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Id do produto inválido.");
            return;
        }
        try {
            Produto produto = produtos.buscarAtivo(id);
            if (produto == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Produto não encontrado.");
                return;
            }
            CarrinhoSessao.obter(request).adicionar(produto);
        } catch (SQLException e) {
            throw new ServletException("Falha ao adicionar produto ao carrinho.", e);
        }
        response.sendRedirect(request.getContextPath() + "/carrinho");
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        Integer id = lerId(request);
        if (id == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Id do produto inválido.");
            return;
        }
        CarrinhoSessao.obter(request).remover(id);
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }

    private Integer lerId(HttpServletRequest request) {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            return id > 0 ? id : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
