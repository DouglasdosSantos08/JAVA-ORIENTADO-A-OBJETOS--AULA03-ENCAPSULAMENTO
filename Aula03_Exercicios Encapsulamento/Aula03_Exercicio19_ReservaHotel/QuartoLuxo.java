
package Aula03_Exercicio19_ReservaHotel;


public class QuartoLuxo implements Quarto {

    @Override
    public void obterTipo() {
        System.out.println("Quarto de Luxo");
    }

    @Override
    public void obterPrecoDiaria() {
        System.out.println("Preço Diaria R$ 2,000");
    }

    @Override
    public void reservar() {
        System.out.println("o Quarto foi Reservado.");
    }
    
}
