package Aula03_Emcapinterface_ControleRemoto;

// ligar()
// abrirMenu()
// maisVolume()
public interface Controlador {

    // aqui são como se fossem os "botôes" do controle
    public abstract void ligar();
    public abstract void desligar();
    public abstract void abrirMenu();
    public abstract void fecharMenu();
    public abstract void maisVolume();
    public abstract void menosVolume();
    public abstract void ligarMudo();
    public abstract void desligarMudo();
    public abstract void play();
    public abstract void pause();
}
