
package Aula03_Exercicio20_Notificações;

public class SMS implements Notificacao {

    @Override
    public void enviar(String mensagem) {
        System.out.println("Você recebeu um SMS");
    }
    
}
