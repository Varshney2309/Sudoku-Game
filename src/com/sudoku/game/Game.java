package com.sudoku.game;

import java.util.*;

public class Game {

	static boolean isBoardFull(AbstractSudoku boardObject) {

		for (int i = 0; i < 9; i++) {
			for (int j = 0; j < 9; j++) {
				if (boardObject.getCell(i, j) == 0)
					return false;
			}
		}
		return true;
	}

	static boolean askContinue(Scanner scanner) {

		while (true) {
			System.out.print("Continue playing? (y/n): ");
			String choice = scanner.next().toLowerCase();

			if (choice.equals("y"))
				return true;
			if (choice.equals("n"))
				return false;

			System.out.println("Enter y or n only");
		}
	}

	static int getValidRange(Scanner scanner, String message, int min, int max) {

		while (true) {
			System.out.print(message);

			if (scanner.hasNextInt()) {
				int value = scanner.nextInt();

				if (value >= min && value <= max)
					return value;
				else
					System.out.println("Invalid! Range should be in " + min + "-" + max);
			} else {
				System.out.println("Invalid! Enter integer only");
				scanner.next();
			}
		}
	}

	static String getMode(Scanner scanner) {

		while (true) {
			System.out.println("Choose Mode: easy / medium / hard");
			String mode = scanner.next().toLowerCase();

			if (mode.equals("easy") || mode.equals("medium") || mode.equals("hard"))
				return mode;

			System.out.println("Invalid mode!");
		}
	}

	static void validateGrid(AbstractSudoku boardObject) throws InvalidSudokuException {

		for (int i = 0; i < 9; i++) {
			for (int j = 0; j < 9; j++) {

				int value = boardObject.getCell(i, j);

				if (value < 0 || value > 9)
					throw new InvalidSudokuException("Invalid number found");
			}
		}
	}

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		SudokuBoard game = new SudokuBoard();

		try {

			String mode = getMode(scanner);

			Generate.fillBoard(game);

			// Difficulty
			if (mode.equals("easy"))
				Generate.removeCells(game, 30);
			else if (mode.equals("medium"))
				Generate.removeCells(game, 45);
			else
				Generate.removeCells(game, 55);

			validateGrid(game);

			while (true) {

				game.printBoard();

				if (isBoardFull(game)) {
					System.out.println("Game Finished! You Win!");
					break;
				}

				int row = getValidRange(scanner, "Row(0-8): ", 0, 8);
				int col = getValidRange(scanner, "Col(0-8): ", 0, 8);
				int num = getValidRange(scanner, "Num(1-9): ", 1, 9);

				if (game.getCell(row, col) != 0) {
					System.out.println("Already filled");
					continue;
				}

				if (Validator.isValid(game, row, col, num)) {
					game.setCell(row, col, num);
				} else {
					System.out.println("Invalid move");
				}

				if (isBoardFull(game)) {
					game.printBoard();
					System.out.println(" Congratulations! You Win!");

					if (!askContinue(scanner)) {
						System.out.println("Game Over!");
						break;
					}

				}

			}

		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
	}
}
