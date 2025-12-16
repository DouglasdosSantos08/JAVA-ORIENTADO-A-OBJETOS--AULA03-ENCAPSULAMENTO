
package Aula03_Exercicio06_Eletronicos;


public class Televisao implements DispositivosEletronicos {

  
    public void ligar() {
        System.out.println("Ligando Smart Tv");
    }

    
    public void desligar() {
        System.out.println("Desligando Smart Tv");
    }


    public void obterStatus() {
        System.out.println("Configurações");
        System.out.println("Aumentar Volume");
        System.out.println("Diminuir Volume");

        
    }
    
    
    
}
