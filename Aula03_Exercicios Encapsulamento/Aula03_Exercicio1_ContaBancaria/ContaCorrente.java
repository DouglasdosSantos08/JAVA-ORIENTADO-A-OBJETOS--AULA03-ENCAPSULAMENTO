
package Aula03_Exercicio1_ContaBancaria;

public class ContaCorrente implements Conta {

    private String nome;
    private double sacar, depositar, saldo;

    public ContaCorrente(String nome, double sacar, double depositar, double saldo) {
        this.nome = nome;
        this.sacar = sacar;
        this.depositar = depositar;
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    

    

    public String getNome() {
        return nome;
    }

    public void setNome(String Nome) {
        this.nome = Nome;
    }

    public double getSacar() {
        return sacar;
    }

    public void setSacar(double sacar) {
        this.sacar = sacar;
    }

    public double getDepositar() {
        return depositar;
    }

    public void setDepositar(double depositar) {
        this.depositar = depositar;
    }

    @Override
    public void depositar(double valor) {
        System.out.println("Seu valor depositado é de: "+ (valor += saldo));   
    }

    @Override
    public void sacar(double valor) {
        System.out.println("seu valor sacado é de " + (valor -= saldo));
    }
    
    
    
}
