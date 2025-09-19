JC = javac
JFLAGS = -g
TARGET = Main
SOURCES = Main.java AVLTree.java Stock.java GUIVisualization.java RandomInputGenerator.java StockDataManager.java

default: $(TARGET)

$(TARGET): $(SOURCES)
	$(JC) $(JFLAGS) $^
	java $(TARGET) input.txt


clean:
	rm -f *.class

.PHONY: clean default