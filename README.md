# 🎮 _Tower Defense_ Game

Java Tower Defense project featuring multiple game modes, towers, bloons, unit tests, and JAR generation.

The concept of the game is based on defending a board against waves of bloons by _strategically_ placing different types of towers.

At each game tick, bloons advance across the board following a path that is generated randomly at the start of the game. This means the player does not know the route in advance and must adapt their strategy during the game.

Each tower has unique abilities, attack ranges, and effects that can be used to slow down, damage, or eliminate bloons before they reach the end of the map.

The player must combine tower types, optimize placements, and react to the evolving situation to survive increasingly difficult waves.

![Mon projet](./src/images/start.png)
![Mon projet](./src/images/start_round.png)

### Requirements

Before starting, make sure the following tools are installed:

Java JDK 17+ (or compatible version)<br>
GNU Make

### Project Compilation

#### Compile the entire project :

```bash
make compile
```

#### Compile and generate all JAR files :

```bash
make jar
```

#### Compile the project, run tests, and generate documentation :

```bash
make all
```

### Running the Game

#### A Interactive Mode :

```bash
make run-jar-towerdefense-a-interactive
```

#### B Interactive Mode :

```bash
make run-jar-towerdefense-b-interactive
```
