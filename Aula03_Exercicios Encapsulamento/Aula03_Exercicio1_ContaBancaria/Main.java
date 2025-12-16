
package Aula03_Exercicio1_ContaBancaria;

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        ContaCorrente c1 = new ContaCorrente("Douglas", 50, 100, 200);
        ////
        
        System.out.println("Nome do Titular: " + c1.getNome());
        System.out.println("Saldo da conta: " + c1.getSaldo());
        System.out.println("Você deseja depositar quanto?");
        c1.setDepositar(50);
        System.out.println(+ c1.getDepositar() + "R$ depositado");
        System.out.println("Você deseja Sacar quanto?");
        c1.setSacar(25);
        System.out.println( c1.getSacar() + "R$ Sacado");
        System.out.println("Seu Saque foi concluido!");
        System.out.println("Você está com "+ c1.getSaldo() + " na Conta");
        
        
    
        
         
         
    
    }
    
}
