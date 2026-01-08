package o_an_quan;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.JPanel;

import main_frame.MainFrame;

public class GamePanel_OAnQuan extends JPanel implements Runnable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	Thread thread;
	boolean isRunning = false, threadRunning = false, huongDan = false, soundOn = true, end = false;
	InputManager inputManager;
	public DataLoader dl;
	int a = 0;
	int b = 1;
	boolean mayClick = false;
	private MouseControl mouseControl;

	public GamePanel_OAnQuan() {
		dl = new DataLoader(this);
		inputManager = new InputManager();
		mouseControl = new MouseControl(this);
		this.addMouseListener(mouseControl);
	}

	@Override
	public void paint(Graphics g) {
		super.paint(g);
		g.drawImage(dl.background_paint, 0, 0, MainFrame.SCREEN_WIDTH, MainFrame.SCREEN_HEIGHT, this);
		if (MainFrame.soundOn)
			g.drawImage(dl.on, 920, 520, null);
		else
			g.drawImage(dl.off, 920, 520, null);
		g.dispose();

	}
	
	private void startRunHand() {
		if (thread == null) {
			threadRunning = true;
			thread = new Thread(this);
			thread.start();
		} else {
			threadRunning = true;
			synchronized (thread) {
				try {
					thread.notify();
				} catch (Exception e) {
				}
			}
		}
	}

	void stopRunHand() {
		threadRunning = false;
		synchronized (thread) {
			try {
				thread.wait();
			} catch (InterruptedException e) {
			}
		}
		// cho chay lai sau khi wait: notify
	}

	@Override
	public void run() {

		// Frame per second
		long FPS = 5;

		// Thoi gian game (update + render) + thoi gian nghi
		long period = 1000 * 1000000 / FPS;

		long beginTime;
		long sleepTime;

		beginTime = System.nanoTime();
		while (threadRunning) {
			update();
			long deltaTime = System.nanoTime() - beginTime;
			sleepTime = period - deltaTime;

			try {
				if (sleepTime > 0)
					Thread.sleep(sleepTime / 1000000);
				else
					Thread.sleep(period / 2000000);
			} catch (InterruptedException e) {
			}

			beginTime = System.nanoTime();
		}
	}

	private void update() {
		if (inputManager.run) {
			dl.handRun();
		} else {
			dl.chonO(inputManager.oDaChon, a, inputManager.checkBoard);
			a++;
			if (a == 2) {
				a = 0;
				if (isRunning) {
					inputManager.run = true;
					isRunning = false;
				} else {
					stopRunHand();
				}
			}
		}
	}

	void resetGame() {
		boolean de = dl.de;
		inputManager = new InputManager();
		dl = new DataLoader(this);
		dl.de = de;
		for (int j = 0; j < 2; j++) {
			for (int i = 0; i < 5; i++) {
				DataLoader.rectBoard[j][i][2] = 5;
			}
			dl.bigStone[j] = true;
			dl.ktraConDa[j] = 0;
			DataLoader.ovalBoard[j][2] = 10;
			DataLoader.score[j][2] = 0;
		}
		threadRunning = false;
		thread = null;
		isRunning = false;
		a = 0;
		b = 1;
	}

	void processClick(int x, int y) {
		inputManager.processMousePressed(x, y);
		if (inputManager.chon) {
			if (!inputManager.mayChon)
				startRunHand();
		} else {
			if (dl.soDaNam>0) {
				DataLoader.rectBoard[inputManager.checkBoard][inputManager.oDaChon][2] = dl.soDaNam;
				dl.soDaNam=0;
			}
			beforeGame();
		}
	}

	public void beforeGame() {
		dl.copyImage();
		dl.setBoard(dl.background_paint.getGraphics());
		repaint();
	}

	void endGame(int b) {
		end = true;
		dl.copyImage();
		Graphics g = dl.background_paint.getGraphics();
		g.setFont(new Font("Times New Roman", Font.BOLD, 100));
		g.setColor(new Color(20, 220, 134));
		g.fillRoundRect(400, 100, 400, 400, 30, 30);
		g.setColor(Color.DARK_GRAY);
		if (b==-1)
			g.drawString("Thua", 480, 250);
		else if (b==1)
			g.drawString("Thắng", 460, 250);
		else
			g.drawString("Hòa", 500, 250);

		g.setFont(new Font("Times New Roman", Font.BOLD, 50));
		g.drawString("Score: " + DataLoader.score[1][2]+"/"+DataLoader.score[0][2], 470, 330);
		g.setColor(Color.white);
		g.drawString("Tiếp tục", 510, 410);
		inputManager.mayChon = false;
		this.repaint();
		g.dispose();
		threadRunning = true;
		stopRunHand();
	}

}
