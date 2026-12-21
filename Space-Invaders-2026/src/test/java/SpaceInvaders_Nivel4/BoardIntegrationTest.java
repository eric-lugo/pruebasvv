package SpaceInvaders_Nivel4;

import main.Board;
import main.Commons;
import space_invaders.sprites.Player;
import space_invaders.sprites.Shot;

import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import java.lang.reflect.Field;

import javax.swing.Timer;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Dimension;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockConstruction;

public class BoardIntegrationTest {

    private Object getPrivateField(Board board, String name) {
        try {
            Field field = Board.class.getDeclaredField(name);
            field.setAccessible(true);
            return field.get(board);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(
                    "Error al acceder al atributo " + name, e);
        }
    }

    @Test
    void PI_B01_inicializacionDelTablero() throws Exception {

        SwingUtilities.invokeAndWait(() -> {

            Board board = new Board();
            Timer timer = (Timer) getPrivateField(board, "timer");

            try {
                assertNotNull(timer);
                assertTrue(timer.isRunning());
                assertEquals(Commons.DELAY, timer.getDelay());

                assertTrue(board.getKeyListeners().length > 0);
                assertTrue(board.isFocusable());
                assertEquals(Color.black, board.getBackground());

                Dimension d = (Dimension) getPrivateField(board, "d");

                assertNotNull(d);
                assertEquals(Commons.BOARD_WIDTH, d.width);
                assertEquals(Commons.BOARD_HEIGHT, d.height);

            } finally {
                if (timer != null) {
                    timer.stop();
                }
            }
        });
    }

    @Test
    void PI_B02_gameInitSeEjecutaUnaVez() throws Exception {
        try (MockedConstruction<Player> p = mockConstruction(Player.class);
             MockedConstruction<Shot> s = mockConstruction(Shot.class)) {

            Board board = new Board();

            assertEquals(1, p.constructed().size());
            assertEquals(1, s.constructed().size());
            assertSame(p.constructed().get(0), getPrivateField(board, "player"));
            assertSame(s.constructed().get(0), getPrivateField(board, "shot"));
        }
    }
}
