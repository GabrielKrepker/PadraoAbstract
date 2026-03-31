public class FabricaXbox implements IFabricaAbstrata {
    public IControle criarControle(){
        return new ControleXbox();
    }

    public IJogo criarJogo() {
        return new JogoXbox();
    }
}