package com.sudoku.game;

public class Validator {

	static boolean checkRow(AbstractSudoku boardObject, int row, int num) {
		for (int i = 0; i < 9; i++) {
			if (boardObject.getCell(row, i) == num)
				return false;
		}
		return true;
	}

	static boolean checkCol(AbstractSudoku boardObject, int col, int num) {
		for (int i = 0; i < 9; i++) {
			if (boardObject.getCell(i, col) == num)
				return false;
		}
		return true;
	}

	static boolean checkBox(AbstractSudoku boardObject, int row, int col, int num) {
		int select_row = row - row % 3;
		int select_col = col - col % 3;

		for (int i = 0; i < 3; i++)
			for (int j = 0; j < 3; j++)
				if (boardObject.getCell(select_row + i, select_col + j) == num)
					return false;

		return true;
	}

	static boolean isValid(AbstractSudoku boardObject, int row, int col, int num) {
		return checkRow(boardObject, row, num) && checkCol(boardObject, col, num)
				&& checkBox(boardObject, row, col, num);
	}
}
