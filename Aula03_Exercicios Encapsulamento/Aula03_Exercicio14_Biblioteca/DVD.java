
package Aula03_Exercicio14_Biblioteca;


public class DVD implements Midia {

    @Override
    public void obterTitulo() {
        System.out.println("Harry Potter");  
    }

    @Override
    public void obterAutor() {
        System.out.println("J.K. Rowling");
    }

    @Override
    public void emprestar() {
        System.out.println("Seu DVD foi emprestado");
    }
    
}
