
package Aula03_Exercicio7_ContaBancaria;


public class CartaoCredito implements FormaPagamento {

    @Override
    public void efetuarPagamento(double valor) {
     System.out.println("Pagamento de R$ " + valor + " efetuado em Cartão de Credito.");
    }
    
}
