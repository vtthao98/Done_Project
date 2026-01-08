package o_an_quan;

import java.awt.Rectangle;
import java.util.Random;

public class InputManager {
	public int checkBoard;
	public int oDaChon;
	public boolean chon, mayChon;
	public boolean run, muiTen;
	public int runX, runY;
	public Rectangle r = new Rectangle(DataLoader.rectBoard[0][0][0], DataLoader.rectBoard[1][0][1],
			DataLoader.rectangleBoardWidth * 5, DataLoader.rectangleBoardHeight);

	public InputManager() {
		chon = false;
		run = false;
		mayChon = false;
	}

	void processMousePressed(int x, int y) {
		if (!mayChon) {
			if (!chon && r.contains(x, y)) {
				oDaChon = (x - DataLoader.rectBoard[0][0][0]) / DataLoader.rectangleBoardWidth;
				chon = true;
				checkBoard = 1;
				muiTen = true;
			} else if (chon) {
				int a = checkArrow(x, y, DataLoader.rectBoard[1][oDaChon][0], DataLoader.rectBoard[1][oDaChon][1]);
				if (a != 0) {
					DataLoader.rectBoard[checkBoard][oDaChon][2] = 0;
					beforeRun(a);
					run = true;
				} else {
					if (r.contains(x, y) &&
							DataLoader.rectBoard[1][(x - DataLoader.rectBoard[0][0][0]) / DataLoader.rectangleBoardWidth][2]>0) {
						oDaChon = (x - DataLoader.rectBoard[0][0][0]) / DataLoader.rectangleBoardWidth;
						muiTen = true;
					} else {
						chon = false;
					}
				}
			}
		}
	}

	private void beforeRun(int a) {
		if (a == 1) {
			runX = 111;
		} else
			runX = -111;
		if (checkBoard == 1)
			runY = -56;
		else
			runY = 56;
	}

	private int checkArrow(int x, int y, int Ax, int Ay) {
		Rectangle arrowL = new Rectangle(Ax - 60, Ay + 50, 50, 50);
		Rectangle arrowR = new Rectangle(Ax + 120, Ay + 50, 50, 50);
		if (arrowL.contains(x, y))
			return -1;
		else if (arrowR.contains(x, y))
			return 1;
		else
			return 0;
	}

	void luotMay() {
		Random r = new Random();
		checkBoard = 0;
		do {
			oDaChon = r.nextInt(5);
		} while (DataLoader.rectBoard[checkBoard][oDaChon][2] == 0);
		chon = true;
		int a = r.nextInt(10);
		if (a % 2 == 0)
			beforeRun(-1);
		else
			beforeRun(1);
		// run = false;
	}

	void resetBoard() {
		int[] a = new int[12];
		for (int i = 0; i < 12; i++) {
			if (i == 5) {
				a[5] = DataLoader.ovalBoard[1][2];
				continue;
			}
			if (i == 11) {
				a[11] = DataLoader.ovalBoard[0][2];
				continue;
			}
			if (i < 5) {
				a[i] = DataLoader.rectBoard[0][i][2];
				continue;
			}
			if (i > 5) {
				a[i] = DataLoader.rectBoard[1][10 - i][2];
				continue;
			}
		}
		for (int i = 0; i < 12; i++) {
		}
		int p = 0, v = 0, h = -1;
		for (int i = 4; i >= 0; i--) {
			for (int j = -1; j < 2; j += 2) {
				int b = mayChonO(a.clone(), i, j);
				if (b > p) {
					p = b;
					v = i;
					h = j;
				}
			}
		}
		if (p == 0) {
			Random r = new Random();
			do {
				v = r.nextInt(5);
			} while (a[v] == 0);
			if (v == 0)
				h = 1;
			else if (v == 4)
				h = -1;
			else {
				if (v % 2 == 0)
					h = -1;
				else
					h = 1;
			}
		}
		checkBoard = 0;
		oDaChon = v;
		chon = true;
		beforeRun(h);
	}

	private int mayChonO(int[] a, int o, int huong) {
		if (a[o] == 0) {
			return 0;
		} else {
			int soDa = a[o];
			a[o] = 0;
			for (int i = 1; i <= soDa; i++) {
				o += huong;
				if (o == -1)
					o = 11;
				else if (o == 12)
					o = 0;
				a[o]++;
			}
			o += huong;
			if (o == 5 || o == 11 || o == -1 || o == 12)
				return 0;
			else if (a[o] > 0) {
				return mayChonO(a, o, huong);
			} else {
				o += huong;
				if (o == -1)
					o = 11;
				else if (o == 12)
					o = 0;
				if (a[o] > 0)
					return a[o];
				else
					return 0;
			}
		}
	}
}
