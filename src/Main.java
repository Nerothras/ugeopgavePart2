public class Main {
    public static void main(String[] args) {
        PaintJob livingRoom = new PaintJob("Stue");

        // Tilføj overflader
        livingRoom.addSurface(new Rectangle(5, 3)); // væg 1
        livingRoom.addSurface(new Rectangle(4, 3)); // væg 2
        livingRoom.addSurface(new Rectangle(5, 4)); // loft

        // Tilføj fradrag
        livingRoom.addDeduction(new Rectangle(1, 2)); // dør
        livingRoom.addDeduction(new Circle(0.5));     // rundt vindue

        // Print oversigt
        livingRoom.printSummary();
    }
}