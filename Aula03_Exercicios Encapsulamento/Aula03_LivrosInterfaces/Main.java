package Aula03_LivrosInterfaces;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);
         
         System.out.println("---- CRIANDO O LEITOR ----");
        System.out.println("Digite o nome da pessoa: ");
        String nomePessoa = sc.nextLine();
        
        System.out.println("Digite a Idade: ");
        int IdadePessoa = sc.nextInt();
        
        System.out.println("Digite o Sexo (M/F) ");
        String sexoPessoa = sc.nextLine();
        
        // Criação do objeto pessoa com dados digitados
        Pessoa p1 = new Pessoa(nomePessoa, sexoPessoa, IdadePessoa);
        
        System.out.println("\n --- CRIANDO O LIVRO ---");
        System.out.println("Digite o Titulo do livro: ");
        String tituloLivro = sc.nextLine();
        
        System.out.println("DIgite o autor do livro: ");
        String autorLivro = sc.nextLine();
        
        System.out.println("Digite o total de Página: ");
        int totalPaginas = sc.nextInt();
        sc.nextLine();
        
        // criar o objeto livro, passando a pessoa(p1) criada acima como leitora 
        Livro L1 = new Livro(tituloLivro, autorLivro, totalPaginas, p1);
        
        boolean executando = true;
        
        while(executando) {
            System.out.println("  MENU DO LIVRO: "+L1.getTitulo());
            System.out.println("1. Abrir Livro");
            System.out.println("2. Fechar livro");
            System.out.println("3. Folhear (ir para a pagina x)");
            System.out.println("4. Avançar página");
            System.out.println("5. Voltar página");
            System.out.println("6. ver detalhes");
            System.out.println("0. Sair");
            System.out.println("\nEscolha uma opção: ");
            
            int opcao = sc.nextInt();
            
            switch(opcao) {
                case 1:
                    L1.abrir();
                    System.out.println("Você abriu o livro");
                    break;
                    
                     case 2:
                    L1.fechar();
                    System.out.println("Você fechou o livro");
                    break;
                    
                      case 3:
                    System.out.println("Para qual página você quer ir? ");
                    int pag = sc.nextInt();
                    L1.folhear(pag);
                          System.out.println("VOcê folheou até a página "+L1.getPaginaAtual());
                    break;
                    
                      case 4:
                          L1.avancarPagina();
                          System.out.println("Página avançada. atual: "+L1.getPaginaAtual());
                          break;
                          
                            case 5:
                    L1.voltarPagina();
                    System.out.println("Página VOltafa: atual: "+L1.getPaginaAtual());
                    break;
                    
                      case 6:
                    System.out.println(L1.detalhes());
                    break;
                      case 0:
                          executando = false;
                          System.out.println("Saindo do sistema . . . ");
                          break;
                      default:
                          System.out.println("Opção inválida! tentee novamente.");
                    
                    
                    
            }
            
        }
        
        
        
        
        
        
        
        
        
        
        
     //   Pessoa[] p = new Pessoa[2]; // 0 1
      //  Livro[] l = new Livro[3]; // 0 1 2

       
        
        
  //      p[0] = new Pessoa("Luis", "M", 22);
   //     p[1] = new Pessoa("Perigo", "M", 18);

      //  l[0] = new Livro("Java para Inciantes", "roberto heus", 150, p[0]);
      //  l[1] = new Livro("HArry Potter", "JK Rooling", 800, p[1]);
      //  l[2] = new Livro("O iluminado", "Stephen king", 659, p[1]);

      //  l[0].abrir();
      //  l[0].folhear(50);
       // l[0].avancarPagina();
       // System.out.println("\n"+l[0].detalhes());

    }

}
