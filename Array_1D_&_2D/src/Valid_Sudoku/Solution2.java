package Valid_Sudoku;

import java.util.HashSet;

public class Solution2 {
	public boolean isValidSudoku(char[][] board) {
		HashSet<String> set = new HashSet<>();
		for (int i = 0; i < 9; i++) {
			for (int j = 0; j < 9; j++) {
				if (board[i][j] == '.') {
					continue;
				}

				String row = board[i][j] + "_ROW_ " + i;
				String col = board[i][j] + "_COL_ " + j;
				String box = board[i][j] + "_BOX_" + i / 3 + "_BOX_ " + j / 3;

				if (set.contains(row) || set.contains(col) || set.contains(box)) {
					return false;
				}
				set.add(row);
				set.add(col);
				set.add(box);
			}
		}

		return true;
	}

	public static void main(String[] args) {
		char[][] board = { { '5', '3', '.', '.', '7', '.', '.', '.', '.' },
				{ '6', '.', '.', '1', '9', '5', '.', '.', '.' }, { '.', '9', '8', '.', '.', '.', '.', '6', '.' },
				{ '8', '.', '.', '.', '6', '.', '.', '.', '3' }, { '4', '.', '.', '8', '.', '3', '.', '.', '1' },
				{ '7', '.', '.', '.', '2', '.', '.', '.', '6' }, { '.', '6', '.', '.', '.', '.', '2', '8', '.' },
				{ '.', '.', '.', '4', '1', '9', '.', '.', '5' }, { '.', '.', '.', '.', '8', '.', '.', '7', '9' } };

		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.isValidSudoku(board));
	}
}