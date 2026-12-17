# language: es
Característica: Disparar a los alienígenas
  Como jugador quiero disparar a los alienígenas
  para destruirlos y ganar la partida

  Antecedentes:
    Dado que la partida ha comenzado

  Escenario: El disparo alcanza a un alienígena
    Dado que hay un alienígena justo encima de la nave
    Cuando el jugador pulsa la barra espaciadora
    Y pasan 5 ciclos
    Entonces el alienígena ha sido alcanzado
    Y el número de alienígenas destruidos es 1
    Y el disparo ha desaparecido

  Escenario: El disparo no alcanza a ningún alienígena y sale de la pantalla
    Dado que no hay ningún alienígena en la trayectoria del disparo
    Cuando el jugador pulsa la barra espaciadora
    Y pasan 80 ciclos
    Entonces el disparo ha desaparecido
    Y el número de alienígenas destruidos es 0
