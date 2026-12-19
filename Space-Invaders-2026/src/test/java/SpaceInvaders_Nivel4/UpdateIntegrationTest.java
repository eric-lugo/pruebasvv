package SpaceInvaders_Nivel4;

import main.Board;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;
import space_invaders.sprites.Alien;
import space_invaders.sprites.Player;
import space_invaders.sprites.Shot;

import javax.swing.*;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

public class UpdateIntegrationTest {

    private Board board;
    private Player player;
    private Shot shot;

    @Test
    void cpIn01_updateLlamaActJugador() throws Exception {

        SwingUtilities.invokeAndWait(() -> board = new Board());
        board.getTimer().stop();
        Player player = spy(new Player());
        board.setPlayer(player);
        Method update = Board.class.getDeclaredMethod("update");
        update.setAccessible(true);
        update.invoke(board);
        verify(player).act();
    }

    @Test
    void cpIn02_updateLlamaUpdateShots() throws Exception {
        SwingUtilities.invokeAndWait(() -> board = new Board());
        board.getTimer().stop();
        Shot shot = mock(Shot.class);
        when(shot.isVisible()).thenReturn(true);
        when(shot.getX()).thenReturn(100);
        when(shot.getY()).thenReturn(100);
        board.setShot(shot);
        Method update = Board.class.getDeclaredMethod("update");
        update.setAccessible(true);
        update.invoke(board);
        verify(shot).setY(96);
    }

    @Test
    void cpIn03_updateLlamaUpdateAliens() throws Exception {

        SwingUtilities.invokeAndWait(() -> board = new Board());
        board.getTimer().stop();
        Alien.Bomb bomba = mock(Alien.Bomb.class);
        when(bomba.isDestroyed()).thenReturn(true);

        Alien alien = mock(Alien.class);
        when(alien.isVisible()).thenReturn(true);
        when(alien.getX()).thenReturn(150);
        when(alien.getY()).thenReturn(50);
        when(alien.getBomb()).thenReturn(bomba);

        board.setAliens(new ArrayList<>(List.of(alien)));
        board.setDirection(-1);


        Method update = Board.class.getDeclaredMethod("update");
        update.setAccessible(true);
        update.invoke(board);
        verify(alien).act(-1);
    }

    @Test
    void cpIn04_updateLlamaUpdateBomb() throws Exception {

        SwingUtilities.invokeAndWait(() -> board = new Board());
        board.getTimer().stop();
        Alien.Bomb bomba = mock(Alien.Bomb.class);
        when(bomba.isDestroyed()).thenReturn(false);
        when(bomba.getX()).thenReturn(50);
        when(bomba.getY()).thenReturn(100);

        Alien alien = mock(Alien.class);
        when(alien.isVisible()).thenReturn(false);
        when(alien.getX()).thenReturn(150);
        when(alien.getBomb()).thenReturn(bomba);

        board.setAliens(new ArrayList<>(List.of(alien)));
        Method update = Board.class.getDeclaredMethod("update");
        update.setAccessible(true);
        update.invoke(board);

        verify(bomba).setY(101);
    }

    @Test
    void cpIn05_ordenDeLlamadas() throws Exception {

        SwingUtilities.invokeAndWait(() -> board = new Board());
        board.getTimer().stop();

        Player player = spy(new Player());
        board.setPlayer(player);

        Shot shot = mock(Shot.class);
        when(shot.isVisible()).thenReturn(false);
        board.setShot(shot);

        Alien.Bomb bomba = mock(Alien.Bomb.class);
        when(bomba.isDestroyed()).thenReturn(true);

        Alien alien = mock(Alien.class);
        when(alien.isVisible()).thenReturn(true);
        when(alien.getX()).thenReturn(150);
        when(alien.getY()).thenReturn(50);
        when(alien.getBomb()).thenReturn(bomba);

        board.setAliens(new ArrayList<>(List.of(alien)));
        board.setDirection(-1);

        Method update = Board.class.getDeclaredMethod("update");
        update.setAccessible(true);
        update.invoke(board);

        InOrder orden = inOrder(player, shot, alien);
        orden.verify(player).act();       // 1º jugador
        orden.verify(shot).isVisible();   // 2º update_shots
        orden.verify(alien).act(-1);      // 3º update_aliens
        orden.verify(alien).getBomb();    // 4º update_bomb
    }
}
