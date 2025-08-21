package com.ruanmattos.esig_group_recrutamento.web;

import java.io.IOException;

import com.ruanmattos.esig_group_recrutamento.dao.PessoaDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/pessoas")
public class ListPessoasServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setAttribute("pessoas", new PessoaDAO(getServletContext()).listar());
		req.getRequestDispatcher("/WEB-INF/pessoas.jsp").forward(req, resp);
	}
}
