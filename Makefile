default: run

run:
	./gradlew run

clean:
	./gradlew clean

Playground:
	./gradlew clean Playground

tests: Playground