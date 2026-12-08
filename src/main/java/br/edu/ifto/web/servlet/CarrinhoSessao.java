package br.edu.ifto.web.servlet;

import br.edu.ifto.web.model.ItemCarrinho;
import br.edu.ifto.web.model.Produto;
import javax.servlet.http.HttpServletRequest;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

final class CarrinhoSessao implements Serializable {
    private static final long serialVersionUID = 1L;
    private final Map<Integer, ItemCarrinho> itens = new LinkedHashMap<>();

    static CarrinhoSessao obter(HttpServletRequest request) {
        return (CarrinhoSessao) request.getSession(false).getAttribute("carrinho");
    }

    synchronized void adicionar(Produto produto) {
        itens.compute(produto.getId(), (id, item) ->
                new ItemCarrinho(produto, item == null ? 1 : Math.incrementExact(item.getQuantidade())));
    }

    synchronized void remover(int id) {
        itens.remove(id);
    }

    synchronized void limpar() {
        itens.clear();
    }

    synchronized List<ItemCarrinho> listar() {
        return List.copyOf(itens.values());
    }

    static BigDecimal total(List<ItemCarrinho> itens) {
        return itens.stream().map(ItemCarrinho::getSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    static void prepararPagina(HttpServletRequest request, List<ItemCarrinho> itens) {
        request.setAttribute("itensCarrinho", itens);
        request.setAttribute("quantidadeTotal", itens.stream().mapToInt(ItemCarrinho::getQuantidade).sum());
        request.setAttribute("valorTotal", total(itens));
    }
}
