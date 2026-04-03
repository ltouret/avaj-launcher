MAIN = fr.fortytwo.avaj.Simulator
ARG ?= 

all:
	find * -name "*.java" > sources.txt
	javac @sources.txt

run: all
	java $(MAIN) $(ARG)

test: all
	@for file in scenarios/*; do \
		echo ""; \
		echo "-------------------------------------------"; \
		echo "Running test on: $$file"; \
		java $(MAIN) $$file; \
	done

clean:
	find * -name "*.class" -delete
	rm -f sources.txt
	rm -f simulation.txt

.PHONY: all run test clean