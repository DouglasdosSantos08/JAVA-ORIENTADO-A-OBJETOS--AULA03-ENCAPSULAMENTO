
package Aula03_Exercicio13_Estoque;


public class Roupa implements GerenEstoq{

    @Override
    public void obterNome() {
        System.out.println("Camisa, Calça, Meia, cueca");
    }

    @Override
    public void obterPreco() {
        System.out.println("45,99 R$, 30,00 R$, 12,99 R$, 13,99 R$");
    }

    @Override
    public void obterQuantidadeEmEstoque() {
        System.out.println("14, 18, 30, 26");
    }
    
    
    
}
