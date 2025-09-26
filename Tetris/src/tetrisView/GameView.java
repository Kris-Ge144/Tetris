package tetrisView;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.AbstractAction;
import java.awt.event.ActionEvent;

import tetrisModel.BlockModel;
import tetrisModel.Board;
import tetrisModel.ScoreManager;

public class GameView extends JPanel {

    private final int TILE_SIZE = 30;
    private Board board;
    private BlockModel current;

    public GameView(Board board, BlockModel current) {
        this.board = board;
        this.current = current;

        setFocusable(true);
        setupControls();
    }

    public void setCurrent(BlockModel current) {
        this.current = current;
    }

    private void setupControls() {
        // Links bewegen
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("LEFT"), "moveLeft");
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("A"), "moveLeft");
        getActionMap().put("moveLeft", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (board.canMoveLeft(current)) {
                    current.x--;
                    repaint();
                }
            }
        });

        // Rechts bewegen
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("RIGHT"), "moveRight");
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("D"), "moveRight");
        getActionMap().put("moveRight", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (board.canMoveRight(current)) {
                    current.x++;
                    repaint();
                }
            }
        });

        // Drehen
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("UP"), "rotate");
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("W"), "rotate");
        getActionMap().put("rotate", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                current.rotate();
                if (!board.canPlace(current, current.x, current.y)) {
                    // Rotation rückgängig
                    current.rotate();
                    current.rotate();
                    current.rotate();
                }
                repaint();
            }
        });

        // Schneller nach unten
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("DOWN"), "moveDown");
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("S"), "moveDown");
        getActionMap().put("moveDown", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                current.y++;
                repaint();
            }
        });
        
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("SPACE"), "hardDrop");
        getActionMap().put("hardDrop", new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				while (board.canMoveDown(current)) {
					current.y++;
				}
				
			}
		
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.BLACK);
        g.drawString("Score: " + ScoreManager.getScore(), 10, 20);
        g.drawString("Highscore: " + ScoreManager.getHighscore(), 150, 20);

        // Spielfeld zeichnen
        for (int r = 0; r < board.getRows(); r++) {
            for (int c = 0; c < board.getCols(); c++) {
                if (board.getCell(r, c) != 0) {
                    g.fillRect(c * TILE_SIZE, r * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                } else {
                    g.drawRect(c * TILE_SIZE, r * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                }
            }
        }

        // Aktuellen Block zeichnen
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
