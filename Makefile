JC = javac
JVM = java
SRC_DIR = src
BIN_DIR = bin
# change after when adding real files
MAIN = HelloWorld

all:
	mkdir -p $(BIN_DIR)
	$(JC) -d $(BIN_DIR) $(SRC_DIR)/*.java

run: all
	$(JVM) -cp $(BIN_DIR) $(MAIN)

clean:
	rm -rf $(BIN_DIR)