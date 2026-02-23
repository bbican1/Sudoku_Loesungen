package generator;


import java.util.Random;

public class SudokuCreator implements Runnable{
    private boolean stopped = false;
    private SudokuVerwaltung verwaltung;

    public SudokuCreator(SudokuVerwaltung verwaltung) {
        this.verwaltung = verwaltung;
    }

    @Override
    public void run() {
        while(!stopped) {
            int[][] loesung = SudokuGenerator.generate(false);
            int[][] raetsel = createRaetselFromLoesung(loesung);
            try {
                verwaltung.putSudoku(new SudokuSpiel(loesung, raetsel));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void stopRunning() {
        this.stopped = true;
        verwaltung.clear();
    }

    private int[][] createRaetselFromLoesung(int[][] loesung) {
        int[][] raetsel = new int[loesung.length][loesung.length];
        for(int i = 0; i < loesung.length; i++) {
            System.arraycopy(loesung[i], 0, raetsel[i], 0, loesung[0].length);
        }
        Random random = new Random();
        int toRemove = (loesung.length * loesung[0].length)/3;
        while (toRemove > 0) {
            raetsel[random.nextInt(0,raetsel.length-1)][random.nextInt(0,raetsel.length-1)] = 0;
            toRemove--;
        }
        return raetsel;
    }
}
