package bridge;

public class BicicletaMontanha extends Bicicleta {

    public BicicletaMontanha(float valorBase) {
        super(valorBase);
    }

    public float calcularValor() {
        return (this.valorBase * 1.2f) * (1 + this.marcaBicicleta.percentualAcrescimo());
    }

    public String getModelo() {
        return "Bicicleta de Montanha";
    }
}