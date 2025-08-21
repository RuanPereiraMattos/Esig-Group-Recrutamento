package com.ruanmattos.esig_group_recrutamento.config;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import jakarta.servlet.ServletContext;

public class ConnectionFactory {
	private static Connection connection;

	static class DbConfig {
		String url;
		String user;
		String pass;
	}

	private static DbConfig loadFromPersistenceLike(ServletContext ctx) {
		try (InputStream in = Thread.currentThread().getContextClassLoader()
				.getResourceAsStream("META-INF/mysql-persistence.xml")) {
			if (in == null) {
				throw new RuntimeException("Arquivo META-INF/mysql-persistence.xml não encontrado no classpath.");
			}
			DocumentBuilderFactory f = DocumentBuilderFactory.newInstance();
			f.setNamespaceAware(true);
			DocumentBuilder b = f.newDocumentBuilder();
			Document doc = b.parse(in);

			NodeList props = doc.getElementsByTagNameNS("*", "property");
			DbConfig c = new DbConfig();
			for (int i = 0; i < props.getLength(); i++) {
				Element el = (Element) props.item(i);
				String name = el.getAttribute("name");
				String val = el.getAttribute("value");
				if ("javax.persistence.jdbc.url".equals(name))
					c.url = val;
				else if ("javax.persistence.jdbc.user".equals(name))
					c.user = val;
				else if ("javax.persistence.jdbc.password".equals(name))
					c.pass = val;
			}
			if (c.url == null || c.url.isBlank()) {
				throw new RuntimeException("Propriedade obrigatória ausente: javax.persistence.jdbc.url");
			}
			if (c.user == null || c.user.isBlank()) {
				throw new RuntimeException("Propriedade obrigatória ausente: javax.persistence.jdbc.user");
			}
			if (c.pass == null)
				c.pass = "";
			ctx.log("[ConnectionFactory] Config lida do mysql-persistence.xml URL=" + safeUrl(c.url) + " user="
					+ c.user);
			return c;
		} catch (RuntimeException re) {
			throw re;
		} catch (Exception e) {
			throw new RuntimeException("Erro lendo META-INF/mysql-persistence.xml", e);
		}
	}

	private static String safeUrl(String url) {
		if (url == null)
			return null;
		return url.replaceAll("password=[^&]*", "password=***");
	}

	public static synchronized Connection getConnection(ServletContext ctx) {
		try {
			if (connection != null && !connection.isClosed())
				return connection;
		} catch (SQLException ignored) {
		}
		DbConfig cfg = loadFromPersistenceLike(ctx);
		try {
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
			} catch (ClassNotFoundException ignored) {
			}
			try {
				connection = DriverManager.getConnection(cfg.url, cfg.user, cfg.pass);
				connection.setAutoCommit(true);
				ctx.log("[ConnectionFactory] Conectado ao MySQL.");
				return connection;
			} catch (SQLException first) {
				if (isUnknownDb(first)) {
					ctx.log("[ConnectionFactory] Banco não existe. Tentando criar...");
					String dbName = extractDbName(cfg.url);
					String serverUrl = stripDbFromUrl(cfg.url);
					try (Connection c0 = DriverManager.getConnection(serverUrl, cfg.user, cfg.pass);
							Statement s0 = c0.createStatement()) {
						s0.executeUpdate("CREATE DATABASE IF NOT EXISTS `" + dbName
								+ "` CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci");
					}
					connection = DriverManager.getConnection(cfg.url, cfg.user, cfg.pass);
					connection.setAutoCommit(true);
					ctx.log("[ConnectionFactory] Banco criado e conexão estabelecida.");
					return connection;
				}
				throw first;
			}
		} catch (SQLException e) {
			ctx.log("[ConnectionFactory] Falha de conexão: " + e.getMessage(), e);
			throw new RuntimeException("Erro ao conectar MySQL", e);
		}
	}

	private static boolean isUnknownDb(SQLException e) {
		return e.getErrorCode() == 1049
				|| (e.getMessage() != null && e.getMessage().toLowerCase().contains("unknown database"));
	}

	private static String extractDbName(String url) {
		// jdbc:mysql://host[:port]/dbname?params
		String afterSlash = url.replaceFirst("jdbc:mysql://[^/]+/", "");
		String db = afterSlash.split("[?]")[0];
		if (db.contains("/"))
			db = db.substring(0, db.indexOf('/'));
		return db;
	}

	private static String stripDbFromUrl(String url) {
		// keep protocol and host:port, preserve query if any
		String prefix = url.substring(0, url.indexOf("//") + 2);
		String rest = url.substring(url.indexOf("//") + 2);
		String hostPort = rest.split("/", 2)[0];
		String query = "";
		if (url.contains("?")) {
			query = url.substring(url.indexOf("?")); // includes '?'
		}
		return "jdbc:mysql://" + hostPort + "/" + (query.isEmpty() ? "" : query);
	}

	public static void runScript(Connection conn, InputStream sqlStream) throws SQLException, java.io.IOException {
		String sql = new String(sqlStream.readAllBytes());
		for (String stmt : sql.split(";\\s*\\n")) {
			String s = stmt.trim();
			if (!s.isEmpty())
				try (Statement st = conn.createStatement()) {
					st.execute(s);
				}
		}
	}
}
