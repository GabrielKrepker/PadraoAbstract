import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UsuarioTest {
    @Test
    public void criarPlaystation() {
        IFabricaAbstrata fabrica = new FabricaPlaystation();
        Usuario usuario = new Usuario(fabrica);

        assertEquals("Controle Playstation", usuario.usarControle());
        assertEquals("Jogo de Playstation", usuario.jogar());
    }

    @Test
    public void criarXbox() {
        IFabricaAbstrata fabrica = new FabricaXbox();
        Usuario usuario = new Usuario(fabrica);

        assertEquals("Controle Xbox", usuario.usarControle());
        assertEquals("Jogo de Xbox", usuario.jogar());
    }
}