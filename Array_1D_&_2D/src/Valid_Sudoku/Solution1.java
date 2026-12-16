package Valid_Sudoku;

import java.util.HashSet;

public class Solution1 {
	public boolean isValidSudoku(char[][] board) {
		int n = board.length;

		for (int i = 0; i < n; i++) {
			HashSet<Character> set = new HashSet<>();
			for (int j = 0; j < n; j++) {
				if (board[i][j] == '.') {
					continue;
				}

				if (set.contains(board[i][j])) {
					return false;
				}
				set.add(board[i][j]);
			}
		}

		for (int i = 0; i < n; i++) {
			HashSet<Character> set = new HashSet<>();
			for (int j = 0; j < n; j++) {
				if (board[j][i] == '.') {
					continue;
				}

				if (set.contains(board[j][i])) {
					return false;
				}
				set.add(board[j][i]);
			}
		}

		for (int i = 0; i < n; i += 3) {
			for (int j = 0; j < n; j += 3) {
				HashSet<Character> set = new HashSet<>();
				for (int p = i; p < i + 3; p++) {
					for (int q = j; q < j + 3; q++) {
						if (board[p][q] == '.') {
							continue;
						}

						if (set.contains(board[p][q])) {
							return false;
						}

						set.add(board[p][q]);
					}
				}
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

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.isValidSudoku(board));
	}
}