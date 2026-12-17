package IntegrationTests;


import main.Board;
import main.Commons;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import space_invaders.sprites.Alien;

import javax.swing.*;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


public class UpdateAliensIntegrationTest {

        private Board board;

        @Test
        void cpIn01_updateAliensLlamaActIzquierda() throws Exception {

            SwingUtilities.invokeAndWait(() -> board = new Board());
            board.getTimer().stop();

            Alien alien = mock(Alien.class);

            when(alien.isVisible()).thenReturn(true);
            when(alien.getX()).thenReturn(Commons.BORDER_LEFT + 3);
            when(alien.getY()).thenReturn(50);

            board.setAliens(new ArrayList<>(List.of(alien)));
            board.setDirection(-1);

            Method updateAliens = Board.class.getDeclaredMethod("update_aliens");
            updateAliens.setAccessible(true);
            updateAliens.invoke(board);

            verify(alien).act(-1);
        }

        @Test
        void cpIn02_updateAliensLlamaActDerecha() throws Exception {

            SwingUtilities.invokeAndWait(() -> board = new Board());
            board.getTimer().stop();

            Alien alien = mock(Alien.class);

            when(alien.isVisible()).thenReturn(true);
            when(alien.getX()).thenReturn(Commons.BORDER_LEFT + 3);
            when(alien.getY()).thenReturn(50);

            board.setAliens(new ArrayList<>(List.of(alien)));
            board.setDirection(1);

            Method updateAliens = Board.class.getDeclaredMethod("update_aliens");
            updateAliens.setAccessible(true);
            updateAliens.invoke(board);

            verify(alien).act(1);
        }
    }

