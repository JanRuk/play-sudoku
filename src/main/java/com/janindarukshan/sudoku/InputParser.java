package com.janindarukshan.sudoku;

public class InputParser {

    public boolean isCommand(String input) {
        if (input.isEmpty()) return false;

        char c = Character.toUpperCase(input.charAt(0));
        return "RNUOQ".indexOf(c) >= 0;
    }

    public char commandKey(String input){
        return Character.toUpperCase(input.charAt(0));
    }

    public Position parsePosition(String token) {

        if (token.length() != 2) throw new IllegalArgumentException("Bad position" + token);
        char colChar = Character.toUpperCase(token.charAt(0));
        var rowChar = token.charAt(1);
        int col = "ABCDEFGHI".indexOf(colChar);
        if (col == -1) throw new IllegalArgumentException("Bad column" + col);
        int row = rowChar - '1';
        if (row < 0 || row > 8) throw new IllegalArgumentException("Bad row" + row);
        return new Position(row, col);
    }

    public char parseDigit(String token) {
        if (token.length() != 1) throw new IllegalArgumentException("Bad number" + token);
        char ch = token.charAt(0);
        if (ch < '1' || ch > '9') throw new IllegalArgumentException("Number must be between 1 and 9");
        return ch;
    }
}

