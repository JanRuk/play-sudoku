package com.janindarukshan.sudoku;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class PuzzleLoader {

    private final List<char[][]> puzzles;

    public PuzzleLoader(Path file) throws IOException {
        puzzles = new ArrayList<>();
        for (String line : Files.readAllLines(file)) {
            line = line.trim();
            if (validateLine(line)) {
                puzzles.add(parseLine(line));
            }
        }
        if (puzzles.isEmpty()) {
            throw new IllegalArgumentException("No valid puzzle found in the file.");
        }
    }

    public char[][] randomPuzzle() {
        var rand = new Random();
        return deepCopy(puzzles.get(rand.nextInt(puzzles.size())));
    }

    private static char[][] deepCopy(char[][] src) {
        var copy = new char[9][9];
        for (int i = 0; i < 9; i++) {
            System.arraycopy(src[i], 0, copy[i], 0, 9);
        }
        return copy;
    }

    public char[][] parseLine(String line) {
        var grid = new char[9][9];
        for (int i = 0; i < 81; i++) {
            int row = i / 9;
            int col = i % 9;
            grid[row][col] = line.charAt(i);
        }
        return grid;
    }

    public boolean validateLine(String line){
        if (line.length() != 81) {
            return false;
        }
        for (char ch : line.toCharArray()) {
            if (!(ch == '.' || (ch >= '1' && ch <= '9'))) return false;
        }
        return true;
    }

}
