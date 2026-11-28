
package industriaTest.Unit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import industria.CervezaArtesanal;

public class TestServirCervezaIA {

    // Tolerancia para comparar valores double.
    private final double tolerancia = 0.0001;

    @Test
    public void testServirConConstructorCompleto() {

        // Se utiliza el constructor completo.
        CervezaArtesanal cerveza = new CervezaArtesanal(
                "Artesanal",
                "Cerveza rubia",
                0.05,
                10000,
                0,"bnm"
        );

        // Se recarga la máquina con 500 ml.
        cerveza.recargarCerveza(500);

        // Se sirven 200 ml.
        double resultado = cerveza.servirCervaza(200);

        // Valida el valor que debe pagar el cliente.
        assertEquals(10.0, resultado, tolerancia);

        // Valida que queden 300 ml en la máquina.
        assertEquals(300.0, cerveza.getCantidadActual(), tolerancia);
    }

    @Test
    public void testServirConConstructorSimple() {

        // Se utiliza el constructor de tres parámetros.
        CervezaArtesanal cerveza = new CervezaArtesanal(
                "Artesanal",
                "Cerveza rubia",
                0.05,"xcv"
        );

        // Se recarga la máquina con 500 ml.
        cerveza.recargarCerveza(500);

        // Se sirven 100 ml.
        double resultado = cerveza.servirCervaza(100);

        // Valida el valor a pagar.
        assertEquals(5.0, resultado, tolerancia);

        // Valida la cantidad restante.
        assertEquals(400.0, cerveza.getCantidadActual(), tolerancia);
    }

    @Test
    public void testServirCantidadExactaDisponible() {

        CervezaArtesanal cerveza = new CervezaArtesanal(
                "Artesanal", "Cerveza rubia", 0.05, 1000, 0,"tyu"
        );

        cerveza.recargarCerveza(500);

        // Valida que se pueda servir toda la cerveza disponible.
        double resultado = cerveza.servirCervaza(500);

        assertEquals(25.0, resultado, tolerancia);

        // Valida que la máquina quede sin cerveza.
        assertEquals(0.0, cerveza.getCantidadActual(), tolerancia);
    }

    @Test
    public void testServirMasCantidadDisponible() {

        CervezaArtesanal cerveza = new CervezaArtesanal(
                "Artesanal", "Cerveza rubia", 0.05, 1000, 0,"ert"
        );

        cerveza.recargarCerveza(500);

        // Se solicita más cerveza de la que está disponible.
        double resultado = cerveza.servirCervaza(600);

        // Valida que no se cobre nada.
        assertEquals(0.0, resultado, tolerancia);

        // Valida que la cantidad disponible no se modifique.
        assertEquals(500.0, cerveza.getCantidadActual(), tolerancia);
    }

    @Test
    public void testServirSinCervezaDisponible() {

        CervezaArtesanal cerveza = new CervezaArtesanal(
                "Artesanal", "Cerveza rubia", 0.05, 1000, 0,"chj"
        );

        // La máquina comienza vacía.
        double resultado = cerveza.servirCervaza(100);

        // Valida que no se cobre nada.
        assertEquals(0.0, resultado, tolerancia);

        // Valida que la máquina siga vacía.
        assertEquals(0.0, cerveza.getCantidadActual(), tolerancia);
    }

    @Test
    public void testServirCantidadCero() {

        CervezaArtesanal cerveza = new CervezaArtesanal(
                "Artesanal", "Cerveza rubia", 0.05, 1000, 0,"ghb"
        );

        cerveza.recargarCerveza(500);

        // Se solicita servir cero mililitros.
        double resultado = cerveza.servirCervaza(0);

        // Valida que el valor a pagar sea cero.
        assertEquals(0.0, resultado, tolerancia);

        // Valida que la cantidad disponible permanezca igual.
        assertEquals(500.0, cerveza.getCantidadActual(), tolerancia);
    }

    @Test
    public void testServirVariasVeces() {

        CervezaArtesanal cerveza = new CervezaArtesanal(
                "Artesanal", "Cerveza rubia", 0.05, 1000, 0,"ibd"
        );

        cerveza.recargarCerveza(500);

        // Primera venta de 200 ml.
        double primerResultado = cerveza.servirCervaza(200);

        assertEquals(10.0, primerResultado, tolerancia);
        assertEquals(300.0, cerveza.getCantidadActual(), tolerancia);

        // Segunda venta de 100 ml.
        double segundoResultado = cerveza.servirCervaza(100);

        assertEquals(5.0, segundoResultado, tolerancia);
        assertEquals(200.0, cerveza.getCantidadActual(), tolerancia);
    }
}
