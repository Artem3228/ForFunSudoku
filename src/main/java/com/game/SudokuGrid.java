package com.game;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class SudokuGrid {

    private final int[][] grid;
    private final int[][] solution;
    private final int[][] hints;
    private final boolean[][] fixedCells;

    public SudokuGrid() {
        this.grid = new int[9][9];
        this.solution = new int[9][9];
        this.hints = new int[9][9];
        this.fixedCells = new boolean[9][9];
        generateNewPuzzle();
    }

    public final void generateNewPuzzle() {
        generateSolution();
        removeNumbersForPuzzle(40);
    }

    private void generateSolution() {
        clearGrid();
        solve(0, 0);
        for (int i = 0; i < 9; i++) {
            System.arraycopy(grid[i], 0, solution[i], 0, 9);
        }
    }

    private boolean solve(int row, int col) {
        if (row == 9) {
            return true;
        }
        if (col == 9) {
            return solve(row + 1, 0);
        }
        if (grid[row][col] != 0) {
            return solve(row, col + 1);
        }
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        Collections.shuffle(numbers);
        for (int num : numbers) {
            if (isValidPlacement(row, col, num)) {
                grid[row][col] = num;
                if (solve(row, col + 1)) {
                    return true;
                }
                grid[row][col] = 0;
            }
        }
        return false;
    }

    private void removeNumbersForPuzzle(int numToRemove) {
        Random random = new Random();
        int removed = 0;
        while (removed < numToRemove) {
            int row = random.nextInt(9);
            int col = random.nextInt(9);
            if (grid[row][col] != 0 && !fixedCells[row][col]) {
                grid[row][col] = 0;
                removed++;
            }
        }
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (grid[i][j] != 0) {
                    fixedCells[i][j] = true;
                }
            }
        }
    }

    public boolean isValidPlacement(int row, int col, int number) {
        for (int i = 0; i < 9; i++) {
            if (grid[row][i] == number) {
                return false;
            }
        }
        for (int i = 0; i < 9; i++) {
            if (grid[i][col] == number) {
                return false;
            }
        }
        int boxRow = row - row % 3;
        int boxCol = col - col % 3;
        for (int i = boxRow; i < boxRow + 3; i++) {
            for (int j = boxCol; j < boxCol + 3; j++) {
                if (grid[i][j] == number) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isSolved() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (grid[i][j] != solution[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean setCellValue(int row, int col, int value) {
        if (fixedCells[row][col]) {
            return false;
        }
        if (value < 0 || value > 9) {
            return false;
        }
        if (value == 0) {
            grid[row][col] = 0;
            return true;
        }

        int previousValue = grid[row][col];
        grid[row][col] = 0;
        boolean valid = isValidPlacement(row, col, value);
        if (valid) {
            grid[row][col] = value;
            return true;
        }
        grid[row][col] = previousValue;
        return false;
    }

    private void clearGrid() {
        for (int i = 0; i < 9; i++) {
            Arrays.fill(grid[i], 0);
            Arrays.fill(hints[i], 0);
            Arrays.fill(fixedCells[i], false);
        }
    }

    public int[][] getGrid() {
        int[][] copy = new int[9][9];
        for (int i = 0; i < 9; i++) {
            System.arraycopy(grid[i], 0, copy[i], 0, 9);
        }
        return copy;
    }

    public int getCellValue(int row, int col) {
        return grid[row][col];
    }

    public boolean isCellFixed(int row, int col) {
        return fixedCells[row][col];
    }
}
