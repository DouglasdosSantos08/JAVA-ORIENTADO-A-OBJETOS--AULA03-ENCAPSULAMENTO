
package Aula03_Exercicio06_Eletronicos;


public class Celular implements DispositivosEletronicos {

  
    public void ligar() {
        System.out.println("Iniciando Motorola G22");
    }


    public void desligar() {
        System.out.println("Desligando");
    }

    
    public void obterStatus() {
        System.out.println("80% de bateria");
        System.out.println("Está conectado no Wifi");
        System.out.println("Aumentar Volume");
        System.out.println("Diminuir Volume");
        System.out.println("Aumentar Brilho");
        System.out.println("Diminuir Brilho");
    }
    
}
