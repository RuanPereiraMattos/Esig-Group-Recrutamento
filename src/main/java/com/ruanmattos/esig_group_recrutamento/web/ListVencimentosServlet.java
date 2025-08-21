package com.ruanmattos.esig_group_recrutamento.web;

import java.io.IOException;

import com.ruanmattos.esig_group_recrutamento.dao.VencimentoDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/vencimentos")
public class ListVencimentosServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setAttribute("vencimentos", new VencimentoDAO(getServletContext()).listar());
		req.getRequestDispatcher("/WEB-INF/vencimentos.jsp").forward(req, resp);
	}
}
