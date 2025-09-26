package tetrisController;


import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.Timer;

import tetrisModel.BlockModel;
import tetrisModel.Board;
import tetrisModel.ScoreManager;
import tetrisView.GameView;

public class GameLoop {

	private Board board;
	private BlockModel current;
	private Timer timer;
	private GameView view;
	
	
	public GameLoop() {
		board = new Board(20, 10);
		current = BlockModel.random();
		view = new GameView(board, current);
	
		ScoreManager.resetScore();
		view.setFocusable(true);
		view.requestFocusInWindow();
		view.addKeyListener(new KeyAdapter() {
		    
			@Override
		    public void keyPressed(KeyEvent e) {
		        switch (e.getKeyCode()) {
		            case KeyEvent.VK_LEFT:
		                if (board.canMoveLeft(current)) {
		                    current.x--;
		                }
		                break;
		            case KeyEvent.VK_RIGHT:
		                if (board.canMoveRight(current)) {
		                    current.x++;
		                }
		                break;
		            case KeyEvent.VK_UP:
		                // Versuch, gedrehten Block zu platzieren
		                current.rotate();
		                if (!board.canPlace(current, current.x, current.y)) {
		                    // Rotation rückgängig machen, wenn nicht passt
		                    // (3x drehen ist 1x zurück)
		                    current.rotate();
		                    current.rotate();
		                    current.rotate();
		                }
		                break;
		            case KeyEvent.VK_DOWN:
		                update(); // schneller fallen lassen
		                break;
		        }
		        view.repaint();
		    }
		});
		
		timer = new Timer(500, e -> update());
		timer.start();
	}
	
	private void update() {
		if (!board.canMoveDown(current)) {
			board.merge(current);
			
			int cleared = board.clearFullRows();
				if (cleared > 0) {
					ScoreManager.addScore(cleared * 100);
				}
			
			current = BlockModel.random();
			view.setCurrent(current);
			
			if (!board.canSpawn(current)) {
				timer.stop();
				System.out.println("Game Over");
				ScoreManager.saveOnExit();
			}
			view.repaint();
		} else {
			current.moveDown();
			view.repaint();
		}
		view.repaint();
	}
	
	public GameView getView() {
		return view;
	}
		
}

