package a06.e2;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class LogicsImpl implements Logics {

    private final int size;
    private final Map<Position, Integer> board = new HashMap<>();

    public LogicsImpl(int size) {
        this.size = size;
        final Random random = new Random();
        for (int i=0; i<size; i++){
            for (int j=0; j<size; j++){
                board.put(new Position(i, j), random.nextInt(1, 3));
            }
        }
    }

    @Override
    public Map<Position, Integer> getValues() {
        return Map.copyOf(board);
    }

    @Override
    public boolean fire() {
        for (int i = 0; i < size; i++) {
            boolean updatedColumn = false;
            for (int j = size - 1; j >= 0 && !updatedColumn; j--) {
                if (board.get(new Position(i, j)) != 0 && board.get(new Position(i, j)).equals(board.get(new Position(i, j - 1)))) {
                    collapse(new Position(i, j));
                    updatedColumn = true;
                }
            }
        }
        for (int i = 0; i < size; i++) {
            for (int j = size - 1; j >= 0; j--) {
                if (board.get(new Position(i, j)) != 0 && board.get(new Position(i, j)).equals(board.get(new Position(i, j - 1)))) {
                    return true;
                }
            }
        }
        return false;
    }

    private void collapse(final Position pos) {
        board.put(pos, board.get(pos) + board.get(new Position(pos.x(), pos.y() - 1)));
        for (int i = pos.y() - 1; i >= 0; i--) {
            board.put(new Position(pos.x(), i), board.getOrDefault(new Position(pos.x(), i - 1), 0));
        } 
    }

}
