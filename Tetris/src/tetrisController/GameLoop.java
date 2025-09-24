package tetrisController;



import javax.swing.Timer;

import tetrisModel.BlockModel;
import tetrisModel.Board;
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
		
		timer = new Timer(500, e -> update());
		timer.start();
	}
	
	private void update() {
		if (!board.canMoveDown(current)) {
			board.merge(current);
			board.clearFullRows();
			
			current = BlockModel.random();
			
			if (!board.canSpawn(current)) {
				timer.stop();
				System.out.println("Game Over");
			}
		} else {
			current.moveDown();
		}
		
		view.repaint();
	}
	
	public GameView getView() {
		return view;
	}

}
