package o_an_quan;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public class DataLoader {
	static int[][] rectStone = { { 355, 235 }, { 325, 255 }, { 355, 255 }, { 385, 255 }, { 325, 275 },
			{ 355, 275 }, { 385, 275 }, { 325, 295 }, { 355, 295 }, { 385, 295 }, { 355, 315 } };
	static int[][] ovalStone = { { 225, 285 }, { 253, 270 }, { 282, 285 }, { 225, 370 }, { 253, 385 },
			{ 282, 370 }, { 230, 300 }, { 881, 300 } };
	private int congDiem;
	static int[][][] rectBoard = {
			{ { 308, 223, 5 }, { 419, 223, 5 }, { 530, 223, 5 }, { 641, 223, 5 }, { 752, 223, 5 } },
			{ { 308, 336, 5 }, { 419, 336, 5 }, { 530, 336, 5 }, { 641, 336, 5 }, { 752, 336, 5 } } };
	static int[][] ovalBoard = { { 203, 223, 10 }, { 742, 223, 10 } };
	static int[][] score = { { 565, 153, 0 }, { 562, 545, 0 } };
	static final int ovalBoardWidth = 226;
	static final int rectangleBoardWidth = 111;
	static final int rectangleBoardHeight = 113;
	private BufferedImage small, big, punch, left, right, hand, drop, may, nguoi, back;
	private BufferedImage background;
	public BufferedImage background_paint, khung, on, off;
	boolean start = false;
	boolean getPoint, stop, de;
	private GamePanel_OAnQuan gp;
	int toaDoX, toaDoY, soDaNam, layDiemX, layDiemY, daX, daY;
	boolean[] bigStone = { true, true };
	int[] ktraConDa = { 0, 0 };

	public DataLoader(GamePanel_OAnQuan gp) {
		this.gp = gp;
		de = true;
//		loadFile();
		loadImage();
		loadBackgroundImage();
		copyImage();
		startImage();
		getPoint = false;
		stop = false;
	}

	void loadBackgroundImage() {
		try {
			if (start)
				background = ImageIO.read(getClass().getResourceAsStream("tre3.jpg"));
			else
				background = ImageIO.read(getClass().getResourceAsStream("oanquan.jpg"));
		} catch (IOException e) {
		}
	}

	private void loadImage() {
		try {
			small = ImageIO.read(getClass().getResourceAsStream("small.png"));
			big = ImageIO.read(getClass().getResourceAsStream("big.png"));
			punch = ImageIO.read(getClass().getResourceAsStream("punch.png"));
			left = ImageIO.read(getClass().getResourceAsStream("left.png"));
			right = ImageIO.read(getClass().getResourceAsStream("right.png"));
			hand = ImageIO.read(getClass().getResourceAsStream("hand.png"));
			drop = ImageIO.read(getClass().getResourceAsStream("drop.png"));
			khung = ImageIO.read(getClass().getResourceAsStream("khung.jpg"));
			on = ImageIO.read(getClass().getResourceAsStream("on.png"));
			off = ImageIO.read(getClass().getResourceAsStream("off.png"));
			may = ImageIO.read(getClass().getResourceAsStream("may.png"));
			nguoi = ImageIO.read(getClass().getResourceAsStream("nguoi.png"));
			back = ImageIO.read(getClass().getResourceAsStream("back.png"));
		} catch (IOException e) {
		}
	}

	public void startImage() {
		Graphics g = background_paint.getGraphics();
		g.setColor(Color.red);
		g.setFont(new Font("Times New Roman", Font.BOLD, 50));
		g.drawString("Bắt đầu", 680, 100);
		g.drawString("Hướng dẫn", 680, 170);
		g.drawString("Cấp độ:", 680, 240);
		g.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 40));
		g.drawString("Dễ", 850, 290);
		g.drawString("Khó", 850, 350);
		if (de) {
			g.fillOval(800, 265, 20, 20);
		}
		else
			g.fillOval(800, 325, 20, 20);
		g.drawImage(back, 20, 20, null);
		g.dispose();
	}

	public void copyImage() {
		background_paint = new BufferedImage(background.getWidth(), background.getHeight(), background.getType());
		Graphics g = background_paint.getGraphics();
		g.drawImage(background, 0, 0, null);
		g.setFont(new Font("Times New Roman", Font.BOLD, 40));
		if (start)
			g.drawString("Menu", 860, 50);

		g.dispose();
	}

	void setBoard(Graphics g) {
		for (int j = 0; j < 2; j++) {
			if (bigStone[j]) {
				if (ovalBoard[j][2] >= 10)
					g.drawImage(big, ovalStone[j + 6][0], ovalStone[j + 6][1], null);
				for (int k = 0; k < ovalBoard[j][2] - 10; k++) {
					if (k < 6)
						g.drawImage(small, ovalStone[k][0] + j * 648, ovalStone[k][1], null);
					else
						break;
				}
			} else {
				for (int k = 0; k < ovalBoard[j][2]; k++) {
					if (k < 6)
						g.drawImage(small, ovalStone[k][0] + j * 648, ovalStone[k][1], null);
					else
						break;
				}
			}
			g.drawImage(may, 300, 90, 156, 108, null);
			g.drawImage(nguoi, 300, 475, 156, 108, null);
			g.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 50));
			g.setColor(Color.red);
			g.drawString("Ô ăn quan", 400, 60);
		}

		g.setFont(new Font("Times New Roman", Font.BOLD, 15));
		g.setColor(Color.black);
		g.drawString("" + ovalBoard[0][2], ovalBoard[0][0] + 75, ovalBoard[0][1] + 200);
		g.drawString("" + ovalBoard[1][2], ovalBoard[1][0] + 140, ovalBoard[0][1] + 200);

		for (int j = 0; j < 2; j++) {
			for (int i = 0; i < 5; i++) {
				for (int k = 0; k < rectBoard[j][i][2]; k++) {
					if (k < 11)
						g.drawImage(small, rectStone[k][0] + i * rectangleBoardWidth,
								rectStone[k][1] + j * rectangleBoardHeight, null);
					else
						break;
				}
				g.drawString(rectBoard[j][i][2] + "", rectBoard[j][i][0] + 90, rectBoard[j][i][1] + 107);
			}
		}

		g.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 25));
		if (gp.inputManager.mayChon)
			g.drawString("Lượt của máy: " + soDaNam, 700, 152);
		else
			g.drawString("Lượt của bạn: " + soDaNam, 700, 545);

		g.setFont(new Font("Arial", Font.PLAIN, 40));
		g.setColor(Color.blue);
		for (int i = 0; i < 2; i++) {
			String s = score[i][2] + "";
			if (score[i][2] < 10)
				s = "0" + s;
			g.drawString(s, score[i][0], score[i][1]);
		}
	}

	void chonO(int i, int b, int j) {
		copyImage();
		Graphics g = background_paint.getGraphics();
		if (i < 5 && i > -1) {
			if (rectBoard[j][i][2] > 0) {
				if (soDaNam > 0 && gp.inputManager.chon) {
					rectBoard[j][(toaDoX - rectBoard[0][0][0]) / 111][2] = soDaNam;
					soDaNam = 0;
				}
				toaDoX = rectBoard[j][i][0] + rectangleBoardWidth / 2 - punch.getWidth() / 2;
				toaDoY = rectBoard[j][i][1] + rectangleBoardHeight / 2 - punch.getHeight() / 2;
				if (b % 2 == 1) {
					if (!getPoint)
						soDaNam = rectBoard[j][i][2];
					else
						congDiem = rectBoard[j][i][2];
					rectBoard[j][i][2] = 0;
					setBoard(g);
					g.drawImage(punch, toaDoX, toaDoY, null);
				} else {
					setBoard(g);
					g.drawImage(hand, toaDoX - 10, toaDoY - 15, null);
				}
				if (!gp.inputManager.mayChon && gp.inputManager.muiTen) {
					g.drawImage(left, rectBoard[1][i][0] - 60, rectBoard[1][i][1] + 50, 50, 50, null);
					g.drawImage(right, rectBoard[1][i][0] + 120, rectBoard[1][i][1] + 50, 50, 50, null);
				}
				gp.repaint();
			} else {
				gp.stopRunHand();
			}
		} else {
			if (i == 5)
				j = 1;
			else if (i == -1)
				j = 0;
			if (ovalBoard[j][2] > 0) {
				if (b % 2 == 1) {
					congDiem = ovalBoard[j][2];
					ovalBoard[j][2] = 0;
					setBoard(g);
					g.drawImage(punch, toaDoX, toaDoY, null);
				} else {
					toaDoX = toaDoX + gp.inputManager.runX;
					toaDoY = toaDoY + gp.inputManager.runY;
					setBoard(g);
					g.drawImage(hand, toaDoX - 10, toaDoY - 15, null);
					if (bigStone[j])
						bigStone[j] = false;
				}
			}
			gp.repaint();
		}
		g.dispose();
	}

	private void paintHandRun(Graphics g) {
		setBoard(g);
		g.drawImage(punch, toaDoX, toaDoY, null);
		g.dispose();
		gp.repaint();
		return;
	}

	void handRun() {
		gp.inputManager.muiTen = false;
		Rectangle r = new Rectangle(rectBoard[0][0][0], rectBoard[0][0][1], rectangleBoardWidth * 5,
				rectangleBoardHeight * 2);
		if (soDaNam > 0) {
			copyImage();
			Graphics g = background_paint.getGraphics();
			toaDoX = toaDoX + gp.inputManager.runX;
			if (r.contains(toaDoX, toaDoY)) {
				int i = (toaDoX - rectBoard[0][0][0]) / 111;
				rectBoard[gp.inputManager.checkBoard][i][2]++;
				soDaNam--;
				paintHandRun(g);
			} else {
				toaDoY = toaDoY + gp.inputManager.runY;
				if (gp.inputManager.runX < 0) {
					ovalBoard[0][2]++;
					soDaNam--;
				} else {
					ovalBoard[1][2]++;
					soDaNam--;
				}
				paintHandRun(g);
				toaDoY = toaDoY + gp.inputManager.runY;
				if (gp.inputManager.checkBoard == 0)
					gp.inputManager.checkBoard = 1;
				else
					gp.inputManager.checkBoard = 0;
				gp.inputManager.runY *= -1;
				gp.inputManager.runX *= -1;
			}
			if (soDaNam == 0) {
				int o;
				if (r.contains(toaDoX, toaDoY)) {
					o = (toaDoX - rectBoard[0][0][0]) / 111;
				} else {
					if (toaDoX > rectBoard[0][0][0]) {
						o = 5;
					} else {
						o = -1;
					}
				}
				ktraHetDa(o);
			}
		} else {
			if (getPoint) {
				getPoint(gp.inputManager.oDaChon);
			} else {
				stopHand();
			}
		}
//		}
	}

	private void stopHand() {
		if (ovalBoard[0][2] == 0 && ovalBoard[1][2] == 0) {
			if (score[0][2] > score[1][2])
				gp.endGame(-1);
			else if (score[0][2] < score[1][2])
				gp.endGame(1);
			else
				gp.endGame(0);
				
		}
		congDiem = 0;
		getPoint = false;
		gp.inputManager.run = false; // dung chay
		gp.inputManager.chon = false;
		gp.inputManager.mayChon = !gp.inputManager.mayChon;
		for (int j = 0; j < 2; j++) {
			ktraConDa[j] = 0;
			for (int i = 0; i < 5; i++) {
				if (rectBoard[j][i][2] == 0)
					ktraConDa[j]++;
			}
			if (ktraConDa[j] == 5) {
				if (score[j][2] < 5) {
					if (j == 1)
						gp.endGame(-1);
					else
						gp.endGame(1);
				}
				score[j][2] -= 5;
				for (int i = 0; i < 5; i++) {
					rectBoard[j][i][2] = 1;
				}
			}
		}
		gp.beforeGame();
		if (gp.inputManager.mayChon) {
			if (de) {
				gp.inputManager.luotMay();
				gp.isRunning = true;
			} else {
				gp.inputManager.resetBoard();
				gp.isRunning = true;
			}
		} else
			gp.stopRunHand();
	}

	private void ktraHetDa(int o) {
		int i = gp.inputManager.runX / 111;
		if (o + i >= 0 && o + i < 5) {
			// Nếu ô kế tiếp còn đá:
			if (rectBoard[gp.inputManager.checkBoard][o + i][2] > 0) {
				if (!getPoint) {
					gp.inputManager.oDaChon = o + i;
					gp.inputManager.run = false;
					gp.isRunning = true;
				} else {
					stopHand();
				}
			}
			// Nếu ô kế tiếp ko còn đá
			else if (rectBoard[gp.inputManager.checkBoard][o + i][2] == 0) {
				if (o + 2 * i >= 0 && o + 2 * i < 5) {
					// nếu ô áp kế khong con da
					if (rectBoard[gp.inputManager.checkBoard][o + 2 * i][2] == 0) {
						if (getPoint)
							stopHand();
						return;
					} else {
						gp.inputManager.oDaChon = o + i;
						getPoint = true;
					}
				} else if (o + 2 * i == 5) {
					if (ovalBoard[1][2] == 0) {// nếu ô áp kế khong con da
						if (getPoint)
							stopHand();
						return;
					} else {// nếu ô áp kế con da va la o quan 2
						gp.inputManager.oDaChon = o + i;
						getPoint = true;
					}
				} else if (o + 2 * i == -1) {
					if (ovalBoard[0][2] == 0) {// nếu ô áp kế khong con da
						if (getPoint)
							stopHand();
						return;
					} else {// nếu ô áp kế con da va la o quan 1
						gp.inputManager.oDaChon = o + i;
						getPoint = true;
					}
				}
			}
		} else {
			if (getPoint && (o == -1 || o == 5)) {
				int j, run = 0;
				if (gp.inputManager.checkBoard == 0) {
					j = 1;
				} else
					j = 0;
				if (o == 5) {
					run = -1;
				} else if (o == -1) {
					run = 1;
				}
				if (rectBoard[j][o + run][2] > 0)
					stopHand();
				else {
					if (rectBoard[j][o + run * 2][2] == 0)
						stopHand();
					else {
						gp.inputManager.runX *= -1;
						toaDoY = toaDoY + gp.inputManager.runY;
						gp.inputManager.runY *= -1;
						if (gp.inputManager.checkBoard == 0) {
							gp.inputManager.checkBoard = 1;
						} else
							gp.inputManager.checkBoard = 0;
						gp.inputManager.oDaChon = o + run;
						getPoint(o + run);
					}
				}
			} else if (getPoint)
				stopHand();
		}
	}

	private void getPoint(int o) {
		copyImage();
		Graphics g = background_paint.getGraphics();
		if (layDiemX != 0) {
			daX = daX + layDiemX;
			daY = daY + layDiemY;
			if ((daY >= 510) || (daY < 140)) {
				layDiemX = 0;
				layDiemY = 0;
				int i;
				if (gp.inputManager.mayChon)
					i = 0;
				else
					i = 1;
				score[i][2] += congDiem;
				ktraHetDa(o);
			} else {
				setBoard(g);
				g.drawImage(big, daX, daY, 30, 30, null);
				g.drawImage(punch, toaDoX, toaDoY, null);
				g.dispose();
				gp.repaint();
				return;
			}
		} else {
			gp.inputManager.oDaChon = gp.inputManager.oDaChon + gp.inputManager.runX / 111;
			toaDoX = toaDoX + gp.inputManager.runX;
			setBoard(g);
			g.drawImage(drop, toaDoX - 30, toaDoY - 40, null);
			g.drawImage(hand, toaDoX - 10, toaDoY - 15, null);
			g.dispose();
			gp.repaint();
			getPoint = true;
			// đem đá về ô điểm:
			gp.inputManager.run = false;
			gp.isRunning = true;
			daX = toaDoX + gp.inputManager.runX + 40;
			daY = toaDoY + 40;
			int a = 5;
			layDiemX = (550 - daX) / a;
			if (!gp.inputManager.mayChon)
				layDiemY = (505 - daY) / a;
			else
				layDiemY = (153 - daY) / a;
		}
	}
}
