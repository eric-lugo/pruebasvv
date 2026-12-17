# language: es
Característica: Ser eliminado por una bomba alienígena
  Como jugador quiero que las bombas de los alienígenas destruyan mi nave
  si me alcanzan, para que el juego suponga un reto

  Antecedentes:
    Dado que la partida ha comenzado

  Escenario: Una bomba alcanza la nave
    Dado que una bomba alienígena cae justo encima de la nave
    Cuando pasan 25 ciclos
    Entonces la nave ha sido destruida

  Escenario: La nave esquiva la bomba
    Dado que una bomba alienígena cae justo encima de la nave
    Cuando el jugador mantiene pulsada la flecha derecha durante 30 ciclos
    Entonces la nave no ha sido destruida
