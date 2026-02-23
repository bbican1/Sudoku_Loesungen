package generator;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class SudokuVerwaltung {
    private BlockingQueue<SudokuSpiel> queue = new ArrayBlockingQueue<>(20);

    public void putSudoku(SudokuSpiel sudoku) {
        try {
            queue.put(sudoku);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public SudokuSpiel takeSudoku() {
        try {
            return queue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void clear() {
        queue.poll();
    }
}
