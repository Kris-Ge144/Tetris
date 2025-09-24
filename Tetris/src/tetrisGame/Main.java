package tetrisGame;

import javax.swing.JFrame;

import tetrisController.GameLoop;


public class Main {

	public static void main(String[] args) {
		
		JFrame frame = new JFrame("Tetris");
		GameLoop game = new GameLoop();
		frame.add(game.getView());
		frame.setSize(320, 640);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	}

}
