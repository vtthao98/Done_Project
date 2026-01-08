package main_frame;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuController implements ActionListener{
	MainFrame mf;
	
	public MenuController(MainFrame mf) {
		this.mf = mf;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource().equals(mf.oAnQuan)) {
			mf.choiOAnQuan();
		}
		else if (e.getSource().equals(mf.coGanh)) {
			mf.choiCoGanh();
		}
	}

}
