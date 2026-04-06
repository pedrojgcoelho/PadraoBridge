package bridge;

public class MarcaSpecialized implements MarcaBicicleta {

    public float percentualAcrescimo() {
        return 0.20f;
    }

    public String nomeMarca() {
        return "Specialized";
    }
}