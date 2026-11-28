package industriaTest.Unit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import industria.CervezaArtesanal;

public class TestRecargarJunit {
		@Test
		public void testRecargaExitosa() {
			
			CervezaArtesanal club = new CervezaArtesanal("club", "Artesanal", 0.02, 3000, 0,"thy");
			
			boolean resultado = club.recargarCerveza(3000);
			
			assertTrue(resultado);
			assertEquals(3000,club.getCantidadActual(),0.0001);
		}
		
		
		@Test
		public void testRecargaFallida() {
			
			CervezaArtesanal club = new CervezaArtesanal("Pilsener", "Artesanal", 0.02, 3000, 0,"vvb");
			club.recargarCerveza(1000);
			boolean resultado = club.recargarCerveza(2000);
			
			assertTrue(resultado);
			assertEquals(2900,club.getCantidadActual(),0.0001);
		}
}
