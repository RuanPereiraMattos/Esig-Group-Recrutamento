package com.ruanmattos.esig_group_recrutamento.model;

public class Vencimento {

	private int id;
	private String descricao;
	private int valor;
	private String tipo;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public int getValor() {
		return valor;
	}

	public void setValor(int valor) {
		this.valor = valor;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	@Override
	public String toString() {
		return "Vencimento [id=" + id + ", descricao=" + descricao + ", valor=" + valor + ", tipo=" + tipo + "]";
	}

}
