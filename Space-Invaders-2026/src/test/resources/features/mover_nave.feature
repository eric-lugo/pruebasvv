# language: es
Característica: Mover la nave
  Como jugador quiero mover la nave de izquierda a derecha
  para apuntar a los aliens y esquivar sus bombas

  Antecedentes:
    Dado que la partida ha comenzado

  Escenario: Mover la nave a la izquierda
    Cuando el jugador mantiene pulsada la flecha izquierda durante 10 ciclos
    Entonces la nave se ha desplazado 20 píxeles a la izquierda

  Escenario: Mover la nave a la derecha
    Cuando el jugador mantiene pulsada la flecha derecha durante 10 ciclos
    Entonces la nave se ha desplazado 20 píxeles a la derecha

  Escenario: Al soltar la tecla la nave se detiene
    Cuando el jugador mantiene pulsada la flecha derecha durante 10 ciclos
    Y pasan 10 ciclos
    Entonces la nave se ha desplazado 20 píxeles a la derecha

  Escenario: La nave no sale de la pantalla por la izquierda
    Cuando el jugador mantiene pulsada la flecha izquierda durante 200 ciclos
    Entonces la nave sigue dentro de la pantalla

  Escenario: La nave no sale de la pantalla por la derecha
    Cuando el jugador mantiene pulsada la flecha derecha durante 200 ciclos
    Entonces la nave sigue dentro de la pantalla
