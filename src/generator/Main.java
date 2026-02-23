package generator;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public final static int ANZAHL_CREATORS = 1;
    public final static int ANZAHL_PRINTER = 1;
    public static void main(String[] args) {
        SudokuVerwaltung verwaltung = new SudokuVerwaltung();

        List<Thread> threads = new ArrayList<>();

        List<SudokuCreator> creators = new ArrayList<>();
        for(int i = 0; i < ANZAHL_CREATORS; i++) {
            SudokuCreator creator = new SudokuCreator(verwaltung);
            creators.add(creator);
            threads.add(new Thread(creator));
        }
        List<SudokuPrinter> printer = new ArrayList<>();
        for(int i = 0; i < ANZAHL_PRINTER; i++) {
            SudokuPrinter print = new SudokuPrinter(verwaltung);
            printer.add(print);
            threads.add(new Thread(print));
        }

        for(Thread thread : threads) {
            thread.start();
        }

        try {
            Thread.sleep(500);

        } catch (InterruptedException e) {
        }

        creators.forEach(SudokuCreator::stopRunning);
        try {
            Thread.sleep(500);

        } catch (InterruptedException e) {
        }

        printer.forEach(SudokuPrinter::stopPrint);

        for(Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Fertig");

    }
}

