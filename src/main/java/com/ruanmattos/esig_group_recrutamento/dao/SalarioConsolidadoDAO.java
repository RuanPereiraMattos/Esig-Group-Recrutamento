package com.ruanmattos.esig_group_recrutamento.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.ruanmattos.esig_group_recrutamento.config.ConnectionFactory;
import com.ruanmattos.esig_group_recrutamento.model.Cargo;
import com.ruanmattos.esig_group_recrutamento.model.CargoVencimentos;
import com.ruanmattos.esig_group_recrutamento.model.Pessoa;
import com.ruanmattos.esig_group_recrutamento.model.SalarioPessoaConsolidado;
import com.ruanmattos.esig_group_recrutamento.model.Vencimento;

import jakarta.servlet.ServletContext;

public class SalarioConsolidadoDAO {
	private final ServletContext ctx;

	public SalarioConsolidadoDAO(ServletContext ctx) {
		this.ctx = ctx;
	}

	public List<SalarioPessoaConsolidado> listar() {
		List<SalarioPessoaConsolidado> list = new ArrayList<>();
		try {
			Connection c = ConnectionFactory.getConnection(ctx);
			try (PreparedStatement ps = c
					.prepareStatement("SELECT * FROM pessoa_salario_consolidado ORDER BY pessoa_id")) {
				try (ResultSet rs = ps.executeQuery()) {
					while (rs.next()) {
						SalarioPessoaConsolidado s = new SalarioPessoaConsolidado();
						s.setPessoaId(rs.getInt("pessoa_id"));
						s.setNomePessoa(rs.getString("nome_pessoa"));
						s.setNomeCargo(rs.getString("nome_cargo"));
						s.setSalario(rs.getInt("salario"));
						list.add(s);
					}
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		return list;
	}

	public boolean isVazio() {
		try {
			Connection c = ConnectionFactory.getConnection(ctx);
			try (PreparedStatement ps = c.prepareStatement("SELECT COUNT(*) FROM pessoa_salario_consolidado")) {
				try (ResultSet rs = ps.executeQuery()) {
					rs.next();
					return rs.getInt(1) == 0;
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	public void recalcularTodos() {
		// try {
		Connection c = ConnectionFactory.getConnection(ctx);

		PessoaDAO pessoaDAO = new PessoaDAO(ctx);
		CargoDAO cargoDAO = new CargoDAO(ctx);
		VencimentoDAO vencimentoDAO = new VencimentoDAO(ctx);
		CargoVencimentosDAO cargoVencimentosDAO = new CargoVencimentosDAO(ctx);

		if (!isVazio()) {
			new Thread(() -> {

				List<SalarioPessoaConsolidado> salarioPessoaConsolidadosList = listar();

				for (SalarioPessoaConsolidado spc : salarioPessoaConsolidadosList) {

					Pessoa pessoa = pessoaDAO.porId(spc.getPessoaId());
					Cargo cargo = cargoDAO.porCargoId(pessoa.getCargoId());
					List<CargoVencimentos> cargoVencimentosList = cargoVencimentosDAO
							.listarPorIdCargo(pessoa.getCargoId());

					for (CargoVencimentos cv : cargoVencimentosList) {

						for (Vencimento v : vencimentoDAO.listar()) {

							if (v.getId() == cv.getVencimento_id()) {
								if (v.getTipo().equals("CREDITO")) {
									spc.setSalario(spc.getSalario() + v.getValor());
								} else if (v.getTipo().equals("DEBITO")) {
									spc.setSalario(spc.getSalario() - v.getValor());
								}
							}
						}
					}

				}

				try {
					String sql = "UPDATE pessoa_salario_consolidado SET salario = ? WHERE pessoa_id = ?";
					PreparedStatement ps = c.prepareStatement(sql);
					for (SalarioPessoaConsolidado spc : salarioPessoaConsolidadosList) {
						ps.setInt(1, spc.getSalario());
						ps.setInt(2, spc.getPessoaId());
						int executeUpdate = ps.executeUpdate();
					}

				} catch (SQLException e) {
					e.printStackTrace();
				}

			}, "Thread salarios em execução").start();
		} else {// Vazior
			new Thread(() -> {
				List<SalarioPessoaConsolidado> salarioPessoaConsolidados = new ArrayList<SalarioPessoaConsolidado>();
				for (Pessoa pessoa : pessoaDAO.listar()) {
					Cargo cargo = cargoDAO.porCargoId(pessoa.getCargoId());
					List<CargoVencimentos> cargoVencimentoList = cargoVencimentosDAO.listarPorIdCargo(cargo.getId());
					for (CargoVencimentos cv : cargoVencimentoList) {
						Vencimento v = vencimentoDAO.listarPorId(cv.getVencimento_id());
						if (v.getTipo().equals("CREDITO")) {
							boolean pessoaJaExiste = false;
							for (SalarioPessoaConsolidado spc : salarioPessoaConsolidados) {
								if (spc.getPessoaId() == pessoa.getId()) {
									spc.setSalario(spc.getSalario() + v.getValor());
									pessoaJaExiste = true;
									break;
								}
							}
							if (!pessoaJaExiste) {
								SalarioPessoaConsolidado spc = new SalarioPessoaConsolidado();
								spc.setPessoaId(pessoa.getId());
								spc.setNomePessoa(pessoa.getNome());
								spc.setNomeCargo(cargo.getNome());
								spc.setSalario(v.getValor());
								salarioPessoaConsolidados.add(spc);

							}
						} else {
							boolean pessoaJaExiste = false;
							for (SalarioPessoaConsolidado spc : salarioPessoaConsolidados) {
								if (spc.getPessoaId() == pessoa.getId()) {
									spc.setSalario(spc.getSalario() - v.getValor());
									pessoaJaExiste = true;
									break;
								}
							}
							if (!pessoaJaExiste) {
								SalarioPessoaConsolidado spc = new SalarioPessoaConsolidado();
								spc.setPessoaId(pessoa.getId());
								spc.setNomePessoa(pessoa.getNome());
								spc.setNomeCargo(cargo.getNome());
								spc.setSalario(v.getValor());
								salarioPessoaConsolidados.add(spc);
							}
						}
					}
				}
				salarioPessoaConsolidados.forEach(spc -> System.out.println(spc));
				try {
					String sql = "INSERT INTO pessoa_salario_consolidado(pessoa_id, nome_pessoa, nome_cargo, salario) VALUES (?, ?, ?, ?)";
					PreparedStatement ps = c.prepareStatement(sql);
					for (SalarioPessoaConsolidado spc : salarioPessoaConsolidados) {
						ps.setInt(1, spc.getPessoaId());
						ps.setString(2, spc.getNomePessoa());
						ps.setString(3, spc.getNomeCargo());
						ps.setInt(4, spc.getSalario());
						int executeUpdate = ps.executeUpdate();
					}
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}, "Thread salarios em execução").start();
		}

	}
}
