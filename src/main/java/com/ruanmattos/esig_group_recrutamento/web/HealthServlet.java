package com.ruanmattos.esig_group_recrutamento.web;

import java.io.IOException;
import java.sql.Connection;

import com.ruanmattos.esig_group_recrutamento.config.ConnectionFactory;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/health")
public class HealthServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/plain; charset=UTF-8");
		try {
			Connection c = ConnectionFactory.getConnection(getServletContext());
			boolean ok = (c != null && !c.isClosed());
			resp.getWriter().println("DB connection: " + (ok ? "OK" : "NOT OK"));
		} catch (Exception e) {
			resp.setStatus(500);
			resp.getWriter().println("DB connection ERROR: " + e.getMessage());
		}
	}
}
