package co_ganh;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import main_frame.MainFrame;

public class DataLoader {
	public BufferedImage background_paint, board_paint, on, off, hdImg, left, right;
	public BufferedImage[] hd = new BufferedImage[3];
	private BufferedImage back, boardImg, background, backgr;
	GamePanel_CoGanh gp;
	public boolean chonBlue = true, chon, check, chuMo, moCo, checkOMo, checkOBiMo, huongDan ;
	// chuMo: ktra xem o da chon co the mo co hay ko, neu mo dc thi chuMo = true,
	// ngc lai false
	// moCo: ktra xem da bam mo co hay chưa, neu bam roi thì true, ngc lai false

	public int oDaChon, end = 0, oBatBuoc = -1, trangHD = 0;
	ArrayList<Integer> quanDo = new ArrayList<Integer>();
	ArrayList<Integer> quanXanh = new ArrayList<Integer>();
	ArrayList<Integer> listMo = new ArrayList<Integer>();
	ArrayList<Integer> listBiMo = new ArrayList<Integer>();

	public int[][][] board = { { { 35, 35, -1 }, { 160, 35, -1 }, { 285, 35, -1 }, { 410, 35, -1 }, { 535, 35, -1 } },
			{ { 35, 160, -1 }, { 160, 160, 0 }, { 285, 160, 0 }, { 410, 160, 0 }, { 535, 160, -1 } },
			{ { 35, 285, 1 }, { 160, 285, 0 }, { 285, 285, 0 }, { 410, 285, 0 }, { 535, 285, -1 } },
			{ { 35, 410, 1 }, { 160, 410, 0 }, { 285, 410, 0 }, { 410, 410, 0 }, { 535, 410, 1 } },
			{ { 35, 535, 1 }, { 160, 535, 1 }, { 285, 535, 1 }, { 410, 535, 1 }, { 535, 535, 1 } }, };

	public DataLoader(GamePanel_CoGanh gp) {
		this.gp = gp;
		loadImage();
		if (!gp.start) {
			menu();
		} else {
			khoiTao();
			veLai();
		}
		// veLai();
		// khoiTao();
	}

	private void loadImage() {
		try {

			back = ImageIO.read(getClass().getResourceAsStream("back.png"));
			background = ImageIO.read(getClass().getResourceAsStream("br_coganh.jpg"));
			boardImg = ImageIO.read(getClass().getResourceAsStream("board.jpg"));
			backgr = ImageIO.read(getClass().getResourceAsStream("bgr_cg2.png"));
			on = ImageIO.read(getClass().getResourceAsStream("on.png"));
			off = ImageIO.read(getClass().getResourceAsStream("off.png"));
			hd[0] = ImageIO.read(getClass().getResourceAsStream("hd1.jpg"));
			hd[1] = ImageIO.read(getClass().getResourceAsStream("hd2.jpg"));
			hd[2] = ImageIO.read(getClass().getResourceAsStream("hd3.jpg"));
			left = ImageIO.read(getClass().getResourceAsStream("left.png"));
			right = ImageIO.read(getClass().getResourceAsStream("right.png"));
		} catch (IOException e) {
		}
	}

	void khoiTao() {
		for (int i = 0; i < 5; i++) {
			quanDo.add(i);
			quanXanh.add(40 + i);
		}
		for (int i = 0; i < 5; i += 4) {
			quanDo.add(10 + i);
			quanXanh.add(30 + i);
		}
		quanDo.add(24);
		quanXanh.add(20);
	}

	public void menu() {
		background_paint = copyImage(backgr);
		Graphics g = background_paint.createGraphics();
		if (!huongDan) {
			g.setColor(Color.red);
			g.setFont(new Font("Times New Roman", Font.BOLD, 50));
			g.drawString("Bắt đầu", 40, 70);
			g.drawString("Hướng dẫn", 40, 140);
			g.drawImage(back, 10, 540, null);
		}
		g.dispose();
	}

	BufferedImage copyImage(BufferedImage img) {
		BufferedImage board_paint = new BufferedImage(img.getWidth(), img.getHeight(), img.getType());
		Graphics g = board_paint.createGraphics();
		g.drawImage(img, 0, 0, null);
		g.dispose();
		return board_paint;
	}

	private void setBackgr() {
		Graphics g = background_paint.createGraphics();
		g.setColor(Color.BLACK);
		g.setFont(new Font("Times New Roman", Font.BOLD, 40));
		g.drawString("Menu", 960, 50);
		g.setColor(new Color(147, 112, 219));
		g.fillRoundRect(730, 20, 130, 50, 30, 30);
		g.fillRoundRect(730, 520, 130, 50, 30, 30);
		g.setColor(Color.WHITE);
		g.setFont(new Font("Times New Roman", Font.BOLD, 40));
		g.drawString(quanDo.size()+"", 755, 58);
		g.drawString(quanXanh.size()+"", 755, 558);
		g.setColor(Color.yellow);
		if (!chonBlue)
		g.fillOval(810, 30, 30, 30);
		else 
			g.fillOval(810, 530, 30, 30);
		if (chuMo) {
			if (!moCo)
				g.setColor(Color.BLACK);
			else
				g.setColor(Color.pink);
			g.drawString("Mở", 780, 300);
		}
		g.dispose();
	}

	private void veLai() {
		background_paint = copyImage(background);
		setBackgr();
		board_paint = copyImage(boardImg);
		setBoard();
		gp.repaint();
	}

	void setBoard() {
		Graphics g = board_paint.createGraphics();
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 5; j++) {
				if (board[i][j][2] != 0) {
					if (board[i][j][2] == -1)
						g.setColor(Color.red);
					else if (board[i][j][2] == 1)
						g.setColor(Color.blue);
					else if (board[i][j][2] == 2)
						g.setColor(Color.CYAN);
					else if (board[i][j][2] == -2)
						g.setColor(Color.yellow);
					else if (board[i][j][2] == 3)
						g.setColor(Color.white);
					else if (board[i][j][2] == 4)
						g.setColor(Color.black);
					g.fillOval(board[i][j][0], board[i][j][1], 30, 30);
				}
			}
		}
		if (end != 0) {
			g.setColor(new Color(147, 112, 219));
			g.fillRoundRect(130, 150, 340, 250, 45, 45);
			g.setFont(new Font("Times New Roman", Font.BOLD, 60));
			g.setColor(Color.yellow);
			g.drawString("Tiếp tục", 192, 350);
			g.setColor(Color.white);
			if (end == 1) {
				g.drawString("Xanh thắng", 150, 250);
			} else if (end == -1) {
				g.drawString("Đỏ thắng", 180, 250);
			}
		}
		g.dispose();
	}

	void xuLyChuot(int x, int y) {
		if (!huongDan && new Rectangle(940, 520, 50, 50).contains(x, y)) {
			MainFrame.soundOn = !MainFrame.soundOn;
			if (!MainFrame.soundOn)
				MainFrame.music.stopMusic();
			else MainFrame.music.batDau();
			gp.repaint();
		} else {
			if (gp.start) {
				if (new Rectangle(890, 15, 100, 40).contains(x, y)) { // bấm menu
					gp.start = false;
					gp.resetGame();
					gp.repaint();
				}
				if (end == 0) {
					if (chuMo && new Rectangle(720, 265, 60, 40).contains(x, y)) { // bấm chữ mở
						if (!moCo) {
							moCo = true;
							setMoCo();
						} else {
							moCo = false;
							int i = oDaChon / 10;
							int j = oDaChon % 10;
							if (chonBlue)
								board[i][j][2] = 1;
							else
								board[i][j][2] = -1;
							chonO(i, j, true);
						}
					} else {
						int j = (x - 85) / 125;
						int i = (y - 35) / 125;
						if (i < 5 && j < 5) {
							Ellipse2D elip = new Ellipse2D.Float(board[i][j][0], board[i][j][1], 30, 30);
							if (elip.contains(x - 50, y)) { // bấm chọn quân
								if (!moCo)
									chonO(i, j, true);
								else
									chonOSauKhiMoCo(i, j, board[i][j][2]);
							}
						}
					}
				} else {
					if (new Rectangle(242, 300, 216, 60).contains(x, y)) {// nếu kết thúc ván và bấm tiếp tục
						gp.resetGame();
					}
				}
			} else {
				if (!huongDan) { // nếu chưa mở bản hướng dẫn
					if (new Rectangle(40, 90, 240, 50).contains(x, y)) { // nếu bấm mở hướng dẫn
						hdImg = copyImage(hd[0]);
						huongDan = true;
						menu();
						gp.repaint();
					} else if (new Rectangle(40, 20, 240, 50).contains(x, y)) {// nếu bấm bắt đầu
						gp.start = true;
						khoiTao();
						veLai();
					} else if (new Rectangle(10, 540, 50, 50).contains(x, y)) {// nếu bấm nút back
						gp.setVisible(false);
						MainFrame.panelMenu.setVisible(true);
					}
				}else { // nếu mở hướng dẫn rồi
						if (new Rectangle(810, 490, 50, 50).contains(x, y)) {
							if (trangHD < 2)
								trangHD++;
						} else if (new Rectangle(750, 490, 50, 50).contains(x, y)) {
							if (trangHD > 0)
								trangHD--;
						} else {
							huongDan = false;
							menu();
						}
						hdImg = copyImage(hd[trangHD]);
						gp.repaint();
					}
				}
			}
		}

	private void setMoCo() {
		int i = oDaChon / 10;
		int j = oDaChon % 10;
		for (int a = -1; a < 2; a++) {
			if (i + a < 0 || i + a > 4)
				continue;
			for (int b = -1; b < 2; b++) {
				if (j + b < 0 || j + b > 4 || (a == 0 && b == 0))
					continue;
				if ((i + j) % 2 != 0 && a != 0 && b != 0)
					continue;
				if (board[i + a][j + b][2] == 3 && !listMo.contains(Integer.valueOf((i + a) * 10 + j + b))) {
					board[i + a][j + b][2] = 0;
				}
			}
		}
		veLai();
	}

	void chonO(int i, int j, boolean veLai) {
		int o = board[i][j][2];
		if (!moCo) {
			if ((chonBlue && o == 1) || (!chonBlue && o == -1)) {// chon binh thuong
				if (!chon) { // neu chua chon
					chon = true;
					oDaChon = i * 10 + j;
					// đánh dấu ô đã chọn:
					if (chonBlue)
						board[i][j][2] = 2;
					else
						board[i][j][2] = -2;
					for (int a = -1; a < 2; a++) {
						if (!ktra(i + a))
							continue;
						for (int b = -1; b < 2; b++) {
							if (!ktra(j + b) || (a == 0 && b == 0))
								continue;
							if ((i + j) % 2 != 0 && a != 0 && b != 0)
								continue;
							if (board[i + a][j + b][2] == 0) {
								board[i + a][j + b][2] = 3; // tô trắng những ô có thể đi
								mo(i + a, j + b); // ktra xem có thể mở hay ko
							}
						}
					}
				} else { // neu da chon
					int oCu_i = oDaChon / 10;
					int oCu_j = oDaChon % 10;
					for (int a = -1; a < 2; a++) {
						if (!ktra(oCu_i + a))
							continue;
						for (int b = -1; b < 2; b++) {
							if (!ktra(oCu_j + b))
								continue;
							if (board[oCu_i + a][oCu_j + b][2] == 3)
								board[oCu_i + a][oCu_j + b][2] = 0; // bỏ những ô trắng có thể đi đã đánh dấu
							if (a == 0 && b == 0) {
								// bỏ đánh dấu ô đã chọn:
							}
							if (chonBlue)
								board[oCu_i][oCu_j][2] = 1;
							else
								board[oCu_i][oCu_j][2] = -1;
						}
					}
					chon = false;
					if (chuMo) { // nếu ô đã chọn có thể mở mà đổi qua ô khác thì reset lại ô mở
						listBiMo.clear();
						listMo.clear();
						chuMo = false;
					}
					// chọn lại sau khi đã bỏ đánh dấu ô cũ:
					chonO(i, j, true);
					return;
				}
			}
		}
		if (o == 3) {
			int oCu_i = oDaChon / 10;
			int oCu_j = oDaChon % 10;
			check = false;
			for (int a = -1; a < 2; a++) {
				if (!ktra(oCu_i + a))
					continue;
				for (int b = -1; b < 2; b++) {
					if (!ktra(oCu_j + b))
						continue;
					if (board[oCu_i + a][oCu_j + b][2] == 3 || (a == 0 && b == 0))
						board[oCu_i + a][oCu_j + b][2] = 0; // bỏ những ô trắng có thể đi đã đánh dấu
				}
			}
			// đặt quân lên vị trí đã chọn, đồng thời xóa vị trí ô cũ và thêm vị trí ô mới
			// vào danh sách:
			if (chonBlue) {
				board[i][j][2] = 1;
				quanXanh.remove(Integer.valueOf(oDaChon));
				quanXanh.add(i * 10 + j);
			} else {
				board[i][j][2] = -1;
				quanDo.remove(Integer.valueOf(oDaChon));
				quanDo.add(i * 10 + j);
			}
			// ktra xem nước vừa đi có gánh hay ko:
			ktraGanh(i, j, board[i][j][2]);
			// ktra xem nước vừa đi có vây hay ko:
			vayQuan(board[i][j][2]);
			chon = false;
			chonBlue = !chonBlue;
			// ktra đã kết thúc ván cờ chưa:
			if (quanDo.size() == 0)
				end = 1;
			else if (quanDo.size() == 16)
				end = -1;
			if (!moCo && veLai)
				chuMo = false;
			if (!chuMo) { // nếu ô đã chọn có thể mở mà ko mở thì reset lại list
				listBiMo.clear();
				listMo.clear();
			}
		}
		if (veLai)
			veLai();
	}

	private void chonOSauKhiMoCo(int i, int j, int o) {
		if (o == 3) {
			if (chuMo) {// neu di quan ngay sau khi bam mở cờ
				oBatBuoc = oDaChon;
				chonO(i, j, false);
				listMo.clear(); // xóa những ô mở còn lại
				while (listBiMo.size() > 0) {
					int a = listBiMo.removeFirst();
					if ((chonBlue && board[a / 10][a % 10][2] == 1) || (!chonBlue && board[a / 10][a % 10][2] == -1))
						board[a / 10][a % 10][2] = 4;
					while (listBiMo.contains(Integer.valueOf(a))) {
						listBiMo.remove(listBiMo.indexOf(Integer.valueOf(a)));
					}
					chuMo = false; // xóa chữ mở sau khi đi
				}
			} else { // nếu bên bị mở đi quân
				int oCu_i = oDaChon / 10;
				int oCu_j = oDaChon % 10;
				check = false;
				for (int a = -1; a < 2; a++) {
					if (!ktra(i + a))
						continue;
					for (int b = -1; b < 2; b++) {
						if (!ktra(j + b))
							continue;
						if (board[i + a][j + b][2] == 4 || (a == 0 && b == 0))
							// đổi những ô đen lại thành màu ban đầu
							if (chonBlue)
								board[i + a][j + b][2] = 1;
							else
								board[i + a][j + b][2] = -1;
					}
				}
				board[oCu_i][oCu_j][2] = 0;
				// đặt quân lên vị trí đã chọn, đồng thời xóa vị trí ô cũ và thêm vị trí ô mới
				// vào danh sách:
				if (chonBlue) {
					board[i][j][2] = 1;
					quanXanh.remove(Integer.valueOf(oDaChon));
					quanXanh.add(i * 10 + j);
				} else {
					board[i][j][2] = -1;
					quanDo.remove(Integer.valueOf(oDaChon));
					quanDo.add(i * 10 + j);
				}
				// ktra xem nước vừa đi có gánh hay ko:
				ktraGanh(i, j, board[i][j][2]);
				// ktra xem nước vừa đi có vây hay ko:
				vayQuan(board[i][j][2]);
				chon = false;
				chonBlue = !chonBlue;
				// ktra đã kết thúc ván cờ chưa:
				if (quanDo.size() == 0)
					end = 1;
				else if (quanDo.size() == 16)
					end = -1;
				moCo = false;
			}
		} else if (o == 4) { // chọn ô bị mở
			if (!chon) { // neu chua chon
				chon = true;
				oDaChon = i * 10 + j;
				// đánh dấu ô đã chọn:
				if (chonBlue)
					board[i][j][2] = 2;
				else
					board[i][j][2] = -2;
				board[oBatBuoc / 10][oBatBuoc % 10][2] = 3;
			} else { // neu da chon
				chon = false;
				int oCu_i = oDaChon / 10;
				int oCu_j = oDaChon % 10;
				board[oCu_i][oCu_j][2] = 4;
				chonOSauKhiMoCo(i, j, board[i][j][2]);
			}
		}
		veLai();
	}

	private void anQuan(int i1, int j1, int o, int i2, int j2) {
		board[i1][j1][2] = o;
		board[i2][j2][2] = o;
		if (o > 0) {
			quanDo.remove(Integer.valueOf(i1 * 10 + j1));
			quanDo.remove(Integer.valueOf(i2 * 10 + j2));
			quanXanh.add(i1 * 10 + j1);
			quanXanh.add(i2 * 10 + j2);
		} else {
			quanDo.add(i1 * 10 + j1);
			quanDo.add(i2 * 10 + j2);
			quanXanh.remove(Integer.valueOf(i1 * 10 + j1));
			quanXanh.remove(Integer.valueOf(i2 * 10 + j2));
		}
	}

	void ktraGanh(int i, int j, int o) {
		if (ktra(j + 1) && ktra(j - 1)) { // nếu ko sát trái hoặc sát phải
			// ktra gánh theo chiều ngang
			if (board[i][j + 1][2] == -o && board[i][j - 1][2] == -o) {
				if (checkOMo) {
					chuMo = true;
					check = true;
				} else if (checkOBiMo) {
					if (listBiMo.getLast() == i * 10 + j + 1 || listBiMo.getLast() == i * 10 + j - 1) {
						checkOBiMo = false;
						return;
					}
				} else {
					anQuan(i, j + 1, o, i, j - 1);
				}
			}
			if ((i + j) % 2 == 0 && ktra(i + 1) && ktra(i - 1)) // nếu ô có đường chéo thì ktra đường chéo
				for (int b = -1; b < 2; b += 2)
					if (board[i + 1][j + b][2] == -o && board[i - 1][j - b][2] == -o) {
						if (checkOMo) {
							chuMo = true;
							check = true;
						} else if (checkOBiMo) {
							if (listBiMo.getLast() == (i + 1) * 10 + j + b
									|| listBiMo.getLast() == (i - 1) * 10 + j - b) {
								checkOBiMo = false;
								return;
							}
						} else {
							anQuan(i + 1, j + b, o, i - 1, j - b);
						}
					}
		}
		// ktra gánh theo chiều dọc
		if (ktra(i + 1) && ktra(i - 1)) {
			if (board[i + 1][j][2] == -o && board[i - 1][j][2] == -o) {
				if (checkOMo) {
					chuMo = true;
					check = true;
				} else if (checkOBiMo) {
					if (listBiMo.getLast() == (i + 1) * 10 + j || listBiMo.getLast() == (i - 1) * 10 + j) {
						checkOBiMo = false;
						return;
					}
				} else {
					anQuan(i + 1, j, o, i - 1, j);
				}
			}
		}
	}

	@SuppressWarnings("unchecked")
	void vayQuan(int o) {
		ArrayList<Integer> vay = new ArrayList<Integer>();
		if (o > 0)
			vay = (ArrayList<Integer>) quanDo.clone();
		else
			vay = (ArrayList<Integer>) quanXanh.clone();
		loop: while (vay.size() > 0) {
			ArrayList<Integer> oKe = new ArrayList<Integer>();
			oKe.add(vay.get(0));
//				vay.remove(vay.get(0));
			int t = 0;
			while (t != oKe.size()) {
				int s = oKe.get(t);
				int i = s / 10;
				int j = s % 10;
				for (int a = -1; a < 2; a++) {
					if (i + a < 0 || i + a > 4)
						continue;
					for (int b = -1; b < 2; b++) {
						if (j + b < 0 || j + b > 4 || (a == 0 && b == 0))
							continue;
						if ((i + j) % 2 != 0 && a != 0 && b != 0)
							continue;
						if (board[i + a][j + b][2] == -o) {
							if (!oKe.contains(Integer.valueOf((i + a) * 10 + j + b))) {
								oKe.add((i + a) * 10 + j + b);

							}
						}
						if (board[i + a][j + b][2] == 0) {
							for (int h = 0; h < oKe.size(); h++) {
								vay.remove(oKe.get(h));
							}
							oKe.clear();
							continue loop;
						}
					}
				}
				t++;
				if (t == oKe.size()) {
					for (int z = 0; z < t; z++) {
						board[oKe.get(z) / 10][oKe.get(z) % 10][2] = o;
						vay.remove(oKe.get(z));
						if (o > 0) {
							quanDo.remove(oKe.get(z));
							quanXanh.add(oKe.get(z));
						} else {
							quanXanh.remove(oKe.get(z));
							quanDo.add(oKe.get(z));
						}
					}
				}
			}
		}
	}

	private void mo(int oDiDen_i, int oDiDen_j) {
		int o;
		check = false;
		if (chonBlue)
			o = 1;
		else
			o = -1;
		int i = oDaChon / 10;
		int j = oDaChon % 10;
		for (int a = -1; a < 2; a++) {
			if (!ktra(i + a))
				continue;
			for (int b = -1; b < 2; b++) {
				if (!ktra(j + b) || (a == 0 && b == 0))
					continue;
				if ((i + j) % 2 != 0 && a != 0 && b != 0)
					continue;
				int oBiMo_i = i + a;
				int oBiMo_j = j + b;
				if (board[oBiMo_i][oBiMo_j][2] == -o) { // ktra tồn tại ô bị mở ko
					listBiMo.add(oBiMo_i * 10 + oBiMo_j);
					// ktra o bị mở có bị gánh mất ko
					checkOBiMo = true;
					ktraGanh(oDiDen_i, oDiDen_j, o);
					if (!checkOBiMo) { // bị gánh mất
						listBiMo.removeLast();
						continue;
					} else {
						check = true;
					}
					checkOBiMo = false;
				}
				if (check && listBiMo.size() > 0) {
					check = false;
					// ktra ô đi đên có phải là 1 trong 2 ô gánh ko
					if (ktra(2 * i - oDiDen_i) && ktra(2 * j - oDiDen_j)
							&& board[2 * i - oDiDen_i][2 * j - oDiDen_j][2] == o) {
						chuMo = true;
						check = true;
					} else { // ktra có mở dc cho 2 ô khác ko
						checkOMo = true;
						ktraGanh(i, j, -o);
						checkOMo = false;
					}
					if (!listMo.contains(Integer.valueOf(oDiDen_i * 10 + oDiDen_j)) && check) { // neu mo dc
						listMo.add(oDiDen_i * 10 + oDiDen_j);
					} else if (!check) {// neu ko mo dc
						listBiMo.removeLast();
					}
					if (!chuMo) {
						listBiMo.clear();
						listMo.clear();
					}
					check = false;
				}
			}
		}
	}

	private boolean ktra(int a) {
		if (a >= 0 && a < 5)
			return true;
		else
			return false;
	}
}
