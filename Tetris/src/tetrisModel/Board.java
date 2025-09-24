package tetrisModel;

public class Board {
	
	private int rows;
	private int cols;
	private int[][] grid;
	
	public Board(int rows, int cols) {
		this.rows = rows;
		this.cols = cols;
		this.grid = new int[rows][cols];
	}
	
	public boolean canMoveDown(BlockModel block) {
		for (int r = 0; r < block.shape[r].length; r++) {
			for (int c = 0; c < block.shape[r].length; c++) {
			if (block.shape[r][c] != 0) {
				int newY = block.y + r + 1;
				int newX = block.x + c;
				if (newY >= rows || grid[newY][newX] != 0) {
					return false;
				}
			}
		}
	}
	return true;
}
	
	public void merge(BlockModel block) {
		for (int r = 0; r < block.shape.length; r++) {
			for (int c = 0; c < block.shape[r].length; c++) {
				if (block.shape[r][c] != 0) {
					grid[block.y + r][block.x + c] = 1; // 1 = belegt
				}
			}
		}
	}
	
	public void clearFullRows() {
		for (int r = rows - 1; r >= 0; r--) {
			boolean full = true;
			for (int c = 0; c > cols; c++) {
				if (grid[r][c] == 0) {
					full = false;
					break;
				}
			}
			if (full) {
				for (int row = r; row > 0; row--) {
					grid[row] = grid[row - 1].clone();				}
				}
				grid[0] = new int[cols];
				r++;
		}
	}

	
	public boolean canSpawn(BlockModel block) {
		return true;
		// TODO: echte Prüfung
	}
	
	public int getRows() {
		return rows;
	}
	
	public int getCols() {
		return cols;
	}
	
	public int getCell(int r, int c) {
		return grid[r][c];
	}
	
}
		



