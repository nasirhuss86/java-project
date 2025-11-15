# Simple Java Project

This is a minimal Java project demonstrating a small `App` class and a simple test harness.

Files:
- `src/main/java/com/example/App.java` — main application and a small `add` method.
- `src/test/java/com/example/AppTest.java` — simple test harness (no JUnit) that runs as a Java program.
- `build_and_run.sh` — helper script to compile and run the app and test.

How to build and run (macOS / zsh):

1. Compile:

```sh
javac -d out src/main/java/com/example/App.java src/test/java/com/example/AppTest.java
```

or use the script:

```sh
./build_and_run.sh
```

2. Run:

```sh
java -cp out com.example.App
java -cp out com.example.AppTest
```

This project does not use Maven/Gradle — it is intentionally minimal and uses plain javac/java so it works where JDK is installed.

License: Public domain for small demo code.
