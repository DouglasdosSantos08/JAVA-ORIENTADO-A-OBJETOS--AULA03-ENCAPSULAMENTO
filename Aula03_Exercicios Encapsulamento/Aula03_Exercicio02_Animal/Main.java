
package Aula03_Exercicio02_Animal;

    
public class Main {
    public static void main(String[] args) {

        Cachorro ca = new Cachorro();
        Gato ga = new Gato();
        Passaro pa = new Passaro();

        System.out.println("Nomes dos Pets");
        System.out.println();

        System.out.println("Nome do Cachorro: ");
        ca.Nome();
        System.out.println("Nome do Gato: ");
        ga.Nome();
        System.out.println("Nome do Pássaro: ");
        ga.Nome();
        System.out.println();
        System.out.println("Som dos Pets");
        System.out.println();

        System.out.print("Som do Cachorro: ");
        ca.EmitirSom();

        System.out.print("Som do Gato: ");
        ga.EmitirSom();

        System.out.print("Som do Pássaro: ");
        pa.EmitirSom();
    }
}
