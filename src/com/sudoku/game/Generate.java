package com.sudoku.game;

import java.util.*;

class Generate {

	static boolean fillBoard(AbstractSudoku boardObject) {

		for (int row = 0; row < 9; row++) {
			for (int col = 0; col < 9; col++) {

				if (boardObject.getCell(row, col) == 0) {

					// we can also generate random number by random.nextInt() but it can generate a
					// value that is generated already

					List<Integer> nums = new ArrayList<>();
					for (int i = 1; i <= 9; i++)
						nums.add(i);
					Collections.shuffle(nums);

					for (int num : nums) {

						if (Validator.isValid(boardObject, row, col, num)) {

							boardObject.setCell(row, col, num);

							if (fillBoard(boardObject))
								return true;

							boardObject.setCell(row, col, 0);
						}
					}
					return false;
				}
			}
		}
		return true;
	}

	static void removeCells(AbstractSudoku boardObject, int count) {

		Random random = new Random();

		while (count > 0) {
			int row = random.nextInt(9);
			int col = random.nextInt(9);

			if (boardObject.getCell(row, col) != 0) {
				boardObject.setCell(row, col, 0);
				count--;
			}
		}
	}
}
