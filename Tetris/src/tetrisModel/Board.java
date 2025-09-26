package tetrisModel;

import tetrisView.GameView;

public class Board {

    private int rows;
    private int cols;
    private int[][] grid;

    public Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.grid = new int[rows][cols];
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }
    public int getCell(int r, int c) { return grid[r][c]; }

    // Prüfen, ob Block an Position (x, y) passen würde
    public boolean canPlace(BlockModel block, int newX, int newY) {
        for (int r = 0; r < block.shape.length; r++) {
            for (int c = 0; c < block.shape[r].length; c++) {
                if (block.shape[r][c] != 0) {
                    int boardX = newX + c;
                    int boardY = newY + r;

                    // Spielfeldgrenzen prüfen
                    if (boardX < 0 || boardX >= cols || boardY >= rows) {
                        return false;
                    }
                    // Kollision mit bereits belegten Feldern
                    if (boardY >= 0 && grid[boardY][boardX] != 0) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public boolean canMoveDown(BlockModel block) {
        return canPlace(block, block.x, block.y + 1);
    }

    public boolean canMoveLeft(BlockModel block) {
        return canPlace(block, block.x - 1, block.y);
    }

    public boolean canMoveRight(BlockModel block) {
        return canPlace(block, block.x + 1, block.y);
    }

    public void merge(BlockModel block) {
        for (int r = 0; r < block.shape.length; r++) {
            for (int c = 0; c < block.shape[r].length; c++) {
                if (block.shape[r][c] != 0) {
                    grid[block.y + r][block.x + c] = 1;
                }
            }
        }
    }

    public int clearFullRows() {
    	int cleared = 0;
    	
        for (int r = rows - 1; r >= 0; r--) {
            boolean full = true;
            
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 0) {
                    full = false;
                    break;
                }
            }
            
            if (full) {
            	cleared++;
            	
                // Zeile entfernen und alles nach unten schieben
                for (int row = r; row > 0; row--) {
                    grid[row] = grid[row - 1].clone();
                }
                grid[0] = new int[cols];
                r++; // gleiche Zeile nochmal prüfen
            }
        }
        return cleared;
    }

    public boolean canSpawn(BlockModel block) {
        return canPlace(block, block.x, block.y);
    }
}
