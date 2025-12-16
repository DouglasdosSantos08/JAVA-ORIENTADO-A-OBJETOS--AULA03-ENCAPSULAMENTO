
package Aula03_Exercicio8_Veiculos;

public class Bicicleta implements Veiculos{
 
    @Override
    public void acelerar() {
        System.out.println("voce comecou a acelerar");
    }

    @Override
    public void frear() {
          System.out.println("voce comecou a frear");
    }

    @Override
    public void virar(String direcao) {
        System.out.println("A bicicleta virou para a " + direcao + "");
    }
   
    
    
}
