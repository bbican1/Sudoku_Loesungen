package generator;

public class SudokuPrinter implements Runnable{
    private boolean stopped = false;
    private SudokuVerwaltung verwaltung;

    public SudokuPrinter(SudokuVerwaltung verwaltung) {
        this.verwaltung = verwaltung;
    }


    @Override
    public void run() {
        while(!stopped) {
            SudokuSpiel sudoku = null;
            try {
                sudoku = verwaltung.takeSudoku();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if(sudoku.getLoesung() != null) sudoku.print();
        }
    }

    public void stopPrint() {
        this.stopped = true;
        while (verwaltung.getFillStatus() <= SudokuVerwaltung.lwmk) {
            try {
                verwaltung.putSudoku(new SudokuSpiel(null, null));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
