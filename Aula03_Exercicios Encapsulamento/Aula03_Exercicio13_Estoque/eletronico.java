
package Aula03_Exercicio13_Estoque;


public class eletronico implements GerenEstoq {

    @Override
    public void obterNome() {
        System.out.println("Computador, Playstation 4, Celular, Impressora");
    }

    @Override
    public void obterPreco() {
        System.out.println("3,999 R%, 1,800 R$, 1,100 R$, 1,000 R$");
    }

    @Override
    public void obterQuantidadeEmEstoque() {
        System.out.println("4, 3, 16, 6");
    }
    
}
