package o_an_quan;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import main_frame.MainFrame;

public class MouseControl implements MouseListener{
	private GamePanel_OAnQuan gp;
	public MouseControl(GamePanel_OAnQuan gp) {
		this.gp = gp;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		int y = e.getY();
		int x = e.getX();
		if (gp.dl.start && new Rectangle(860, 20, 100, 40).contains(x, y)) {//menu
			if (gp.threadRunning) {
				gp.stopRunHand();
			}
			gp.resetGame();
			gp.dl.loadBackgroundImage();
			gp.dl.copyImage();
			gp.dl.startImage();
			gp.repaint();
			gp.end = false;
			return;
		}
		if (gp.end) {
			if (new Rectangle(510, 370, 180, 50).contains(x, y)) {//continue
				gp.resetGame();
				gp.dl.start = true;
				gp.dl.loadBackgroundImage();
				gp.beforeGame();
				gp.end = false;
			}
		} else {
			if (new Rectangle(920, 520, 48, 48).contains(x, y) && !gp.huongDan) {//sound
				if (MainFrame.soundOn) {
					MainFrame.music.stopMusic();
					MainFrame.soundOn = false;

				} else {
					MainFrame.music.batDau();
					MainFrame.soundOn = true;
				}
				if (!gp.dl.start) {
					gp.dl.copyImage();
					gp.dl.startImage();
					gp.repaint();
				} else {
					if (!gp.threadRunning) {
						if (gp.dl.soDaNam>0) DataLoader.rectBoard[gp.inputManager.checkBoard][gp.inputManager.oDaChon][2] = gp.dl.soDaNam;
						gp.beforeGame();
					}
				}
			} else {
				if (gp.threadRunning) {//block mouseEvent
					return;
				}
				if (!gp.dl.start) {
					if (gp.huongDan) {//thoát trang hướng dẫn
						gp.dl.copyImage();
						gp.dl.startImage();
						gp.repaint();
						gp.huongDan = false;
					} else {
						if (new Rectangle(680, 45, 170, 50).contains(x, y)) {//bắt đầu
							gp.dl.start = true;
							gp.dl.loadBackgroundImage();
							gp.beforeGame();
						} else if (new Rectangle(680, 125, 245, 60).contains(x, y)) {
							gp.dl.copyImage();
							Graphics g = gp.dl.background_paint.getGraphics();
							g.setColor(Color.black);
							g.drawImage(gp.dl.khung, 125, 40, null);
							gp.repaint();
							g.dispose();
							gp.huongDan = true;
						}
						else if (new Rectangle(850, 250, 70, 50).contains(x, y)) {
							gp.dl.de = true;
							gp.dl.copyImage();
							gp.dl.startImage();
							gp.repaint();
						}
						else if (new Rectangle(850, 310, 70, 50).contains(x, y)) {
							gp.dl.de = false;
							gp.dl.copyImage();
							gp.dl.startImage();
							gp.repaint();
						}
						else if (new Rectangle(20, 20, 48, 48).contains(x, y)) {
							gp.setVisible(false);
							MainFrame.panelMenu.setVisible(true);
						}
					}
				} else {
					gp.processClick(x, y);
				}
			}
		}
//		gp.dl.xuLyChuot(x, y);		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	

}
