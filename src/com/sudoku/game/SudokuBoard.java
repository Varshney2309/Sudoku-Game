package com.sudoku.game;

public class SudokuBoard extends AbstractSudoku {

	void printBoard() {

		int[][] board = getBoard();

		for (int i = 0; i < 9; i++) {

			if (i % 3 == 0)
				System.out.println("  ------- ------- -------");

			System.out.print(" | ");

			for (int j = 0; j < 9; j++) {

				if (board[i][j] == 0)
					System.out.print("_ ");
				else
					System.out.print(board[i][j] + " ");

				if ((j + 1) % 3 == 0)
					System.out.print("| ");
			}

			System.out.println();
		}

		System.out.println("  ------- ------- -------");
	}
}
