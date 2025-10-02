package com.janindarukshan.sudoku;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class Game {

    private SudokuGrid grid;
    private final PuzzleLoader loader;
    private final InputParser parser;

    public Game(Path puzzleFile) throws IOException {
        loader = new PuzzleLoader(puzzleFile);
        parser = new InputParser();
        grid = new SudokuGrid(loader.randomPuzzle());
    }
    private void loop() {
        var sc = new Scanner(System.in);
        while (true) {
            System.out.println(grid.render());
            if (grid.isSolved()) {
                System.out.println("Congratulations! 🥳 You solved the puzzle 🧩");
                break;
            }

            System.out.println("Enter move (eg. B4 9) or RESET, NEW, UNDO, ORIGINAL, QUIT:");
            var line = sc.nextLine().trim().toUpperCase();
            if (line.isEmpty()) {
                continue;
            }
            if (parser.isCommand(line)) {
                var cmd = parser.commandKey(line);
                switch (cmd) {
                    case 'R' -> grid.resetToOriginal();
                    case 'N' -> grid = new SudokuGrid(loader.randomPuzzle());
                    case 'U' -> grid.undo();
                    case 'O' -> {
                        System.out.println("Original grid");
                        var original = new SudokuGrid(loader.randomPuzzle());
                        System.out.println(grid.render());
                        System.out.println("Press Enter to continue...");
                        sc.nextLine();
                    }
                    case 'Q' -> {
                        System.out.println("Thanks for playing");
                        return;
                    }
                }
            } else {
                var parts = line.split("\\s+");
                if (parts.length != 2) {
                    System.out.println("Invalid input.");
                    continue;
                }

                try { var pos = parser.parsePosition(parts[0]); var digit = parser.parseDigit(parts[1]);
                    if (!grid.isLegal(pos, digit)) {
                        System.out.println("That move breaks Sudoku rules.");
                        continue;
                    }
                    if (!grid.place(pos, digit)) {
                        System.out.println("You cannot overwrite a given number");
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("Error" + e.getMessage());
                }
            }
        }
        sc.close();
    }

    public static void main(String[] args) throws IOException{
        var file = Path.of("src/main/resources/sudokupuzzle.txt");
        var g = new Game(file);
        g.loop();

    }
}
