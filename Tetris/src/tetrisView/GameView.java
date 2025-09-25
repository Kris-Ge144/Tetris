package tetrisView;

import java.awt.Graphics;

import javax.swing.JPanel;

import tetrisModel.BlockModel;
import tetrisModel.Board;

public class GameView extends JPanel{
	
	private final int TILE_SIZE = 30;
	private final int ROWS = 20;
	private final int COLS = 10;
	private Board board;
	private BlockModel current;
	
	public GameView(Board board, BlockModel current) {
		this.board = board;
		this.current = current;
	}
	
	public void setCurrent(BlockModel current) {
		this.current = current;
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);

		for (int r = 0; r < board.getRows(); r++) {
			for (int c = 0; c < board.getCols(); c++) {
				if (board.getCell(r, c) != 0) {
				g.fillRect(c * TILE_SIZE, r * TILE_SIZE, TILE_SIZE, TILE_SIZE);
			} else {
				g.drawRect(c * TILE_SIZE, r * TILE_SIZE, TILE_SIZE, TILE_SIZE);
			}
		}
	}
	
	if (current != null) {
		for (int r = 0; r < current.shape.length; r++) {
			for (int c = 0; c < current.shape[r].length; c++) {
				if (current.shape[r][c] != 0) {
					g.fillRect((current.x + c) * TILE_SIZE,
								(current.y + r) * TILE_SIZE,
								 TILE_SIZE, TILE_SIZE);
				}
			}
		}
	}
		
	}

		
}
