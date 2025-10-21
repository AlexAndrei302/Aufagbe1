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
