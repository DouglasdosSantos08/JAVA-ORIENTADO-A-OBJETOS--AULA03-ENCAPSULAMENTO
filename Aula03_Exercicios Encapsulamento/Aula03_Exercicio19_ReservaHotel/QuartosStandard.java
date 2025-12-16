
package Aula03_Exercicio19_ReservaHotel;

public class QuartosStandard implements Quarto {

    @Override
    public void obterTipo() {
        System.out.println("Quarto Standard");
    }

    @Override
    public void obterPrecoDiaria() {
        System.out.println("Diária R$ 450");
    }

    @Override
    public void reservar() {
        System.out.println("O Quarto já foi reservado");
        
    }
    
}
