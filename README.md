The current form of the project is a Gradle build with the "Java" plugin. The build file has been modified to build an executable jar from the command line.

On Mac / Linux based systems, use the following command from the project's top-level directory:
```
./gradlew clean build jar
```
On Windows based systems, use the command:
```
./gradlew.bat clean build jar
```

The executable jar can be executed from command line with Java's -jvm option.

On all systems, use the following command from the project's top-level directory:
```
java -jar build/libs/GUISudoku-1.0-SNAPSHOT.jar
```

Changes made from initial UML:
Main has a SudokuPuzzle rather than a SudokuGUI, composite (change)
SudokuGUI has a SudokuController, composite (addition)
SudokuController has a SudokuPuzzle, composite, (change from SudokuPuzzle has a SudokuController, composite)
row and col instead of currentSpot (in SudokuPuzzle)
SudokuPuzzle has a SudokuGUI, composite (addition)
Controller methods is keyPressed rather than actionPerformed
Use-Case: On step 3, user can type 0-9 rather than 1-9