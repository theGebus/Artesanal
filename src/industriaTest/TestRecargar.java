package industriaTest;

import industria.CervezaArtesanal;

public class TestRecargar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		boolean resultado;
		
		CervezaArtesanal club = new CervezaArtesanal("Club", "Artesanal", 2, 3000, 100,"ghr");
		
		club.llenarMaquina();
		club.imprimir();
		System.out.println("================Estado Inicial====================");
		club.imprimir();
		System.out.println("================Estado Recargado====================");
		resultado=club.recargarCerveza(2000);
		System.out.println("Se regardo correctamente "+resultado);
		club.imprimir();
		System.out.println("================Estado Recargado N°2====================");
		resultado = club.recargarCerveza(10000);
		System.out.println("Se regardo correctamente "+resultado);
		club.imprimir();
	}

}
