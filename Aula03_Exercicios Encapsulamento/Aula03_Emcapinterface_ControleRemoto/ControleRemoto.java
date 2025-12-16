package Aula03_Emcapinterface_ControleRemoto;

public class ControleRemoto implements Controlador {

// Atributos
    private int volume;
    private boolean ligado;
    private boolean passandoPrograma;

// Métodos especiais
    // constructor
    public ControleRemoto() {
        this.volume = 50;
        this.ligado = true;
        this.passandoPrograma = true;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    public boolean getLigado() {
        return ligado;
    }

    public void setLigado(boolean ligado) {
        this.ligado = ligado;
    }

    public boolean getPassandoPrograma() {
        return passandoPrograma;
    }

    public void setPassandoPrograma(boolean passandoPrograma) {
        this.passandoPrograma = passandoPrograma;
    }

    // Métodos Abstratos
    @Override // substituir
    public void ligar() {
     if (!this.getLigado()) {
        this.setPassandoPrograma(false);
         System.out.println("Tv Ligada");
    }
    }

    @Override
    public void desligar() {
   if (this.getLigado()) {
       this.setPassandoPrograma(false);
       this.setLigado(false);
       this.setVolume(0);
       System.out.println("Tv desligada");
   }
   
    }

    @Override
    public void abrirMenu() { // status

        System.out.println("A Tv Está ligada? " + (this.getLigado() ? "Sim" : "Não"));
        System.out.println("Está passando algum programa? " + (this.getPassandoPrograma() ? "Sim" : "Não"));
        System.out.print("Volume: "+this.getVolume());
        for (int i = 0; i <= this.getVolume(); i+=10) {
            System.out.print(" |");

        }

    }

    @Override
    public void fecharMenu() {
        System.out.println("Fechando Menu . . . ");
    }

    @Override
    public void maisVolume() {
        if (this.getLigado()) {
            this.setVolume(this.getVolume() + 10);
        }

    }

    @Override
    public void menosVolume() {
        if (this.getLigado()) {
            this.setVolume(this.getVolume() - 10);
        }

    }

    @Override
    public void ligarMudo() {
        
        // se a tv estiver ligada e o volume for maior que zero
        //o volume será definido em 0 (zero)
        
        if(this.getLigado() && this.getVolume() > 0) {
            this.setVolume(0);
            
        }

    }

    @Override
    public void desligarMudo() {
 if(this.getLigado() && this.getVolume() == 0) {
            this.setVolume(50); // referente ao ultimo volume colocado
 }
        
    }

    @Override
    public void play() {
if (this.getLigado() && !(this.getPassandoPrograma())) {
        this.setPassandoPrograma(true);
        
    }else{
            System.out.println("nao consegui reproduzir");
            } 
        
        
    }

    @Override
    public void pause() {
if (this.getLigado() && this.getPassandoPrograma()) {
    this.setPassandoPrograma(false);
    
}else{
    System.out.println("Não consegui pausar");
}
        
        
    }

}
