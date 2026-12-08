package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.PedidoDAO;
import br.edu.ifto.web.model.ItemCarrinho;
import br.edu.ifto.web.model.Usuario;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/pedidos")
public class PedidoServlet extends HttpServlet {
    private final PedidoDAO pedidos = new PedidoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        Object pedido = request.getSession(false).getAttribute("pedidoConfirmado");
        if (pedido == null) {
            response.sendRedirect(request.getContextPath() + "/carrinho");
            return;
        }
        request.setAttribute("pedidoConfirmado", pedido);
        request.getRequestDispatcher("/WEB-INF/views/pedido-confirmado.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        HttpSession sessao = request.getSession(false);
        Usuario usuario = (Usuario) sessao.getAttribute("usuarioLogado");
        CarrinhoSessao carrinho = CarrinhoSessao.obter(request);
        List<ItemCarrinho> itens;
        synchronized (carrinho) {
            itens = carrinho.listar();
            if (itens.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/carrinho");
                return;
            }
            try {
                long id = pedidos.gravar(usuario.getId(), itens, CarrinhoSessao.total(itens));
                carrinho.limpar();
                sessao.setAttribute("pedidoConfirmado", id);
            } catch (SQLException erro) {
                getServletContext().log("Falha ao gravar pedido.", erro);
                request.setAttribute("erro", "Não foi possível gravar o pedido. Seu carrinho foi preservado.");
            }
        }
        if (request.getAttribute("erro") != null) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            CarrinhoSessao.prepararPagina(request, itens);
            request.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(request, response);
            return;
        }

        response.setStatus(HttpServletResponse.SC_SEE_OTHER);
        response.setHeader("Location", request.getContextPath() + "/pedidos");
    }
}
