import java.util.ArrayList;

public class PaintJob {
    private String name;
    private ArrayList<Shapes> surfaces;
    private ArrayList<Shapes> deductions;

    public PaintJob(String name) {
        this.name = name;
        surfaces = new ArrayList<>();
        deductions = new ArrayList<>();
    }

    public void addSurface(Shapes s) {
        surfaces.add(s);
    }

    public void addDeduction(Shapes s) {
        deductions.add(s);
    }

    public double getTotalSurface() {
        double total = 0;
        for (Shapes s : surfaces) {
            total += s.getArea();
        }
        return total;
    }

    public double getTotalDeductions() {
        double total = 0;
        for (Shapes s : deductions) {
            total += s.getArea();
        }
        return total;
    }

    public double getPaintableArea() {
        return getTotalSurface() - getTotalDeductions();
    }

    public void printSummary() {
        System.out.println("Paint job for room: " + name);
        System.out.println("Surfaces to paint:");
        for (Shapes s : surfaces) {
            System.out.println(" - " + s + ", Area: " + getTwoDecimals(s.getArea()) + " m²");
        }
        System.out.println("Deductions (not to paint):");
        for (Shapes s : deductions) {
            System.out.println(" - " + s + ", Area: " + getTwoDecimals(s.getArea()) + " m²");
        }
        System.out.println("Total paintable area: " + getTwoDecimals(getPaintableArea()) + " m²");
    }

    private String getTwoDecimals(double value) {
        return String.format("%.2f", value);
    }
}