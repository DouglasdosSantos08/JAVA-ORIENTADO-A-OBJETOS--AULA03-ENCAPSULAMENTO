
package Aula03_Exercicio8_Veiculos;


public class Carro implements Veiculos {

    @Override
    public void acelerar() {
        System.out.println("O carro está acelerando");
    }

    @Override
    public void frear() {
        System.out.println("o carro está freando");
    }

    @Override
    public void virar(String direcao) {
        System.out.println("O carro virou para a " + direcao + ".");
    }
    
    
    
}
