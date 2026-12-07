# Crónicas de Ébano

Resolución al examen ordinario de Diseño Y POO.
Descripción propia resumida del programa.
Simulación de consola del videojuego de rol "Crónicas de Ébano".

## Diseño UML del sistema 
![Diagrama UML](evidencias_ejecucion/UML_CDE.png)


## Paquetes

| Paquete | Clases |
|---|---|
| `cronicasebano.personajes` | `Combatiente` (abstracta), `Personaje` (abstracta), `Guerrero`, `Mago`, `Arquero`, `Enemigo` (abstracta), `Orco`, `Dragon` |
| `cronicasebano.objetos` | `Objeto` (abstracta), `Arma`, `Pocion`, `Inventario` |
| `cronicasebano.mundo` | `Equipo`, `Mazmorra`, `RegistroCombate` (inmutable), `Suelo` |
| `cronicasebano.excepciones` | `CapacidadExcedidaException`, `EquipoLlenoException`, `CombatienteEliminadoException`, `ObjetoNoEncontradoException` |
| `cronicasebano` | `Main` |

## Decisiones de diseño que tomé

- **Herencia:** `Personaje` y `Enemigo` heredan de la clase abstracta `Combatiente`
  (porque ambas clases comparten cosas en común como un nombre, y vida, además que ambos pueden atacar). `Combatiente` concentra
  nombre, vida actual, vida máxima, nivel, `recibirDano`, `estaVivo`, `restaurarVida`, `atacar` y el
  método abstracto `calcularAtaque()`. Así un personaje ataca a un enemigo y viceversa.
- **Composición entre Personaje e Inventario:** el personaje crea su inventario desde su constructor; al morir,
  el inventario se elimina y desvincula de este.
- **Agregación entre Inventario y Objeto / Suelo y Objeto:** los objetos existen por sí mismos; al morir el
  personaje, los objetos caen al suelo donde está ubicado (la mazmorra ubica a todos los peleadores en su propio suelo).
- **Agregación entre Equipo y Personaje (0..3):** disolver el equipo no elimina a los personajes.
  Al agregarse a otro equipo, el personaje deja el anterior.
- **Asociación entre Mazmorra — Equipo y Mazmorra — Enemigo (1..*)**, y **composición entre Mazmorra y RegistroCombate**.
  `RegistroCombate` es inmutable (solo se guardan las acciones hechas durantela mazmorra), `getHistorial()` devuelve una lista de solo lectura con todos los hechos.
- **Polimorfismo en los objetos:** `Objeto.usar(Personaje)` es abstracto ya que cualquier objeto es usado de una forma u otra. `Pocion` cura al usarse y se consume;
  `Arma` se equipa y permanece en el inventario.
- Los personajes eliminados siguen en la lista del equipo hasta que este se disuelve, pero ya no pueden atacar ni recibir ataques.

## Fórmulas para los ataques de los personajes y enemigos

| Combatiente | Ataque base mediante el método (`calcularAtaque`)                                                           |
|---|-------------------------------------------------------------------------------------------------------------|
| Guerrero | `fuerza + 2 × nivel`                                                                                        |
| Mago | `2 × poderMagico + nivel`, gasta 10 de maná por ataque; si no tiene maná suficiente, el daño de ataque es 0 |
| Arquero | `punteria + nivel`, gasta 1 flecha por ataque; sin flechas no ataca (=0)                                    |
| Orco | `5 + 2 × nivel`                                                                                             |
| Dragón | `12 + 3 × nivel` (a igual nivel, siempre más que el Orco)                                                   |

**Daño real de un ataque** : `calcularAtaque() + daño base del arma equipada (solo para los personajes) + bonus`.
Por ejemplo un mago sin maná pero con un arma equipada todavía golpea con el daño del arma.

**Vida:** nunca baja de 0 ni supera la vida máxima. Una poción restaura con `min(vidaMaxima, vida + vidaRestaurada)` para precisamente evitar una cura por poción exceda la vida máxima.

## Sobrecarga implementada en el programa

- `Combatiente.atacar(Combatiente)` y `Combatiente.atacar(Combatiente, int bonus)` .
- `Inventario.agregar(Objeto)` y `Inventario.agregar(List<Objeto>)` (uno o varios a la vez).

## Reglas de la mazmorra (partida)

En cada ronda, cada personaje vivo ataca al primer enemigo vivo y después cada enemigo vivo ataca
al personaje vivo con menos vida. La mazmorra termina cuando mueren todos los enemigos (se marca como `VICTORIA`) o todo el
equipo (se marca como `DERROTA`); para evitar alargar de más la mazmorra, a las 100 rondas, esta termina como `SIN_VENCEDOR`. Al terminar se disuelve
al equipo.

## Pruebas 

| Clase | Qué prueba                                                                                                                          |
|---|-------------------------------------------------------------------------------------------------------------------------------------|
| `AtaquePersonajesTest` | mago ataca sin maná, arquero ataca sin flechas|
| `VidaYPocionTest` | `recibirDano` no debe dejar la vida bajo 0; la poción no excede el máximo y se consume                                              |
| `InventarioTest` | rechazar un objeto por capacidad de peso excedida; al morir todos los objetos pasan al suelo y el inventario deja de existir |
| `EquipoTest` | rechazar un cuarto miembro para el equipo; disolver debe conservar a los personajes                                |

## Capturas de ejecución

A continuación muestro algunas pruebas unitarias hechas para comprobar funcionalidades de reglas específicas del videojuego:

## Primer conjunto de pruebas: añadir un 4to personaje al equipo y disolver el equipo
![Prueba unitaria 1](evidencias_ejecucion/prueba1_equipo.png)

## Segundo conjunto de pruebas: objeto muy pesado para el inventario y objetos cayendo al suelo
![Prueba unitaria 2](evidencias_ejecucion/prueba2_inventario.png)

## Tercer conjunto de pruebas: vida debajo de 0 y consumir una poción
![Prueba unitaria 3](evidencias_ejecucion/prueba3_vidaYpocion.png)

## Cuarto conjunto de pruebas: ataques sin municiones de personajes
![Prueba unitaria 4](evidencias_ejecucion/prueba4_ataquesSinRecursos.png)
