<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" session="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Pedido confirmado - Loja Web</title>
    <link rel="stylesheet" href="<c:url value='/assets/css/style.css'/>">
</head>
<body>
<%@ include file="includes/checkout-header.jspf" %>
<main class="container secao">
    <section class="card">
        <h2>Pedido confirmado</h2>
        <p>Seu pedido nº <c:out value="${pedidoConfirmado}"/> foi registrado com sucesso.</p>
        <a class="btn btn-primario" href="<c:url value='/produtos'/>">Voltar aos produtos</a>
    </section>
</main>
<footer><div class="container">Programação para Web I</div></footer>
</body>
</html>
