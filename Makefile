############################################
# Makefile - reorganised
############################################

SRC := src
CLASSES := classes
TEST_CLASSES := test/classes
JUNIT := junit-console.jar
JAVAC := javac
JAR := jar

.PHONY: all compile compile_src compile_tests run_tests clean javadoc jar build_game 
.PHONY: compile_board compile_bloon compile_tower compile_game compile_livrable3a compile_livrable3b
.PHONY: execute_livrable2a execute_livrable2b execute_jar2 execute_livrable3a execute_livrable3b

# Default targets: generate docs, run tests and create jars
all: run_tests jar javadoc

## Compilation groups
compile: compile_src

compile_src: compile_board compile_bloon compile_tower compile_game

compile_board:
	$(JAVAC) -sourcepath $(SRC) $(SRC)/towerDefense/board/*.java -d $(CLASSES)

compile_bloon:
	$(JAVAC) -sourcepath $(SRC) $(SRC)/towerDefense/bloon/*.java -d $(CLASSES)

compile_effect_tower:
	$(JAVAC) -sourcepath $(SRC) $(SRC)/towerDefense/tower/effectTower/*.java -d $(CLASSES)

compile_projectile_tower:
	$(JAVAC) -sourcepath $(SRC) $(SRC)/towerDefense/tower/projectileTower/*.java -d $(CLASSES)

compile_tower_util:
	$(JAVAC) -sourcepath $(SRC) $(SRC)/towerDefense/tower/util/*.java -d $(CLASSES)

compile_tower: compile_effect_tower compile_projectile_tower compile_util
	$(JAVAC) -sourcepath $(SRC) $(SRC)/towerDefense/tower/*.java -d $(CLASSES)

compile_action:
	mkdir -p $(CLASSES)
	$(JAVAC) -sourcepath $(SRC) $(SRC)/towerDefense/action/*.java -d $(CLASSES)
	
compile_util:
	mkdir -p $(CLASSES)
	$(JAVAC) -sourcepath $(SRC) $(SRC)/towerDefense/util/*.java -d $(CLASSES)

compile_game: compile_bloon compile_board compile_tower
	$(JAVAC) -sourcepath $(SRC) $(SRC)/towerDefense/Game.java -d $(CLASSES)

compile_rendu: compile_game
	$(JAVAC) -sourcepath $(SRC) $(SRC)/towerDefense/*.java -d $(CLASSES)

## Tests
compile_tests: compile_src
	mkdir -p $(TEST_CLASSES)
	javac -classpath junit-console.jar:classes test/towerDefense/tower/*.java -d test/classes
	javac -classpath junit-console.jar:classes test/towerDefense/board/*.java -d test/classes
	javac -classpath junit-console.jar:classes test/towerDefense/bloon/*.java -d test/classes
	javac -classpath junit-console.jar:classes test/towerDefense/*.java -d test/classes


run_tests: compile_tests
	java -jar $(JUNIT) -classpath "$(TEST_CLASSES):$(CLASSES)" --scan-classpath

## Javadoc
javadoc:
	javadoc -sourcepath $(SRC) -subpackages towerDefense -d docs

## Jars and execution

execute_AInter: compile_rendu
	java -classpath $(CLASSES) towerDefense.TowerDefenseAInteractive 12 10

execute_BInter: compile_rendu
	java -classpath $(CLASSES) towerDefense.TowerDefenseBInterractive 12 12 5

execute_BRandom: compile_rendu
	java -classpath $(CLASSES) towerDefense.TowerDefenseBRandom 12 12 5

execute_ARandom: compile_rendu
	java -classpath $(CLASSES) towerDefense.TowerDefenseARandom 12 12



## Utility
clean:
	rm -rf $(CLASSES) $(TEST_CLASSES) *.jar docs

jar: towerdefense-a-interactive towerdefense-b-interactive towerdefense-a-random towerdefense-b-random

towerdefense-a-interactive : compile_rendu
	$(JAR) cvfe towerdefense-a-interactive.jar towerDefense.TowerDefenseAInteractive -C $(CLASSES) .

towerdefense-b-interactive : compile_rendu
	$(JAR) cvfe towerdefense-b-interactive.jar towerDefense.TowerDefenseBInteractive -C $(CLASSES) .

towerdefense-a-random : compile_rendu
	$(JAR) cvfe towerdefense-a-random.jar towerDefense.TowerDefenseARandom -C $(CLASSES) .

towerdefense-b-random : compile_rendu
	$(JAR) cvfe towerdefense-b-random.jar towerDefense.TowerDefenseBRandom -C $(CLASSES) .

run-jar-towerdefense-a-interactive: towerdefense-a-interactive
	java -jar towerdefense-a-interactive.jar 12 12 5

run-jar-towerdefense-b-interactive: towerdefense-b-interactive
	java -jar towerdefense-b-interactive.jar 12 12 5

run-jar-towerdefense-a-random: towerdefense-a-random
	java -jar towerdefense-a-random.jar 12 12

run-jar-towerdefense-b-random: towerdefense-b-random
	java -jar towerdefense-b-random.jar 12 12 5
	