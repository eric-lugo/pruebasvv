package SpaceInvaders_Nivel4;

import main.Commons;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import space_invaders.sprites.Alien;

import static org.junit.jupiter.api.Assertions.*;

public class BombIntegrationTest {
    private Alien alien;

    @BeforeEach
    void setUp() {
        // Bomb es una clase interna de Alien: hace falta un alien para crear la bomba.
        alien = new Alien(150, 50);
    }

    @Test
    void cpInB01_coordenadasDentroDelTablero() {
        Alien.Bomb bomba = alien.new Bomb(100, 200);

        assertAll(
                () -> assertEquals(100, bomba.getX(), "x de la bomba"),
                () -> assertEquals(200, bomba.getY(), "y de la bomba"),
                () -> assertTrue(bomba.isDestroyed(), "la bomba debe empezar inactiva")
        );
    }

    @Test
    void cpInB02_coordenadasFueraDelTablero() {
        Alien.Bomb bomba = alien.new Bomb(400, 400);

        assertAll(
                () -> assertEquals(Commons.BOARD_WIDTH, bomba.getX(), "x ajustada a BOARD_WIDTH (358)"),
                () -> assertEquals(Commons.BOARD_HEIGHT, bomba.getY(), "y ajustada a BOARD_HEIGHT (350)"),
                () -> assertTrue(bomba.isDestroyed(), "la bomba debe empezar inactiva")
        );
    }
}
