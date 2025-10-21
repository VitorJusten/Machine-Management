package main;

import javax.swing.SwingUtilities;

import view.HomeView;

public class Main {

	public static void main(String args[]) {
		SwingUtilities.invokeLater(() -> {
			HomeView home = new HomeView();
			home.setVisible(true);
		});
	}

}
