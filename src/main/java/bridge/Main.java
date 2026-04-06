package bridge;

public class Main {
    public static void main(String[] args) {

        Bicicleta bicicleta1 = new BicicletaPasseio(1000f);
        bicicleta1.setMarcaBicicleta(new MarcaCaloi());

        Bicicleta bicicleta2 = new BicicletaMontanha(2000f);
        bicicleta2.setMarcaBicicleta(new MarcaMonark());

        Bicicleta bicicleta3 = new BicicletaEletrica(3000f);
        bicicleta3.setMarcaBicicleta(new MarcaSpecialized());

        System.out.println(bicicleta1.getModelo() + " - " 
                + bicicleta1.marcaBicicleta.nomeMarca()
                + " = R$ " + bicicleta1.calcularValor());

        System.out.println(bicicleta2.getModelo() + " - " 
                + bicicleta2.marcaBicicleta.nomeMarca()
                + " = R$ " + bicicleta2.calcularValor());

        System.out.println(bicicleta3.getModelo() + " - " 
                + bicicleta3.marcaBicicleta.nomeMarca()
                + " = R$ " + bicicleta3.calcularValor());
    }
}