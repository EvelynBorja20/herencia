package com.krakedev.herencia;

public class Hijo extends Padre {
	private int juguetes;

	public Hijo() {
		super();
	}

	public Hijo(String nombre, int defectos, int virtudes, int juguetes) {
		super(nombre, defectos, virtudes);
		this.juguetes = juguetes;
	}

	public int getJuguetes() {
		return juguetes;
	}

	public void setJuguetes(int juguetes) {
		this.juguetes = juguetes;
	}

	@Override
	public void ahorrar(double monto) {
		if (monto > 0) {
			super.ahorrar(monto * 0.5);
		}
	}

	@Override
	public String toString() {
		return super.toString() + " | Juguetes: " + juguetes;
	}
}
