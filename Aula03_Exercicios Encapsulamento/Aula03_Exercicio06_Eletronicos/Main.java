
package Aula03_Exercicio06_Eletronicos;


public class Main {
    
    public static void main(String[] args) {
        
         Celular ce = new Celular();
        Radio ra = new Radio();
        Televisao te = new Televisao();

        System.out.println("DISPOSITIVOS ELETRÔNICOS");
        System.out.println();

        System.out.println("Celular: ");
         System.out.println("");
        ce.ligar();
         System.out.println("");
        ce.desligar();
         System.out.println("");
        ce.obterStatus();
         System.out.println("");
        System.out.println("");
        System.out.println("Rádio: ");
         System.out.println("");
        ra.ligar();
         System.out.println("");
        ra.desligar();
         System.out.println("");
        ra.obterStatus();
         System.out.println("");
        System.out.println("");
        System.out.println("Televisão: ");
         System.out.println("");
        te.ligar();
         System.out.println("");
        te.desligar();
         System.out.println("");
        te.obterStatus();
         System.out.println("");
       
    }
    
}
