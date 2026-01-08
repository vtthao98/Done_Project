package co_ganh;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JPanel;

import main_frame.MainFrame;

public class GamePanel_CoGanh extends JPanel {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public static final int soCo = 16;
	public DataLoader dl;
	private MouseControl mc;
	public boolean start;

	public GamePanel_CoGanh() {
		dl = new DataLoader(this);
		mc = new MouseControl(this);
		this.addMouseListener(mc);
	}

	@Override
	public void paint(Graphics g) {
		super.paint(g);
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
		g2.drawImage(dl.background_paint, 0, 0, 1000, 600, this);
		if (start) {
			g2.drawImage(dl.board_paint, 50, 0, this);
		} else {
			if (dl.huongDan) {
				g2.setColor(Color.white);
				g2.drawImage(dl.hdImg, 100, 30, 800, 540, this);
				g2.drawImage(dl.right, 810, 490, 50, 50, this);
				g2.drawImage(dl.left, 750, 490, 50, 50, this);
			}
		}
		if (!dl.huongDan) {
			if (MainFrame.soundOn)
				g2.drawImage(dl.on, 940, 520, this);
			else
				g2.drawImage(dl.off, 940, 520, null);
		}
		g2.dispose();
		g.dispose();
	}
	void resetGame() {
		this.dl = new DataLoader(this);
	}
}
