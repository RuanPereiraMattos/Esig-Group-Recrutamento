package com.ruanmattos.esig_group_recrutamento.web;

import java.io.IOException;

import com.ruanmattos.esig_group_recrutamento.dao.SalarioConsolidadoDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/listagem")
public class ListagemServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		SalarioConsolidadoDAO dao = new SalarioConsolidadoDAO(getServletContext());
		req.setAttribute("vazio", dao.isVazio());
		req.setAttribute("consolidado", dao.listar());
		req.getRequestDispatcher("/WEB-INF/listagem.jsp").forward(req, resp);
	}
}
