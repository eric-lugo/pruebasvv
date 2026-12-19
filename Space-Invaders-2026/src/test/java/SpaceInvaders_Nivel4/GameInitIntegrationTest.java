package SpaceInvaders_Nivel4;

import main.Board;
import main.Commons;
import space_invaders.sprites.Alien;
import space_invaders.sprites.Player;
import space_invaders.sprites.Shot;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import javax.swing.Timer;
import java.lang.reflect.Field;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class GameInitIntegrationTest {

    private void stopTimer(Board board) {
        try {
            Field timerField = Board.class.getDeclaredField("timer");
            timerField.setAccessible(true);
            Timer timer = (Timer) timerField.get(board);

            if (timer != null && timer.isRunning()) {
                timer.stop();
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al acceder o detener el atributo privado 'timer'", e);
        }
    }

    @SuppressWarnings("unchecked")
    private List<Alien> getAliensPrivate(Board board) {
        try {
            Field aliensField = Board.class.getDeclaredField("aliens");
            aliensField.setAccessible(true);
            return (List<Alien>) aliensField.get(board);
        } catch (Exception e) {
            throw new RuntimeException("Error al acceder al atributo privado 'aliens'", e);
        }
    }

    private Player getPlayerPrivate(Board board) {
        try {
            Field playerField = Board.class.getDeclaredField("player");
            playerField.setAccessible(true);
            return (Player) playerField.get(board);
        } catch (Exception e) {
            throw new RuntimeException("Error al acceder al atributo privado 'player'", e);
        }
    }

    private Shot getShotPrivate(Board board) {
        try {
            Field shotField = Board.class.getDeclaredField("shot");
            shotField.setAccessible(true);
            return (Shot) shotField.get(board);
        } catch (Exception e) {
            throw new RuntimeException("Error al acceder al atributo privado 'shot'", e);
        }
    }

    @Test
    @DisplayName("Integraci�n gameInit() -> Alien() -> initAlien()")
    void testMMPath1_IntegracionAliens() {

        Board board = new Board();
        stopTimer(board);

        List<Alien> aliens = getAliensPrivate(board);

        assertNotNull(aliens, "La lista 'aliens' no debe ser nula tras la ejecuci�n de gameInit().");

        assertEquals(Commons.ALIEN_ROWS * Commons.ALIEN_COLUMNS, aliens.size(),
                "La integraci�n debe crear exactamente 24 aliens (4 filas x 6 columnas).");

        int index = 0;

        for (int row = 0; row < Commons.ALIEN_ROWS; row++) {
            for (int col = 0; col < Commons.ALIEN_COLUMNS; col++) {

                Alien alien = aliens.get(index);

                int expectedX = Commons.ALIEN_INIT_X + Commons.ALIEN_SEPARATOR * col;
                int expectedY = Commons.ALIEN_INIT_Y + Commons.ALIEN_SEPARATOR * row;

                assertEquals(expectedX, alien.getX(),
                        "La coordenada X del alien [" + row + "][" + col + "] es incorrecta.");

                assertEquals(expectedY, alien.getY(),
                        "La coordenada Y del alien [" + row + "][" + col + "] es incorrecta.");

                index++;
            }
        }
    }

    @Test
    @DisplayName("Integraci�n gameInit() -> Player() -> initPlayer()")
    void testMMPath2_IntegracionPlayer() {

        Board board = new Board();
        stopTimer(board);

        Player player = getPlayerPrivate(board);

        assertNotNull(player, "El objeto Player debe estar instanciado tras la ejecuci�n de gameInit().");
        assertEquals(179, player.getX(), "La coordenada X inicial debe ser 179.");
        assertEquals(280, player.getY(), "La coordenada Y inicial debe ser 280.");
    }

    @Test
    @DisplayName("Integraci�n gameInit() -> Shot()")
    void testMMPath3_IntegracionShot() {

        Board board = new Board();
        stopTimer(board);

        Shot shot = getShotPrivate(board);

        assertNotNull(shot, "El objeto Shot debe estar instanciado tras la ejecuci�n de gameInit().");
    }
}