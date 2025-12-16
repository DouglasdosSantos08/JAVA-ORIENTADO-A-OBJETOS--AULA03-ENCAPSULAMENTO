
package Aula03_Exercicio19_ReservaHotel;


public class Suite implements Quarto {

    @Override
    public void obterTipo() {
        System.out.println("Quarto Suite");
        
    }

    @Override
    public void obterPrecoDiaria() {
        System.out.println("Diária R$ 950");
     
    }

    @Override
    public void reservar() {
        System.out.println("O Quarto foi Reservado.");
    }
}
