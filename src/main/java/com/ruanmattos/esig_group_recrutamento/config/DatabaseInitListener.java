package com.ruanmattos.esig_group_recrutamento.config;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;

public class DatabaseInitListener implements ServletContextListener {
	@Override
	public void contextInitialized(ServletContextEvent sce) {
		ServletContext ctx = sce.getServletContext();
		try {
			/*
			 * Connection conn = ConnectionFactory.getConnection(ctx); try (InputStream
			 * schema = ctx.getResourceAsStream("/WEB-INF/classes/schema.sql")) {
			 * ConnectionFactory.runScript(conn, schema); }
			 */
			/*
			 * try (InputStream data = ctx.getResourceAsStream("/WEB-INF/classes/data.sql"))
			 * { ConnectionFactory.runScript(conn, data); }
			 */
			// ctx.log("[DatabaseInitListener] Schema e dados inicializados.");
		} catch (Exception e) {
			ctx.log("[DatabaseInitListener] Falha ao inicializar DB: " + e.getMessage(), e);
			throw new RuntimeException("Falha ao inicializar DB", e);
		}
	}
}
