public class FabricaPlaystation implements IFabricaAbstrata {
    public IControle criarControle() {
        return new ControlePlaystation();
    }
    public IJogo criarJogo(){
        return new JogoPlaystation();
    }
}