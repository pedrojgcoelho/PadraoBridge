package bridge;

public abstract class Bicicleta {

    protected MarcaBicicleta marcaBicicleta;
    protected float valorBase;

    public Bicicleta(float valorBase) {
        this.valorBase = valorBase;
    }

    public void setMarcaBicicleta(MarcaBicicleta marcaBicicleta) {
        this.marcaBicicleta = marcaBicicleta;
    }

    public void setValorBase(float valorBase) {
        this.valorBase = valorBase;
    }

    public abstract float calcularValor();
    public abstract String getModelo();
}