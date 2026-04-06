package bridge;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BicicletaMontanhaTest {

    @Test
    void deveRetornarValorBicicletaMontanhaComMarcaCaloi() {
        MarcaBicicleta marca = new MarcaCaloi();
        BicicletaMontanha bicicleta = new BicicletaMontanha(2000.0f);
        bicicleta.setMarcaBicicleta(marca);
        assertEquals(2520.0f, bicicleta.calcularValor(), 0.01f);
    }

    @Test
    void deveRetornarValorBicicletaMontanhaComMarcaMonark() {
        MarcaBicicleta marca = new MarcaMonark();
        BicicletaMontanha bicicleta = new BicicletaMontanha(2000.0f);
        bicicleta.setMarcaBicicleta(marca);
        assertEquals(2592.0f, bicicleta.calcularValor(), 0.01f);
    }
}