JC = javac
JVM = java
SRC_DIR = src
BIN_DIR = bin
# change after when adding real files
MAIN = Simulator
ARG ?= 42_eval/scenario.txt
VALID = 42_eval/scenario.txt
WRONG = 42_eval/wrong_scenario.txt

all:
	mkdir -p $(BIN_DIR)
	$(JC) -d $(BIN_DIR) $(SRC_DIR)/*.java

run: all
	$(JVM) -cp $(BIN_DIR) $(MAIN)

test: all
	$(JVM) -cp $(BIN_DIR) $(MAIN) $(ARG)

valid: all
	$(JVM) -cp $(BIN_DIR) $(MAIN) $(VALID)

wrong: all
	$(JVM) -cp $(BIN_DIR) $(MAIN) $(WRONG)

clean:
	rm -rf $(BIN_DIR)

phony: all run test valid wrong clean