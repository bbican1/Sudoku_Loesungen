package generator;

import java.util.Arrays;

public class SudokuSpiel {
    private final int[][] loesung;

    private final int[][] raetsel;

    public SudokuSpiel(int[][] loesung, int[][] raetsel) {
        this.loesung = loesung;
        this.raetsel = raetsel;
    }

    public int[][] getLoesung() {
        return loesung;
    }

    public int[][] getRaetsel() {
        return raetsel;
    }

    public void print() {
        StringBuilder sb = new StringBuilder("Rätsel\n");
        for(int[] row : raetsel) {
            Arrays.stream(row).forEach(i -> sb.append(i != 0 ? i : " ").append(" "));
            sb.append("\n");
        }
        sb.append("Lösung\n");
        for(int[] row : loesung) {
            Arrays.stream(row).forEach(i -> sb.append(i).append(" "));
            sb.append("\n");
        }
        System.out.println(sb);

    }
}
