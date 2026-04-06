package bridge;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BicicletaPasseioTest {

    @Test
    void deveRetornarValorBicicletaPasseioComMarcaCaloi() {
        MarcaBicicleta marca = new MarcaCaloi();
        BicicletaPasseio bicicleta = new BicicletaPasseio(1000.0f);
        bicicleta.setMarcaBicicleta(marca);
        assertEquals(1050.0f, bicicleta.calcularValor(), 0.01f);
    }

    @Test
    void deveRetornarValorBicicletaPasseioComMarcaSpecialized() {
        MarcaBicicleta marca = new MarcaSpecialized();
        BicicletaPasseio bicicleta = new BicicletaPasseio(1000.0f);
        bicicleta.setMarcaBicicleta(marca);
        assertEquals(1200.0f, bicicleta.calcularValor(), 0.01f);
    }
}