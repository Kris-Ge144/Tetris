package tetrisView;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JPanel;

public class MainMenu extends JPanel{
	public MainMenu(Runnable startGame) {
		setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(10, 10, 10, 10);
		
		JButton startButton = new JButton("Spiel starten");
		JButton exitButton = new JButton("Beeneden");
		
		startButton.addActionListener(e -> startGame.run());
		exitButton.addActionListener(e -> System.exit(0));
		
		add(startButton, gbc);
		gbc.gridy = 1;
		add(exitButton, gbc);
	}

}
