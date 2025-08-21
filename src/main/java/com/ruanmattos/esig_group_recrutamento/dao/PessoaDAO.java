package com.ruanmattos.esig_group_recrutamento.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.ruanmattos.esig_group_recrutamento.config.ConnectionFactory;
import com.ruanmattos.esig_group_recrutamento.model.Pessoa;

import jakarta.servlet.ServletContext;

public class PessoaDAO {
	private final ServletContext ctx;

	public PessoaDAO(ServletContext ctx) {
		this.ctx = ctx;
	}

	public List<Pessoa> listar() {
		List<Pessoa> list = new ArrayList<>();
		try {
			Connection c = ConnectionFactory.getConnection(ctx);
			try (PreparedStatement ps = c.prepareStatement("SELECT * FROM pessoa ORDER BY id")) {
				try (ResultSet rs = ps.executeQuery()) {
					while (rs.next()) {
						Pessoa p = new Pessoa();
						p.setId(rs.getInt("id"));
						p.setNome(rs.getString("nome"));
						p.setCidade(rs.getString("cidade"));
						p.setEmail(rs.getString("email"));
						p.setCep(rs.getString("cep"));
						p.setEndereco(rs.getString("endereco"));
						p.setPais(rs.getString("pais"));
						p.setUsuario(rs.getString("usuario"));
						p.setTelefone(rs.getString("telefone"));
						p.setDataNascimento(rs.getDate("data_nascimento"));
						int cid = rs.getInt("cargo_id");
						p.setCargoId(rs.wasNull() ? null : cid);
						list.add(p);
					}
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		return list;
	}

	public Pessoa porId(int id) {
		Pessoa p = null;
		try {
			Connection c = ConnectionFactory.getConnection(ctx);
			try (PreparedStatement ps = c.prepareStatement("SELECT * FROM pessoa WHERE id = " + id)) {
				try (ResultSet rs = ps.executeQuery()) {
					while (rs.next()) {
						p = new Pessoa();
						p.setId(rs.getInt("id"));
						p.setNome(rs.getString("nome"));
						p.setCidade(rs.getString("cidade"));
						p.setEmail(rs.getString("email"));
						p.setCep(rs.getString("cep"));
						p.setEndereco(rs.getString("endereco"));
						p.setPais(rs.getString("pais"));
						p.setUsuario(rs.getString("usuario"));
						p.setTelefone(rs.getString("telefone"));
						p.setDataNascimento(rs.getDate("data_nascimento"));
						int cid = rs.getInt("cargo_id");
						p.setCargoId(rs.wasNull() ? null : cid);
						// list.add(p);
					}
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		return p;
	}
}
