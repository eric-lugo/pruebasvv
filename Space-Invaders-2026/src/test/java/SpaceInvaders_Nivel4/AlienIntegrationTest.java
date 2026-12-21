package SpaceInvaders_Nivel4;

import main.Commons;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import space_invaders.sprites.Alien;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas de integración de initAlien(int x, int y) -> Bomb(int x, int y).
 * Estrategia: integración ascendente (bottom-up), continuación de BombIntegrationTest.
 * Los tests actúan como driver invocando initAlien por reflexión; no se emplean stubs ni mocks.
 */

public class AlienIntegrationTest {
    private Alien ejecutarInitAlien(int x, int y) throws Exception {
        Alien alien = new Alien(0, 0);
        Method initAlien = Alien.class.getDeclaredMethod("initAlien", int.class, int.class);
        initAlien.setAccessible(true);
        initAlien.invoke(alien, x, y);
        return alien;
    }

    private void comprobarAlienYBomba(Alien alien, int xEsperada, int yEsperada) {
        Alien.Bomb bomba = alien.getBomb();

        assertAll(
                () -> assertEquals(xEsperada, alien.getX(), "x del alien"),
                () -> assertEquals(yEsperada, alien.getY(), "y del alien"),
                () -> assertNotNull(bomba, "el alien debe tener bomba"),
                () -> assertEquals(alien.getX(), bomba.getX(), "x de la bomba = x del alien"),
                () -> assertEquals(alien.getY(), bomba.getY(), "y de la bomba = y del alien"),
                () -> assertTrue(bomba.isDestroyed(), "la bomba debe empezar inactiva")
        );
    }

    @Test
    @DisplayName("CP-IN-A01 [initAlien -> Bomb]: posición válida, alien y bomba en el mismo sitio")
    void cpInA01_posicionValida() throws Exception {
        Alien alien = ejecutarInitAlien(150, 50);
        comprobarAlienYBomba(alien, 150, 50);
    }

    @Test
    @DisplayName("CP-IN-A02 [initAlien -> Bomb]: x fuera por la derecha, la bomba debe ir a la x corregida")
    void cpInA02_xFueraPorLaDerecha() throws Exception {
        Alien alien = ejecutarInitAlien(500, 100);
        comprobarAlienYBomba(alien, Commons.BOARD_WIDTH - Commons.BORDER_RIGHT, 100);
    }

    @Test
    @DisplayName("CP-IN-A03 [initAlien -> Bomb]: y bajo el suelo, la bomba debe ir a la y corregida")
    void cpInA03_yBajoElSuelo() throws Exception {
        Alien alien = ejecutarInitAlien(150, 300);
        comprobarAlienYBomba(alien, 150, Commons.GROUND);
    }
}

