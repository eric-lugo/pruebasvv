package SpaceInvaders_Nivel4;

import main.Board;
import main.Commons;
import space_invaders.sprites.Player;
import space_invaders.sprites.Shot;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import org.mockito.Mockito;

import javax.swing.Timer;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Dimension;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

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
    @DisplayName("Integraci�n Board() -> initBoard()")
    void testMMPath1_IntegracionInitBoard() throws Exception {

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
    @DisplayName("Integraci�n Board() -> initBoard() -> gameInit() -> gameInit()")
    void testMMPath2_OrdenLlamadasYDobleEjecucionGameInit() throws Exception {

        SwingUtilities.invokeAndWait(() -> {

            List<String> orden = new ArrayList<>();

            try (MockedConstruction<Player> mockedPlayer =
                         Mockito.mockConstruction(Player.class,
                                 (mock, context) -> orden.add("Player"));

                 MockedConstruction<Shot> mockedShot =
                         Mockito.mockConstruction(Shot.class,
                                 (mock, context) -> orden.add("Shot"))) {

                Board board = new Board();
                Timer timer = (Timer) getPrivateField(board, "timer");

                try {
                    assertNotNull(timer);
                    assertTrue(timer.isRunning());

                    assertEquals(2, mockedPlayer.constructed().size());
                    assertEquals(2, mockedShot.constructed().size());

                    assertEquals(
                            List.of("Player", "Shot", "Player", "Shot"),
                            orden
                    );

                    Player player = (Player) getPrivateField(board, "player");
                    Shot shot = (Shot) getPrivateField(board, "shot");
                    List<?> aliens = (List<?>) getPrivateField(board, "aliens");

                    assertNotNull(player);
                    assertNotNull(shot);
                    assertNotNull(aliens);

                    assertSame(mockedPlayer.constructed().get(1), player);
                    assertSame(mockedShot.constructed().get(1), shot);

                    assertEquals(
                            Commons.ALIEN_ROWS * Commons.ALIEN_COLUMNS,
                            aliens.size()
                    );

                } finally {
                    if (timer != null) {
                        timer.stop();
                    }
                }
            }
        });
    }
}