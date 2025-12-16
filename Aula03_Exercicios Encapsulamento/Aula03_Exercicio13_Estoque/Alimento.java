
package Aula03_Exercicio13_Estoque;


public class Alimento implements GerenEstoq {

    @Override
    public void obterNome() {
        System.out.println("Maçã, Abacate, Banana, Laranja, bergamota ");   
    }

    @Override
    public void obterPreco() {
        System.out.println("2,99 R$, 3,00 R$, 2,99 R$, 2,50 R$, 2,60 R$");  
    }

    @Override
    public void obterQuantidadeEmEstoque() {
        System.out.println("100, 80, 40, 60, 80");   
    }
   
}
