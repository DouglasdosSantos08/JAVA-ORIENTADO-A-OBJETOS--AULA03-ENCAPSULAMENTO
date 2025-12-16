
package Aula03_Exercicio19_ReservaHotel;

public class Main {
    
        public static void main(String[] args) {
        
            Quarto Stand = new QuartosStandard();
            Quarto Luxo = new QuartoLuxo();
            Quarto Suite = new Suite();
            
            Stand.obterTipo();
            Stand.obterPrecoDiaria();
            Stand.reservar();
            
            Luxo.obterTipo();
            Luxo.obterPrecoDiaria();
            Luxo.reservar();
            
            Suite.obterTipo();
            Suite.obterPrecoDiaria();
            Suite.reservar();
            
    }
    
    
}
