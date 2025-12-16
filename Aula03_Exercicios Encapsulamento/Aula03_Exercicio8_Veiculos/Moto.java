
package Aula03_Exercicio8_Veiculos;


public class Moto implements Veiculos{

    @Override
    public void acelerar() { 
        System.out.println("a moto esta acelerando");
    }

    @Override
    public void frear() {
        System.out.println("A moto esta freando");
    }

    @Override
    public void virar(String direcao) {
        System.out.println("A moto virou para a " + direcao + ".");
    }
    
}
