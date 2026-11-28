package industriaTest.Unit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import industria.CervezaArtesanal;

public class TestLLenarjunit {

	@Test
	public void testLlenarMaquina() {
		
		CervezaArtesanal club = new CervezaArtesanal("club", "Artesanal", 0.02, 3000, 0,"ghk");
		
		System.out.println("==================LLenando Maquina============");
		club.llenarMaquina();
		assertEquals(2900,club.getCantidadActual(),00001);
		
		
	}
}
