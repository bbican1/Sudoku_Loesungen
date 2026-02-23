package generator;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class SudokuVerwaltung {
    public static final int capacity = 20;
    public static final int lwmk = 5;
    public static final int hwmk = 15;
    private List<SudokuSpiel> queue = new ArrayList<>(capacity);
    private final Lock lock = new ReentrantLock();
    private final Condition conditionLwmk = lock.newCondition();
    private final Condition conditionHwmk = lock.newCondition();

    public void putSudoku(SudokuSpiel sudoku) throws InterruptedException {
        lock.lock();
        System.out.println(queue.size());

        try {
            if(queue.size() >= capacity) {
                while (queue.size() >= hwmk) conditionHwmk.await();
            }
            queue.addLast(sudoku);
            conditionLwmk.signalAll();
        } finally {
            lock.unlock();
        }

    }

    public SudokuSpiel takeSudoku() throws InterruptedException {
        lock.lock();
        System.out.println(queue.size());

        try {
            if(queue.isEmpty()) {
                while (queue.size() <= lwmk) conditionLwmk.await();
            }
            conditionHwmk.signalAll();
            return queue.removeFirst();
        } finally {
            lock.unlock();
        }

    }

    public void clear() {
        lock.lock();
        try {
            queue.clear();
            conditionHwmk.signalAll();
        } finally {
            lock.unlock();
        }

    }

    public int getFillStatus() {
        return queue.size();
    }
}
