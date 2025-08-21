package com.ruanmattos.esig_group_recrutamento.web;

import java.io.IOException;

import com.ruanmattos.esig_group_recrutamento.dao.CargoDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/cargos")
public class ListCargosServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setAttribute("cargos", new CargoDAO(getServletContext()).listar());
		req.getRequestDispatcher("/WEB-INF/cargos.jsp").forward(req, resp);
	}
}
