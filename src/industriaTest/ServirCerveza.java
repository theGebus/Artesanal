package industriaTest;

import industria.CervezaArtesanal;

public class ServirCerveza {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	
		
		CervezaArtesanal club = new CervezaArtesanal("Club", "Artesanal", 2, 3000, 100,"ghj");
		
		System.out.println("================Estado Inicial====================");
		club.imprimir();
		
		System.out.println("================LLenando Maquina====================");
		club.llenarMaquina();
		club.imprimir();
		
		System.out.println("================Servir Cervaza====================");
		
		double valor;
		
		valor=club.servirCervaza(200);
		System.out.println("Valor a pagar: "+valor);
	}

}
