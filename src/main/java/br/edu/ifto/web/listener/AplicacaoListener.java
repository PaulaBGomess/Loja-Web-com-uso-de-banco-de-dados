package br.edu.ifto.web.listener;

import br.edu.ifto.web.dao.ConnectionFactory;
import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

public class AplicacaoListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent evento) {
        ServletContext contexto = evento.getServletContext();
        contexto.setAttribute("inicioAplicacao", ZonedDateTime.now(ZoneId.of("America/Araguaina"))
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss z")));
        contexto.setAttribute("sessoesAtivas", new AtomicInteger());
        try {
            Class.forName("org.postgresql.Driver");
            try (Connection conexao = ConnectionFactory.conectar()) {
                if (!conexao.isValid(5)) {
                    throw new SQLException("A conexão PostgreSQL não respondeu.");
                }
            }
            contexto.log("Conexão com o PostgreSQL verificada.");
        } catch (ClassNotFoundException | SQLException erro) {
            throw new IllegalStateException("Falha ao conectar ao PostgreSQL na inicialização.", erro);
        }
    }
}
