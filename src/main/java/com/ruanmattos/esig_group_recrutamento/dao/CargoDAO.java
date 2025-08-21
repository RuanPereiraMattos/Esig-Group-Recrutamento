package com.ruanmattos.esig_group_recrutamento.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.ruanmattos.esig_group_recrutamento.config.ConnectionFactory;
import com.ruanmattos.esig_group_recrutamento.model.Cargo;

import jakarta.servlet.ServletContext;

public class CargoDAO {
	private final ServletContext ctx;

	public CargoDAO(ServletContext ctx) {
		this.ctx = ctx;
	}

	public List<Cargo> listar() {
		List<Cargo> list = new ArrayList<>();
		try {
			Connection c = ConnectionFactory.getConnection(ctx);
			try (PreparedStatement ps = c.prepareStatement("SELECT * FROM cargo ORDER BY id")) {
				try (ResultSet rs = ps.executeQuery()) {
					while (rs.next()) {
						Cargo cg = new Cargo();
						cg.setId(rs.getInt("id"));
						cg.setNome(rs.getString("nome"));
						list.add(cg);
					}
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		return list;
	}

	public Cargo porCargoId(Integer id) {
		Cargo cargo = null;
		try {
			Connection c = ConnectionFactory.getConnection(ctx);
			try (PreparedStatement ps = c.prepareStatement("SELECT * FROM cargo WHERE id = " + id)) {
				try (ResultSet rs = ps.executeQuery()) {
					while (rs.next()) {
						Cargo cg = new Cargo();
						cg.setId(rs.getInt("id"));
						cg.setNome(rs.getString("nome"));
						cargo = cg;
						// list.add(cg);
					}
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		return cargo;
	}
}
