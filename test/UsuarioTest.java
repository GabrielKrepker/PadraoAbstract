import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UsuarioTest {
    @Test
    void criarPlaystation() {
        IFabricaAbstrata fabrica = new FabricaPlaystation();
        Usuario usuario = new Usuario(fabrica);

        assertEquals("Controle Playstation", usuario.usarControle());
        assertEquals("Jogo de Playstation", usuario.jogar());
    }

    @Test
    void criarXbox() {
        IFabricaAbstrata fabrica = new FabricaXbox();
        Usuario usuario = new Usuario(fabrica);

        assertEquals("Controle Xbox", usuario.usarControle());
        assertEquals("Jogo de Xbox", usuario.jogar());
    }

    @Test
    void criarXboxPlay() {
        IControle controle = new ControleXbox();
        IJogo jogo = new JogoPlaystation();

        assertEquals("Controle Xbox", controle.usar());
        assertEquals("Jogo de Playstation", jogo.jogar());
    }
}