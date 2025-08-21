package com.ruanmattos.esig_group_recrutamento.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.ruanmattos.esig_group_recrutamento.config.ConnectionFactory;
import com.ruanmattos.esig_group_recrutamento.model.CargoVencimentos;

import jakarta.servlet.ServletContext;

public class CargoVencimentosDAO {

	private final ServletContext ctx;

	public CargoVencimentosDAO(ServletContext ctx) {
		this.ctx = ctx;
	}

	public List<CargoVencimentos> listar() {
		List<CargoVencimentos> list = new ArrayList<>();
		try {
			Connection c = ConnectionFactory.getConnection(ctx);
			try (PreparedStatement ps = c.prepareStatement("SELECT * FROM cargo_vencimentos")) {
				try (ResultSet rs = ps.executeQuery()) {
					while (rs.next()) {
						CargoVencimentos cv = new CargoVencimentos();
						cv.setId(rs.getInt("id"));
						cv.setCargo_id(rs.getInt("cargo_id"));
						cv.setVencimento_id(rs.getInt("vencimento_id"));
						list.add(cv);
					}
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		return list;
	}

	public List<CargoVencimentos> listarPorIdCargo(int id) {
		List<CargoVencimentos> list = new ArrayList<>();
		try {
			Connection c = ConnectionFactory.getConnection(ctx);
			try (PreparedStatement ps = c.prepareStatement("SELECT * FROM cargo_vencimentos WHERE cargo_id = " + id)) {
				try (ResultSet rs = ps.executeQuery()) {
					while (rs.next()) {
						CargoVencimentos cv = new CargoVencimentos();
						cv.setId(rs.getInt("id"));
						cv.setCargo_id(rs.getInt("cargo_id"));
						cv.setVencimento_id(rs.getInt("vencimento_id"));
						list.add(cv);
					}
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		return list;
	}
}
