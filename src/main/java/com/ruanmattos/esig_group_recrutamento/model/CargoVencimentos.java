package com.ruanmattos.esig_group_recrutamento.model;

public class CargoVencimentos {

	private int id;
	private int cargo_id;
	private int vencimento_id;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getCargo_id() {
		return cargo_id;
	}

	public void setCargo_id(int cargo_id) {
		this.cargo_id = cargo_id;
	}

	public int getVencimento_id() {
		return vencimento_id;
	}

	public void setVencimento_id(int vencimento_id) {
		this.vencimento_id = vencimento_id;
	}

	@Override
	public String toString() {
		return "CargoVencimentos [id=" + id + ", cargo_id=" + cargo_id + ", vencimento_id=" + vencimento_id + "]";
	}

}
