JC = javac
JVM = java
SRC_DIR = src
BIN_DIR = bin
MAIN = fr.fortytwo.avaj.Simulator
SRCS = $(shell find $(SRC_DIR) -name "*.java")
ARG ?= 
VALID = scenarios/valid_small.txt
INVALID = scenarios/invalid_format.txt

all:
	mkdir -p $(BIN_DIR)
	$(JC) -d $(BIN_DIR) $(SRCS)

run: all
	$(JVM) -cp $(BIN_DIR) $(MAIN) $(ARG)

test: all
	@for file in scenarios/*; do \
		echo ""; \
		echo "-------------------------------------------"; \
		echo "Running test on: $$file"; \
		$(JVM) -cp $(BIN_DIR) $(MAIN) $$file; \
	done

valid: all
	$(JVM) -cp $(BIN_DIR) $(MAIN) $(VALID)

invalid: all
	$(JVM) -cp $(BIN_DIR) $(MAIN) $(INVALID)

clean:
	rm -rf $(BIN_DIR)

phony: all run test valid invalid clean