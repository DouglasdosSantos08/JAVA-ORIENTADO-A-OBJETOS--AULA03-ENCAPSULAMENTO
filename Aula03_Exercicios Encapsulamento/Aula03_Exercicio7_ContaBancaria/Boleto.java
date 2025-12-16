/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aula03_Exercicio7_ContaBancaria;

/**
 *
 * @author black
 */
public class Boleto implements FormaPagamento {

    @Override
    public void efetuarPagamento(double valor) {
       System.out.println("Pagamento de R$ " + valor + " efetuado em Boleto.");
    }
    
}
