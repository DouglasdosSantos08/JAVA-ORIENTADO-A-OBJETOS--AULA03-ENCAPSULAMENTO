/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aula03_Exercicio9_ContadeUsuario;

/**
 *
 * @author black
 */
public class UsuarioComum implements ContaUsuario {

    @Override
    public void acessarSistema() {
        System.out.println("O Usuário comum acessou o sistema");
    }

    @Override
    public void realizarOperacao() {
        System.out.println("Acesso  negado! apenas administradores podem realizar operações");
    }
    
}
