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
            SudokuSpiel sudoku = verwaltung.takeSudoku();
            if(sudoku.getLoesung() != null) sudoku.print();
        }
    }

    public void stopPrint() {
        this.stopped = true;
        verwaltung.putSudoku(new SudokuSpiel(null, null));
    }
}
