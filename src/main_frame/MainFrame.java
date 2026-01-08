package main_frame;

import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import co_ganh.GamePanel_CoGanh;
import o_an_quan.GamePanel_OAnQuan;

public class MainFrame {
	public static final int SCREEN_WIDTH = 1000;
	public static final int SCREEN_HEIGHT = 600;

	public GamePanel_OAnQuan panelOAnQuan;
	private GamePanel_CoGanh gamePanelCoGanh;
	public JLabel label;
	public static JPanel panelMenu;
	private MenuController mc = new MenuController(this);
	Image imgOAnQuan, imgCoGanh;
	public JButton oAnQuan, coGanh;
	public static boolean soundOn = true;
	public static GameSound music = new GameSound();
	public MainFrame() {
		init();
	}
	
	public void init() {
		JFrame mainFrame = new JFrame();
		mainFrame.setSize(SCREEN_WIDTH+15, SCREEN_HEIGHT+37);
		JLabel bgr = new JLabel();
		BufferedImage background;
		try {
			background = ImageIO.read(getClass().getResourceAsStream("main.jpg"));
			if (background!=null) {
				bgr.setIcon(new ImageIcon(background));
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		mainFrame.setContentPane(bgr);
		mainFrame.getContentPane().setLayout(null);

        // Thay đổi biểu tượng TitleBar
		URL urlIcon = getClass().getResource("icon.png");
		Image iconImage = Toolkit.getDefaultToolkit().getImage(urlIcon);
		mainFrame.setIconImage(iconImage);
		
		//add panel Menu
		panelMenu = menu();
		mainFrame.getContentPane().add(panelMenu);
		
		//add O An Quan
		panelOAnQuan = oAnQuan();	
		mainFrame.getContentPane().add(panelOAnQuan);
		panelOAnQuan.setVisible(false);
		
		//add Co Ganh
		gamePanelCoGanh = coGanh();	
		mainFrame.getContentPane().add(gamePanelCoGanh);
		gamePanelCoGanh.setVisible(false);
		
		mainFrame.setTitle("Trò chơi dân gian");
		mainFrame.setLocationRelativeTo(null);
		mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		mainFrame.setResizable(false);
		mainFrame.setVisible(true);	
	}
	
	private GamePanel_CoGanh coGanh() {		
		GamePanel_CoGanh gamePanelCoGanh = new GamePanel_CoGanh();
		gamePanelCoGanh.setBounds(0, 0, 1000, 600);
		gamePanelCoGanh.setBackground(null);	
		return gamePanelCoGanh;
	}
	
	private GamePanel_OAnQuan oAnQuan() {
		GamePanel_OAnQuan gamePanelOAnQuan = new GamePanel_OAnQuan();
		gamePanelOAnQuan.setBounds(0, 0, 1000, 600);
		gamePanelOAnQuan.setBackground(null);
		return gamePanelOAnQuan;
	}
	
	private JPanel menu() {
		JPanel menu = new JPanel();
		menu.setBackground(null);
		menu.setLayout(new GridLayout(1,2,0,0));
		menu.setBounds(200,100,SCREEN_WIDTH-400,SCREEN_HEIGHT-200);
		
		oAnQuan = new JButton();
		oAnQuan.setFont(new Font("Times New Roman", Font.BOLD, 70));
		oAnQuan.addActionListener(mc);
		getImage();
		if (imgOAnQuan!=null) {
			oAnQuan.setIcon(new ImageIcon(imgOAnQuan));
		}
		coGanh = new JButton();
		coGanh.setFont(new Font("Times New Roman", Font.BOLD, 70));
		coGanh.addActionListener(mc);
		if (imgCoGanh!=null) {
			coGanh.setIcon(new ImageIcon(imgCoGanh));
		}
		menu.add(coGanh);
		menu.add(oAnQuan);
		return menu;
	}
	
	void choiOAnQuan() {
		panelOAnQuan.repaint();
		panelMenu.setVisible(false);
		panelOAnQuan.setVisible(true);
	}
	
	void choiCoGanh() {
		gamePanelCoGanh.repaint();
		panelMenu.setVisible(false);
		gamePanelCoGanh.setVisible(true);
	}
	
	private void getImage() {
		BufferedImage img;
		try {
			img = ImageIO.read(getClass().getResourceAsStream("oaq1.jpg"));
			imgOAnQuan = img.getScaledInstance(300, 400, Image.SCALE_SMOOTH);
			img = ImageIO.read(getClass().getResourceAsStream("cg1.jpg"));
			imgCoGanh = img.getScaledInstance(300, 400, Image.SCALE_SMOOTH);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void main(String args[]) {
		new MainFrame();
	}
}
