package br.edu.ifto.web.servlet;

import br.edu.ifto.web.model.ItemCarrinho;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        List<ItemCarrinho> itens = CarrinhoSessao.obter(request).listar();
        if (itens.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/carrinho");
            return;
        }
        CarrinhoSessao.prepararPagina(request, itens);
        request.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(request, response);
    }
}
