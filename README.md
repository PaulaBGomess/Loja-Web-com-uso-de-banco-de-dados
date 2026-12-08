# Loja Web com PostgreSQL

**Aluna:** Paula Beatriz

**Disciplina:** Programação para Web I

Loja didática de equipamentos de informática em Java, Servlet 4.0, JSP/JSTL e Tomcat 9. O PostgreSQL armazena usuários, produtos e pedidos. A sessão HTTP mantém a autenticação e o carrinho. O checkout registra o pedido e seus itens em uma transação JDBC.

## Executar no GitHub Codespaces

1. Abra a branch `postgresql-codespaces` no GitHub. Em **Code → Codespaces**, crie um Codespace para essa branch.
2. Aguarde a criação do ambiente. O Docker Compose inicia o PostgreSQL e executa `src/main/resources/banco.sql` no primeiro uso do volume.
3. No terminal, execute `bash iniciar-codespaces.sh`. O script empacota o WAR com Maven e inicia o Tomcat na porta **8080**.
4. Em **Ports**, selecione a porta **8080** e escolha **Port Visibility → Public**. Copie a URL encaminhada e acrescente **`/loja-web-banco/`** ao final. O PostgreSQL fica na rede interna dos contêineres.
5. Abra essa URL em uma janela anônima e confirme que a loja carrega. Mantenha o Codespace e o Tomcat em execução durante a avaliação.

[Encaminhamento de portas no GitHub Codespaces](https://docs.github.com/pt/codespaces/developing-in-a-codespace/forwarding-ports-in-your-codespace)

Para executar localmente, inicialize um banco PostgreSQL com o script SQL, configure `LOJA_JDBC_URL`, `LOJA_DB_USUARIO` e `LOJA_DB_SENHA`, e rode o mesmo script em um ambiente com Bash, JDK 11+ e Maven. A URL local é `http://localhost:8080/loja-web-banco/`.

## Credenciais de demonstração

| E-mail | Senha |
| --- | --- |
| `ana@loja.com` | `123456` |
| `carlos@loja.com` | `123456` |

O banco guarda as senhas como hashes PBKDF2 com salt individual. As contas acima são destinadas à demonstração acadêmica.

## Endpoints

Rotas relativas ao contexto `/loja-web-banco`.

| Método | Rota | Acesso e ação |
| --- | --- | --- |
| GET | `/` | Público. Exibe a saudação após login e as informações da aplicação no rodapé |
| GET, POST | `/login` | Público. Exibe o formulário e autentica pelo PostgreSQL |
| GET | `/assets/*` | Público. Entrega arquivos estáticos |
| GET | `/produtos` | Autenticado. Lista produtos ativos do PostgreSQL |
| GET, DELETE | `/carrinho` | Autenticado. Exibe ou limpa os itens da sessão |
| POST | `/carrinho/itens` | Autenticado. Adiciona uma unidade do produto recebido no campo `id` |
| DELETE | `/carrinho/itens?id=2` | Autenticado. Remove o produto da sessão |
| GET | `/checkout` | Autenticado. Exibe cliente, itens, subtotais e total |
| POST, GET | `/pedidos` | Autenticado. Grava a compra e exibe a confirmação |
| POST | `/logout` | Encerra a sessão e volta ao início |

## Testar o fechamento do pedido

1. Entre com uma conta de demonstração e abra **Produtos**.
2. Adicione duas unidades do Mouse. Em **Carrinho**, clique em **Finalizar compra**.
3. Confira o nome, o e-mail, a quantidade 2, o preço unitário de R$ 80,00 e o total de R$ 160,00.
4. Clique em **Confirmar pedido**. Guarde o número exibido e abra **Carrinho** para confirmar que ele ficou vazio.
5. Verifique o pedido e os itens no PostgreSQL conforme o [roteiro de testes](TESTES_ATIVIDADE.md).
