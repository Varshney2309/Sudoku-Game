package com.sudoku.game;

abstract class AbstractSudoku {
	// we can also do this
	// private int[][] board=new int[9][9];

	private int[][] board;

	AbstractSudoku() {
		this.board = new int[9][9];
	}

	public int[][] getBoard() {
		return board;
	}

	public int getCell(int row, int col) {
		return board[row][col];
	}

	public void setCell(int row, int col, int value) {
		board[row][col] = value;
	}

	abstract void printBoard();
}
