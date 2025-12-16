
package Aula03_Exercicio14_Biblioteca;


public class Revista implements Midia {

    @Override
    public void obterTitulo() {
        System.out.println("Vingadores");
    }

    @Override
    public void obterAutor() {
        System.out.println("Stan Lee e Jack Kirby");
    }

    @Override
    public void emprestar() {
        System.out.println("Você emprestou");
    }
    
}
