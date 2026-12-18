package com.krakedev.herencia.test;

import com.krakedev.herencia.Hija;
import com.krakedev.herencia.Hijo;
import com.krakedev.herencia.Padre;

public class TestAhorros {

	public static void main(String[] args) {
		double monto = 200.0;

		Padre padre = new Padre("Carlos", 3, 7);
		Hija hija = new Hija("Sofía", 1, 8);
		Hijo hijo = new Hijo("Mateo", 2, 5, 12);

		padre.ahorrar(monto);
		hija.ahorrar(monto);
		hijo.ahorrar(monto);

		System.out.println("=== RESULTADOS DE AHORROS (MONTO: $" + monto + ") ===");
		System.out.println(padre);
		System.out.println(hija);
		System.out.println(hijo);
	}
}
