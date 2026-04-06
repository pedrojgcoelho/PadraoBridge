package bridge;

public class BicicletaPasseio extends Bicicleta {

    public BicicletaPasseio(float valorBase) {
        super(valorBase);
    }

    public float calcularValor() {
        return this.valorBase * (1 + this.marcaBicicleta.percentualAcrescimo());
    }

    public String getModelo() {
        return "Bicicleta de Passeio";
    }
}