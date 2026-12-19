package SpaceInvaders_Nivel5;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import main.Board;
import main.Commons;
import space_invaders.sprites.Alien;
import space_invaders.sprites.Player;

import javax.swing.SwingUtilities;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SpaceInvadersSteps {

    private Board board;
    private int xInicial;

    private void ciclo() throws Exception {
        Method update = Board.class.getDeclaredMethod("update");
        update.setAccessible(true);
        try {
            update.invoke(board);
        } catch (InvocationTargetException e) {
            fail("update() lanzó una excepción: " + e.getCause());
        }
    }

    private void ciclos(int n) throws Exception {
        for (int i = 0; i < n; i++) {
            ciclo();
        }
    }

    private void tecla(int tipo, int codigo, char caracter) {
        KeyEvent e = new KeyEvent(board, tipo, System.currentTimeMillis(), 0, codigo, caracter);
        for (KeyListener kl : board.getKeyListeners()) {
            if (tipo == KeyEvent.KEY_PRESSED) {
                kl.keyPressed(e);
            } else {
                kl.keyReleased(e);
            }
        }
    }


    @Dado("que la partida ha comenzado")
    public void partidaComenzada() throws Exception {
        SwingUtilities.invokeAndWait(() -> board = new Board());
        board.getTimer().stop();
        ciclo();                                  // primer ciclo del juego
        xInicial = board.getPlayer().getX();
    }

    @Cuando("el jugador mantiene pulsada la flecha {word} durante {int} ciclos")
    public void mantienePulsada(String sentido, int n) throws Exception {
        int codigo = sentido.equals("izquierda") ? KeyEvent.VK_LEFT : KeyEvent.VK_RIGHT;
        tecla(KeyEvent.KEY_PRESSED, codigo, KeyEvent.CHAR_UNDEFINED);
        ciclos(n);
        tecla(KeyEvent.KEY_RELEASED, codigo, KeyEvent.CHAR_UNDEFINED);
    }

    @Cuando("pasan {int} ciclos")
    public void pasanCiclos(int n) throws Exception {
        ciclos(n);
    }

    @Entonces("la nave se ha desplazado {int} píxeles a la {word}")
    public void naveDesplazada(int pixeles, String sentido) {
        int esperado = sentido.equals("izquierda") ? xInicial - pixeles : xInicial + pixeles;
        assertEquals(esperado, board.getPlayer().getX(), "posición x de la nave");
    }

    @Entonces("la nave sigue dentro de la pantalla")
    public void naveDentro() {
        int x = board.getPlayer().getX();
        assertTrue(x >= 0 && x + Commons.PLAYER_WIDTH <= Commons.BOARD_WIDTH,
                "la nave se ha salido de la pantalla (x = " + x + ")");
    }

    @Dado("que hay un alienígena justo encima de la nave")
    public void alienEncimaDeLaNave() {
        Player p = board.getPlayer();
        // El disparo sale en x = nave + 6. El alien se mueve 1 px a la izquierda por ciclo,
        // así que se coloca 2 px a la derecha del disparo y 18 px por encima de la nave.
        Alien alien = new Alien(p.getX() + 8, p.getY() - 18);
        board.setAliens(new ArrayList<>(List.of(alien)));
    }

    @Dado("que no hay ningún alienígena en la trayectoria del disparo")
    public void ningunAlienEnTrayectoria() {
        Alien alien = new Alien(20, 20);          // lejos de la columna del disparo
        board.setAliens(new ArrayList<>(List.of(alien)));
    }

    @Cuando("el jugador pulsa la barra espaciadora")
    public void pulsaEspacio() {
        tecla(KeyEvent.KEY_PRESSED, KeyEvent.VK_SPACE, ' ');
        tecla(KeyEvent.KEY_RELEASED, KeyEvent.VK_SPACE, ' ');
        assertTrue(board.getShot().isVisible(), "al pulsar espacio debe aparecer un disparo");
    }

    @Entonces("el alienígena ha sido alcanzado")
    public void alienAlcanzado() {
        assertTrue(board.getAliens().get(0).isDying(), "el alienígena debe quedar destruido");
    }

    @Entonces("el número de alienígenas destruidos es {int}")
    public void numeroDestruidos(int n) {
        assertEquals(n, board.getDeaths(), "número de alienígenas destruidos");
    }

    @Entonces("el disparo ha desaparecido")
    public void disparoDesaparecido() {
        assertFalse(board.getShot().isVisible(), "el disparo no debe seguir visible");
    }

    // ---------- ser eliminado por una bomba ----------

    @Dado("que una bomba alienígena cae justo encima de la nave")
    public void bombaEncimaDeLaNave() {
        Player p = board.getPlayer();
        Alien.Bomb bomba = board.getAliens().get(0).getBomb();
        bomba.setDestroyed(false);               // bomba activa
        bomba.setX(p.getX() + 5);                // dentro del ancho de la nave
        bomba.setY(p.getY() - 20);               // 20 px por encima: llega en 20 ciclos
    }

    @Entonces("la nave ha sido destruida")
    public void naveDestruida() {
        assertTrue(board.getPlayer().isDying(), "la nave debe quedar destruida");
    }

    @Entonces("la nave no ha sido destruida")
    public void naveNoDestruida() {
        assertFalse(board.getPlayer().isDying(), "la nave no debe quedar destruida");
    }
}
