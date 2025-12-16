
package Aula03_Exercicio7_ContaBancaria;


public class Dinheiro implements FormaPagamento{

    @Override
    public void efetuarPagamento(double valor) {
      System.out.println("Pagamento de R$ " + valor + " efetuado em Dinheiro.");
    }
    
}
