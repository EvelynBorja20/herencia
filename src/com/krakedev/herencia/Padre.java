package com.krakedev.herencia;

public class Padre {
	private String nombre;
	private int defectos;
	private int virtudes;
	private double totalAhorrado;

	public Padre() {
		this.totalAhorrado = 0.0;
	}

	public Padre(String nombre, int defectos, int virtudes) {
		this.nombre = nombre;
		this.defectos = defectos;
		this.virtudes = virtudes;
		this.totalAhorrado = 0.0;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getDefectos() {
		return defectos;
	}

	public void setDefectos(int defectos) {
		this.defectos = defectos;
	}

	public int getVirtudes() {
		return virtudes;
	}

	public void setVirtudes(int virtudes) {
		this.virtudes = virtudes;
	}

	public double getTotalAhorrado() {
		return totalAhorrado;
	}

	public void setTotalAhorrado(double totalAhorrado) {
		this.totalAhorrado = totalAhorrado;
	}

	public void ahorrar(double monto) {
		if (monto > 0) {
			totalAhorrado += monto;
		}
	}

	@Override
	public String toString() {
		return "Nombre: " + nombre
				+ " | Defectos: " + defectos
				+ " | Virtudes: " + virtudes
				+ " | Total ahorrado: $" + totalAhorrado;
	}
}
