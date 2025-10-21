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
// 3) Methode: rundet Noten nach Uni-Regeln
public int[] roundGrades(int[] grades) {
    int[] result = new int[grades.length];   // neues Array für Ergebnisse

    for (int i = 0; i < grades.length; i++) {
        int g = grades[i];                   // aktuelle Note holen

        if (g < 38) {                        // Regel: keine Rundung unter 38
            result[i] = g;
        } else {
            int next = ((g / 5) + 1) * 5;     // nächstes Vielfaches von 5
            if (next - g < 3) {               // wenn Unterschied < 3
                g = next;                     // dann aufrunden
            }
            result[i] = g;                    // Note (gerundet oder nicht) speichern
        }
    }

    return result;                            // fertiges Array zurückgeben
}

