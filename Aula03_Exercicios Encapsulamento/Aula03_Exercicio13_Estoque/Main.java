
package Aula03_Exercicio13_Estoque;

public class Main {
    
    public static void main(String[] args) {
        
        GerenEstoq Alim = new  Alimento();
        GerenEstoq Rou  = new  Roupa();
        GerenEstoq ele = new  eletronico();
 
 
        Alim.obterNome();
        Alim.obterPreco();
        Alim.obterQuantidadeEmEstoque();

       Rou.obterNome();
       Rou.obterPreco();
       Rou.obterQuantidadeEmEstoque();

        ele.obterNome();
        ele.obterPreco();
        ele.obterQuantidadeEmEstoque();

        
     
       
        
    }
        
    }
    
    

