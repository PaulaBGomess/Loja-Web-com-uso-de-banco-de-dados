# Roteiro de testes

| Cenário | Resultado esperado |
| --- | --- |
| Acessar a página inicial em um navegador sem sessão | O rodapé mostra a data de inicialização e o total de sessões ativas |
| Abrir Produtos, Carrinho, Checkout ou Pedidos sem sessão | Redirecionamento para o formulário de login |
| Abrir `/assets/css/style.css` | Resposta HTTP 200, inclusive sem autenticação |
| Informar senha incorreta | Mensagem de erro e ausência de autenticação |
| Entrar com `carlos@loja.com` e `123456` | Saudação a Carlos Lima e incremento de uma sessão ativa |
| Abrir Produtos e adicionar Mouse duas vezes | Catálogo do banco e carrinho com duas unidades |
| Abrir `/checkout` pelo carrinho | Cliente Carlos Lima, e-mail, quantidade 2 e subtotal e total de R$ 160,00 |
| Confirmar compra | Número do pedido exibido e registros com o mesmo pedido e valores nas duas tabelas |
| Abrir o carrinho depois da confirmação | Carrinho vazio |
| Acionar Sair e abrir Produtos | Contador decrementado e acesso a Produtos redirecionado para Login |

Consulte o banco pelo terminal de uma execução local com Docker Compose.

```bash
docker compose -f .devcontainer/compose.yml exec postgres psql -U loja -d loja
```

No `psql`, substitua `123` pelo número exibido na confirmação.

```sql
SELECT p.id, u.email, p.data_hora, p.total,
       pr.nome, i.quantidade, i.preco_unitario
FROM pedido p
JOIN usuario u ON u.id = p.usuario_id
JOIN pedido_item i ON i.pedido_id = p.id
JOIN produto pr ON pr.id = i.produto_id
WHERE p.id = 123;
```

## Validação local

Execução em Tomcat 9.0.113 com PostgreSQL 17.6. Os cenários acima passaram, incluindo CSS público, login inválido, catálogo consultado no PostgreSQL e invalidação da sessão. O pedido confirmou duas unidades do Mouse por R$ 160,00.

Uma restrição temporária em `pedido_item` forçou a falha na transação de teste. A aplicação exibiu a mensagem no checkout, preservou as duas unidades no carrinho e o banco não registrou o pedido parcial. Após remover a restrição de teste, a confirmação gravou o pedido e seus itens. Um novo envio com o carrinho vazio não gerou outro pedido.
