
package Aula03_Exercicio8_Veiculos;


public class Main {
    

    public static void main(String[] args) {

         Veiculos carro = new Carro();
        Veiculos moto = new Moto();
        Veiculos  bike = new Bicicleta();

        carro.acelerar();
        carro.virar("direita");
        carro.frear();

        System.out.println();

        moto.acelerar();
        moto.virar("esquerda");
        moto.frear();

        System.out.println();

        bike.acelerar();
        bike.virar("direita");
        bike.frear();
    }
}

    

