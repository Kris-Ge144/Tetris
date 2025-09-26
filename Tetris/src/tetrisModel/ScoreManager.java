package tetrisModel;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ScoreManager {
		
	private static int score = 0;
	private static int highscore = 0;
	private static final String FILE_NAME = "highscore.txt";
	
	static {
		loadHighscore();
	}
	
	public static void resetScore() {
		score = 0;
	}
	
	public static void addScore(int points) {
		score += points;
		if (score > highscore) {
			highscore = score;
			saveHighscore();
		}
	}
	
	public static int getScore() {
		return score;
	}
	
	public static int getHighscore() {
		return highscore;
	}
	
	public static void saveOnExit() {
		saveHighscore();
	}

	private static void saveHighscore() {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))){
			writer.write(String.valueOf(highscore));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	private static void loadHighscore() {
		File file = new File(FILE_NAME);
		if (file.exists()) {
			try (BufferedReader reader = new BufferedReader(new FileReader(file))){
				String line = reader.readLine();
				if (line != null) {
					highscore = Integer.parseInt(line);
				}
			}catch (IOException | NumberFormatException e) {
				e.printStackTrace();
			}
		}
		
	}
	
}
