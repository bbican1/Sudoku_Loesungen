package generator;

import java.util.ArrayList;
import java.util.List;

public class SudokuVerwaltung {
    public static final int capacity = 20;
    public static final int lwmk = 5;
    public static final int hwmk = 15;
    private List<SudokuSpiel> queue = new ArrayList<>(capacity);


    public synchronized void putSudoku(SudokuSpiel sudoku) throws InterruptedException {
        System.out.println(queue.size());
        if(queue.size() >= capacity) {
            while(queue.size() >= hwmk) wait();
        }
        queue.addLast(sudoku);
        notifyAll();
    }

    public synchronized SudokuSpiel takeSudoku() throws InterruptedException {
        System.out.println(queue.size());
        if(queue.isEmpty()) {
            while (queue.size() <= lwmk) wait();
        }
        notifyAll();
        return queue.removeFirst();
    }

    public synchronized void clear() {
        queue.clear();
        notifyAll();
    }

    public int getFillStatus() {
        return queue.size();
    }
}
