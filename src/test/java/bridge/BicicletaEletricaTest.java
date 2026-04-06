package bridge;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BicicletaEletricaTest {

    @Test
    void deveRetornarValorBicicletaEletricaComMarcaCaloi() {
        MarcaBicicleta marca = new MarcaCaloi();
        BicicletaEletrica bicicleta = new BicicletaEletrica(3000.0f);
        bicicleta.setMarcaBicicleta(marca);
        assertEquals(4725.0f, bicicleta.calcularValor(), 0.01f);
    }

    @Test
    void deveRetornarValorBicicletaEletricaComMarcaSpecialized() {
        MarcaBicicleta marca = new MarcaSpecialized();
        BicicletaEletrica bicicleta = new BicicletaEletrica(3000.0f);
        bicicleta.setMarcaBicicleta(marca);
        assertEquals(5400.0f, bicicleta.calcularValor(), 0.01f);
    }
}