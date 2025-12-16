
package Aula03_Exercicio14_Biblioteca;


public class Livro implements Midia{

    @Override
    public void obterTitulo() {
        System.out.println("Percy Jackson");
    }

    @Override
    public void obterAutor() {
        System.out.println("Rick Riordan");
    }

    @Override
    public void emprestar() {
        System.out.println("O Livro não foi emprestado");
    }
    
}
