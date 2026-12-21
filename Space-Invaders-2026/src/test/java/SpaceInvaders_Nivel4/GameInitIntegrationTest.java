package SpaceInvaders_Nivel4;

import main.Board;
import main.Commons;
import org.junit.jupiter.api.AfterEach;
import space_invaders.sprites.Alien;
import space_invaders.sprites.Player;
import space_invaders.sprites.Shot;
import org.junit.jupiter.api.Test;

import javax.swing.Timer;
import java.lang.reflect.Field;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class GameInitIntegrationTest {


    private Board board;

    private Object getField(Object obj, String name) throws Exception {
        Field f = obj.getClass().getDeclaredField(name);
        f.setAccessible(true);
        return f.get(obj);
    }

    @AfterEach
    void tearDown() throws Exception {
        if (board != null) {
            Timer timer = (Timer) getField(board, "timer");
            if (timer != null) timer.stop();
        }
    }

    @Test
    void PI_GI01_creacionEInicializacionDeAliens() throws Exception {
        board = new Board();

        @SuppressWarnings("unchecked")
        List<Alien> aliens = (List<Alien>) getField(board, "aliens");
        assertEquals(24, aliens.size());

        int k = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 6; j++) {
                Alien alien = aliens.get(k++);
                assertEquals(Commons.ALIEN_INIT_X + 18 * j, alien.getX());
                assertEquals(Commons.ALIEN_INIT_Y + 18 * i, alien.getY());
                assertNotNull(alien.getImage());
                assertNotNull(alien.getBomb());
            }
        }
    }

    @Test
    void PI_GI02_creacionEInicializacionDePlayer() throws Exception {
        board = new Board();

        Player player = (Player) getField(board, "player");
        assertNotNull(player);
        assertEquals(179, player.getX());
        assertEquals(280, player.getY());
        assertNotNull(player.getImage());
    }

    @Test
    void PI_GI03_creacionDeShot() throws Exception {
        board = new Board();

        Shot shot = (Shot) getField(board, "shot");
        assertNotNull(shot);
        assertEquals(0, shot.getX());
        assertEquals(0, shot.getY());
    }
}