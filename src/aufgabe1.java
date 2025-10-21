

public class aufgabe1 {

    // 1) Methode: zeigt alle Noten unter 40
    public void printInsufficient(int[] grades) {
        System.out.print("Ungenuegend: ");

        for (int g : grades) {
            if (g < 40) {
                System.out.print(g + " ");
            }
        }

        System.out.println();
    }

    // 2) Methode: berechnet den Durchschnitt der Noten
    public double averageGrade(int[] grades) {
        int sum = 0;

        for (int g : grades) {
            sum += g;
        }

        double avg = (double) sum / grades.length;
        return Math.round(avg * 100.0) / 100.0;
    }

    // 3) Methode: rundet Noten nach Uni-Regeln
    public int[] roundGrades(int[] grades) {
        int[] result = new int[grades.length];

        for (int i = 0; i < grades.length; i++) {
            int g = grades[i];

            if (g < 38) {
                result[i] = g;
            } else {
                int next = ((g / 5) + 1) * 5;
                if (next - g < 3) {
                    g = next;
                }
                result[i] = g;
            }
        }

        return result;
    }

    // 4) Methode: findet die höchste abgerundete Note
    public int maxRoundedGrade(int[] grades) {
        int[] rounded = roundGrades(grades);
        int max = rounded[0];

        for (int r : rounded) {
            if (r > max) {
                max = r;
            }
        }

        return max;
    }

    public static void main(String[] args) {
        aufgabe1 a1 = new aufgabe1();

        int[] grades = {29, 37, 38, 41, 84, 67};

        System.out.println("---- Aufgabe 1 ----");

        // 1) ungenügende Noten
        a1.printInsufficient(grades);

        // 2) Durchschnitt
        System.out.println("Durchschnitt: " + a1.averageGrade(grades));

        // 3) gerundete Noten
        int[] rounded = a1.roundGrades(grades);
        System.out.print("Gerundet: ");
        for (int r : rounded) {
            System.out.print(r + " ");
        }
        System.out.println();

        // 4) höchste gerundete Note
        System.out.println("Max gerundet: " + a1.maxRoundedGrade(grades));
    }
}
