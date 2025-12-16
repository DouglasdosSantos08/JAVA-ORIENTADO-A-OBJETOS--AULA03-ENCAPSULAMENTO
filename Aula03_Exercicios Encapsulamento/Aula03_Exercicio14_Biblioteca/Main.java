
package Aula03_Exercicio14_Biblioteca;


public class Main {
    
    public static void main(String[] args) {
        
        Midia DVD = new DVD();
        Midia liv = new Livro();
        Midia  rev = new Revista();

     DVD.obterTitulo();
     DVD.obterAutor();
     DVD.emprestar();
     
        System.out.println();
        
        liv.obterTitulo();
     liv.obterAutor();
     liv.emprestar();

        
        System.out.println();

        rev.obterTitulo();
     rev.obterAutor();
     rev.emprestar();
        
        
    }
    
}
