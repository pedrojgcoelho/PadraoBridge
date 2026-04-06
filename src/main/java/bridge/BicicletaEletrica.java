package bridge;

public class BicicletaEletrica extends Bicicleta {

    public BicicletaEletrica(float valorBase) {
        super(valorBase);
    }

    public float calcularValor() {
        return (this.valorBase * 1.5f) * (1 + this.marcaBicicleta.percentualAcrescimo());
    }

    public String getModelo() {
        return "Bicicleta Elétrica";
    }
}