package industriaTest;

import industria.CervezaArtesanal;

public class TestCervezaArtesanal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CervezaArtesanal club = new CervezaArtesanal("Club","Artesanal",2,3000,100,"vhe");
		System.out.println("====================================");
		club.imprimir();
		club.llenarMaquina();
		club.imprimir();
		
		CervezaArtesanal negra = new CervezaArtesanal("Club","Artesanal",20,"bhd");
		System.out.println("====================================");
		negra.imprimir();
		negra.recargarCerveza(2000);
		negra.imprimir();
	}

}
