package com.janindarukshan.sudoku;

import java.util.ArrayDeque;
import java.util.Deque;

public class SudokuGrid {

    private char[][] original;
    private char[][] current;
    Deque<Move> history;

    public SudokuGrid(char[][] puzzle) {
        this.original = deepCopy(puzzle);
        this.current = deepCopy(puzzle);
        this.history = new ArrayDeque<>();
    }

    public void resetToOriginal() {
        copyInto(original, current);
        history.clear();
    }

    public boolean isGiven(Position pos) {
        return original[pos.row()][pos.col()] != '.';
    }

    public boolean isLegal(Position pos, char value) {
        if (value < '1' || value > '9') {
            return false;
        }

        for (int c = 0; c < 9; c++) {
            if (current[pos.row()][c] == value) {
                return false;
            }
        }

        for (int r = 0; r < 9; r++) {
            if (current[r][pos.col()] == value) {
                return false;
            }
        }

        int boxRow = (pos.row() / 3) * 3;
        int boxCol = (pos.col() / 3) * 3;
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (current[boxRow + r][boxCol + c] == value) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean place(Position pos, char value) {
        if (isGiven(pos)) return false;
        char old = current[pos.row()][pos.col()];
        current[pos.row()][pos.col()] = value;
        history.push(new Move(pos, old, value));
        return true;
    }

    public void undo() {
        if (history.isEmpty()) return;
        var move = history.pop();
        current[move.pos().row()][move.pos().col()] = move.oldVal();
    }

    public boolean isSolved() {
        for (int i = 0; i < 9; i++) {
            if (!isComplete(current[i])) return false;
            if (!isComplete(column(i))) return false;
        }

        for (int br = 0; br < 3; br++) {
            for (int bc = 0; bc < 3; bc++) {
                if (!isComplete(box(br, bc))) return false;
            }
        }
        return true;
    }

    private char[] box(int br, int bc) {
        var out = new char[9];
        int idx = 0;
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                out[idx++] = current[br * 3 + r][bc * 3 + c];
            }
        }
        return out;
    }

    private boolean isComplete(char[] nine) {
        var seen = new boolean[10];
        for (char ch : nine) {
            if (ch < '1' || ch > '9') return false;
            int d = ch - '0';
            if (seen[d]) return false;
            seen[d] = true;
        }
        return true;
    }

    public char[] column(int col) {
        var out = new char[9];
        for (int r = 0; r < 9; r++) {
            out[r] = current[r][col];
        }
        return out;
    }

    public String render() {
        var sb = new StringBuilder();
        sb.append("    A B C | D E F | G H I \n");
        sb.append("   -----------------------\n");
        for (int r = 0; r < 9; r++) {
            sb.append(r + 1).append(" | ");
            for (int c = 0; c < 9; c++) {
                sb.append(current[r][c]).append(' ');
                if (c == 2 || c == 5) {
                    sb.append("| ");
                }
            }
            sb.append("\n");
            if (r == 2 || r == 5) {
                sb.append("   -----+----------+-----\n");
            }
        }
        return sb.toString();
    }

    private static char[][] deepCopy(char[][] src) {
        char[][] copy = new char[9][9];
        for (int i = 0; i < 9; i++) {
            System.arraycopy(src[i], 0, copy[i], 0, 9);
        }
        return copy;
    }

    private static void copyInto(char[][] src, char[][] dest) {
        for (int i = 0; i < 9; i++) {
            System.arraycopy(src[i], 0, dest[i], 0, 9);
        }
    }
}
