package tetrisModel;

public class BlockModel {
	
	public int[][] shape;
	public int x, y;
	
	public BlockModel(int[][] shape) {
		this.shape = shape;
		this.x = 3; //Startposition
		this.y = 0;
	}
	
	public void rotate() {
		int rows = shape.length;
		int cols = shape[0].length;
		int[][] rotated = new int [cols][rows];
			for (int r = 0; r < rows; r++) {
				for (int c = 0; c < cols; c++) {
					rotated[c][rows - 1 - r] = shape[r][c];
				}
			}
			shape = rotated;
	}
	
	public static BlockModel random() {
		return new BlockModel(new int[][] {{1, 1, 1, 1}});
	}
	
	public void moveDown() {
		y++;
	}
}
