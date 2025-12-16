
package Aula03_LivrosInterfaces;

public class Livro implements LivroFisico {
    
    private String titulo, autor;
    private int totalPaginas, paginaAtual;
    private boolean aberto;
    private Pessoa leitor;
    
    // detalhes

    public String detalhes() {
        return "Livro: " + titulo +
                "\nAutor: " + autor +
                "\nTotal de páginas: " + totalPaginas +
                "\nPágina Atual: " + paginaAtual +
                "\nO livro está aberto? " + paginaAtual +
                "\nLeitor: " + leitor.getNome() +
                "\nIdade " +leitor.getIdade() +
                "\nSexo: " +leitor.getSexo();
    }

    
    
    
    //constructor
    public Livro(String titulo, String autor, int totalPaginas, Pessoa leitor) {
        this.titulo = titulo;
        this.autor = autor;
        this.totalPaginas = totalPaginas;
       // this.paginaAtual = paginaAtual;
      //  this.aberto = aberto;
        this.leitor = leitor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getTotalPaginas() {
        return totalPaginas;
    }

    public void setTotalPaginas(int totalPaginas) {
        this.totalPaginas = totalPaginas;
    }

    public int getPaginaAtual() {
        return paginaAtual;
    }

    public void setPaginaAtual(int paginaAtual) {
        this.paginaAtual = paginaAtual;
    }

    public boolean isAberto() {
        return aberto;
    }

    public void setAberto(boolean aberto) {
        this.aberto = aberto;
    }

    public Pessoa getLeitor() {
        return leitor;
    }

    public void setLeitor(Pessoa leitor) {
        this.leitor = leitor;
    }
    
    

    @Override
    public void abrir() {
        this.aberto = true;
        System.out.println("O Livro foi Aberto");
       
    }

    @Override
    public void fechar() {
        this.aberto = false;
        System.out.println("O Livro foi fechado");
    }

    @Override
    public void folhear(int p) {
       if(p > this.totalPaginas) {
           this.paginaAtual = 0;
       }else{
           this.paginaAtual = p;
       }
    }

    @Override
    public void avancarPagina() {
        this.paginaAtual ++;
        System.out.println("Avançado para próxima página");
   
    }

    @Override
    public void voltarPagina() {
        this.paginaAtual --;
        System.out.println("Voltando para a página anterior");
    }
    
    
}
