public class Usuario {
    private IControle controle;
    private IJogo jogo;

    public Usuario(IFabricaAbstrata fabrica) {
        this.controle = fabrica.criarControle();
        this.jogo = fabrica.criarJogo();
    }

    public String usarControle() {
        return controle.usar();
    }

    public String jogar() {
        return jogo.jogar();
    }
}