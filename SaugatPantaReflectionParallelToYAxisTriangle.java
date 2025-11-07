import java.awt.*;
import java.util.Scanner;
import javax.swing.*;

public class SaugatPantaReflectionParallelToYAxisTriangle extends JPanel {
    private double[][] original, reflected;

    public SaugatPantaReflectionParallelToYAxisTriangle(double[][] original) {
        this.original = original;
        this.reflected = new double[3][2];

        // Reflect each point (negate x-coordinate only)
        for (int i = 0; i < 3; i++) {
            reflected[i][0] = -original[i][0]; // Reflect X
            reflected[i][1] = original[i][1];  // Y remains same
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int originX = getWidth() / 2;
        int originY = getHeight() / 2;
        int scale = 40;

        // Convert coordinates
        int[] xOriginal = new int[3];
        int[] yOriginal = new int[3];
        int[] xReflected = new int[3];
        int[] yReflected = new int[3];

        for (int i = 0; i < 3; i++) {
            xOriginal[i] = originX + (int)(original[i][0] * scale);
            yOriginal[i] = originY - (int)(original[i][1] * scale);

            xReflected[i] = originX + (int)(reflected[i][0] * scale);
            yReflected[i] = originY - (int)(reflected[i][1] * scale);
        }

        // Draw axes
        g.setColor(Color.LIGHT_GRAY);
        g.drawLine(0, originY, getWidth(), originY);  // X-axis
        g.drawLine(originX, 0, originX, getHeight()); // Y-axis

        // Draw original triangle
        g.setColor(Color.BLUE);
        g.fillPolygon(xOriginal, yOriginal, 3);
        for (int i = 0; i < 3; i++) {
            g.drawString("A" + (i + 1), xOriginal[i], yOriginal[i]);
        }

        // Draw reflected triangle
        g.setColor(Color.RED);
        g.fillPolygon(xReflected, yReflected, 3);
        for (int i = 0; i < 3; i++) {
            g.drawString("A" + (i + 1) + "'", xReflected[i], yReflected[i]);
        }

        // Optional: connect corresponding points
        g.setColor(Color.MAGENTA);
        for (int i = 0; i < 3; i++) {
            g.drawLine(xOriginal[i], yOriginal[i], xReflected[i], yReflected[i]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] triangle = new double[3][2];

        System.out.println("Enter coordinates for triangle points (x y):");
        for (int i = 0; i < 3; i++) {
            System.out.print("Point A" + (i + 1) + ": ");
            triangle[i][0] = sc.nextDouble();
            triangle[i][1] = sc.nextDouble();
        }
        sc.close();

        JFrame frame = new JFrame("Saugat Panta 2D Triangle Reflection Parallel to Y-Axis");
        frame.add(new SaugatPantaReflectionParallelToYAxisTriangle(triangle));
        frame.setSize(700, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

