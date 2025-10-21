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

void main() {
}

