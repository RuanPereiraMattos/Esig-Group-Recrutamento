package com.ruanmattos.esig_group_recrutamento.web;

import java.io.IOException;

import com.ruanmattos.esig_group_recrutamento.dao.SalarioConsolidadoDAO;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/calcular")
public class CalcularServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		ServletContext ctx = getServletContext();
		new Thread(() -> {
			try {
				new SalarioConsolidadoDAO(ctx).recalcularTodos();
				ctx.log("Recalculo de salários finalizado.");
			} catch (Exception e) {
				ctx.log("Erro no recalculo: " + e.getMessage(), e);
			}
		}).start();
		req.setAttribute("msg", "Cálculo iniciado em background. Atualize a página em alguns segundos.");
		req.getRequestDispatcher("/WEB-INF/started.jsp").forward(req, resp);
	}
}
