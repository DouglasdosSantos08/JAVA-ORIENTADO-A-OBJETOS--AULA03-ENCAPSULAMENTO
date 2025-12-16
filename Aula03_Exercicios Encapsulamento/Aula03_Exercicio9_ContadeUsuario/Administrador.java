
package Aula03_Exercicio9_ContadeUsuario;


public class Administrador implements ContaUsuario {

    @Override
    public void acessarSistema() {
        System.out.println("Administrador acessou o sistema.");
    }

    @Override
    public void realizarOperacao() {
        System.out.println("Operação realizada com sucesso pelo Administrador.");
    }
    
    
    
}
