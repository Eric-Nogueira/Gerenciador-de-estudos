package view;

import java.awt.EventQueue;

public class Launcher {
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainScreen screen = new MainScreen();
					screen.show();
				}
				catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
}
