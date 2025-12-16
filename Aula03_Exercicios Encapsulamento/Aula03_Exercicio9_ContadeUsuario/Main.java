
package Aula03_Exercicio9_ContadeUsuario;


public class Main {
    
    public static void main(String[] args) {
        
        ContaUsuario admin = new Administrador();
        ContaUsuario usuario = new UsuarioComum();

        admin.acessarSistema();
        admin.realizarOperacao();

        System.out.println();

        usuario.acessarSistema();
        usuario.realizarOperacao(); 
        
    }
    
}
