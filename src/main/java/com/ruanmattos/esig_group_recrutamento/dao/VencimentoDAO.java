package com.ruanmattos.esig_group_recrutamento.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.ruanmattos.esig_group_recrutamento.config.ConnectionFactory;
import com.ruanmattos.esig_group_recrutamento.model.Vencimento;

import jakarta.servlet.ServletContext;

public class VencimentoDAO {
	private final ServletContext ctx;

	public VencimentoDAO(ServletContext ctx) {
		this.ctx = ctx;
	}

	public List<Vencimento> listar() {
		List<Vencimento> list = new ArrayList<>();
		try {
			Connection c = ConnectionFactory.getConnection(ctx);
			try (PreparedStatement ps = c.prepareStatement("SELECT * FROM vencimentos ORDER BY id")) {
				try (ResultSet rs = ps.executeQuery()) {
					while (rs.next()) {
						Vencimento v = new Vencimento();
						v.setId(rs.getInt("id"));
						v.setDescricao(rs.getString("descricao"));
						v.setValor(rs.getInt("valor"));
						v.setTipo(rs.getString("tipo"));
						list.add(v);
					}
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		return list;
	}

	public Vencimento listarPorId(int id) {
		Vencimento v = null;
		try {
			Connection c = ConnectionFactory.getConnection(ctx);
			try (PreparedStatement ps = c.prepareStatement("SELECT * FROM vencimentos WHERE id = ?")) {
				ps.setInt(1, id);
				try (ResultSet rs = ps.executeQuery()) {
					while (rs.next()) {
						v = new Vencimento();
						v.setId(rs.getInt("id"));
						v.setDescricao(rs.getString("descricao"));
						v.setValor(rs.getInt("valor"));
						v.setTipo(rs.getString("tipo"));
						// list.add(v);
					}
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		return v;
	}

}
