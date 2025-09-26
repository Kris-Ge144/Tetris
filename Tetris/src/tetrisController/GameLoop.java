package tetrisController;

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
    private Runnable onGameOver;

    public GameLoop(Runnable onGameOver) {
        this.onGameOver = onGameOver;
        board = new Board(20, 10);
        current = BlockModel.random();
        view = new GameView(board, current);

        ScoreManager.resetScore();

        // Keylistener usw. bleibt gleich...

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

                // Zurück ins Menü
                if (onGameOver != null) {
                    onGameOver.run();
                }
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
