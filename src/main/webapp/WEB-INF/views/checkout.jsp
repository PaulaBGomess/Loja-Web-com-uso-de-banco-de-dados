<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" session="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="pt_BR"/>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Finalizar pedido - Loja Web</title>
    <link rel="stylesheet" href="<c:url value='/assets/css/style.css'/>">
</head>
<body>
<%@ include file="includes/checkout-header.jspf" %>
<main class="container secao">
    <div class="titulo-pagina">
        <div><h2>Finalizar pedido</h2><p>Confira os dados antes de confirmar a compra.</p></div>
    </div>
    <c:if test="${not empty erro}">
        <div class="mensagem erro" role="alert"><c:out value="${erro}"/></div>
    </c:if>
    <div class="carrinho-layout">
        <section class="carrinho-produtos">
            <div class="card">
                <h3>Cliente</h3>
                <p><strong>Nome:</strong> <c:out value="${cliente.nome}"/></p>
                <p><strong>E-mail:</strong> <c:out value="${cliente.email}"/></p>
            </div>
            <h3 class="checkout-itens">Itens do pedido</h3>
            <c:forEach var="item" items="${itensCarrinho}">
                <article class="item-carrinho checkout-item">
                    <div class="item-info">
                        <h3><c:out value="${item.produto.nome}"/></h3>
                        <span>Preço unitário: <fmt:formatNumber value="${item.produto.preco}" type="currency"/></span>
                    </div>
                    <div class="quantidade"><span>Quantidade</span><strong>${item.quantidade}</strong></div>
                    <div class="subtotal">
                        <span>Subtotal</span>
                        <strong><fmt:formatNumber value="${item.subtotal}" type="currency"/></strong>
                    </div>
                </article>
            </c:forEach>
        </section>
        <aside class="resumo">
            <h3>Resumo do pedido</h3>
            <div class="resumo-linha total">
                <span>Valor total</span><strong><fmt:formatNumber value="${valorTotal}" type="currency"/></strong>
            </div>
            <form action="<c:url value='/pedidos'/>" method="post">
                <button class="btn btn-primario btn-bloco" type="submit">Confirmar pedido</button>
            </form>
            <a class="btn btn-secundario btn-bloco" href="<c:url value='/carrinho'/>">Voltar ao carrinho</a>
        </aside>
    </div>
</main>
<footer><div class="container">Programação para Web I</div></footer>
</body>
</html>
