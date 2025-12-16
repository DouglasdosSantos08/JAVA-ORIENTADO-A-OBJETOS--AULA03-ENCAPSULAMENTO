
package Aula03_Exercicio7_ContaBancaria;

public class Main {
    
     public static void main(String[] args) {
        FormaPagamento pagamento1 = new CartaoCredito();
        FormaPagamento pagamento2 = new Boleto();
        FormaPagamento pagamento3 = new Dinheiro();

        pagamento1.efetuarPagamento(150.00);
        pagamento2.efetuarPagamento(200.50);
        pagamento3.efetuarPagamento(50.00);
    }
}
    

