
package Aula03_Exercicio20_Notificações;

public class Main {public static void main(String[] args) {
        
    Notificacao Email = new Email();
    Notificacao Push = new PushNotification();
    Notificacao sms = new SMS();
    
    Email.enviar("Chame o Número 51986674321, Você recebeu uma oferta de emprego na vaga de Programação na empresa Dell");
    Push.enviar("Clique e Venha ver nossas ofertas");
    sms.enviar("Sua recarga de celular é de 20 R$");
    
    
    
        }
    
}
