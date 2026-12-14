package IntegrationTests;



import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Constructor;
import java.net.URL;
import static org.junit.jupiter.api.Assertions.*;
import space_invaders.sprites.Player;
import java.net.URLClassLoader;

public class PlayerIntegrationTest {

    @Test
    @DisplayName("MM-Path 1: Integración Player() -> initPlayer() con recurso nulo")
    void testMMPath1_RecursoNulo_LanzaExcepcion() {

        URL location = Player.class.getProtectionDomain()
                .getCodeSource().getLocation();

        URLClassLoader customClassLoader = new URLClassLoader(
                new URL[]{location},
                ClassLoader.getPlatformClassLoader()) {
            @Override
            public URL getResource(String name) {
                if (name.contains("player.png")) {
                    return null;
                }
                return super.getResource(name);
            }
        };

        Throwable exception = assertThrows(IllegalStateException.class, () -> {
            try {
                Class playerClass = customClassLoader.loadClass("space_invaders.sprites.Player");
                Constructor constructor = playerClass.getDeclaredConstructor();
                constructor.newInstance();
            } catch (ReflectiveOperationException e) {
                if (e.getCause() instanceof RuntimeException) {
                    throw (RuntimeException) e.getCause();
                }
                throw new RuntimeException(e.getCause());
            }
        });

        assertEquals(
                "No se encuentra el recurso /images/player.png",
                exception.getMessage(),
                "El mensaje de excepción debe coincidir con la especificación de initPlayer()."
        );
    }

    @Test
    @DisplayName("MM-Path 2: Integración Player() -> initPlayer() nominal exitosa")
    void testMMPath2_InicializacionExitosa() {

        Player player = new Player();

        assertNotNull(player.getImage(), "La imagen del jugador debe estar cargada y asignada.");
        assertEquals(179, player.getX(), "La coordenada inicial X establecida por initPlayer() debe ser 179.");
        assertEquals(280, player.getY(), "La coordenada inicial Y establecida por initPlayer() debe ser 280.");
    }
}