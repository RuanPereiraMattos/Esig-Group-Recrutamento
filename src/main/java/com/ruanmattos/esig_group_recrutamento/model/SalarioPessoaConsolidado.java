package com.ruanmattos.esig_group_recrutamento.model;

public class SalarioPessoaConsolidado {

	private int pessoaId;
	private String nomePessoa;
	private String nomeCargo;
	private int salario;

	public SalarioPessoaConsolidado() {

	}

	public SalarioPessoaConsolidado(int pessoaId, String nomePessoa, String nomeCargo, int salario) {
		this.pessoaId = pessoaId;
		this.nomePessoa = nomePessoa;
		this.nomeCargo = nomeCargo;
		this.salario = salario;
	}

	public int getPessoaId() {
		return pessoaId;
	}

	public void setPessoaId(int pessoaId) {
		this.pessoaId = pessoaId;
	}

	public String getNomePessoa() {
		return nomePessoa;
	}

	public void setNomePessoa(String nomePessoa) {
		this.nomePessoa = nomePessoa;
	}

	public String getNomeCargo() {
		return nomeCargo;
	}

	public void setNomeCargo(String nomeCargo) {
		this.nomeCargo = nomeCargo;
	}

	public int getSalario() {
		return salario;
	}

	public void setSalario(int salario) {
		this.salario = salario;
	}

	@Override
	public String toString() {
		return "SalarioPessoaConsolidado [pessoaId=" + pessoaId + ", nomePessoa=" + nomePessoa + ", nomeCargo="
				+ nomeCargo + ", salario=" + salario + "]";
	}

}
