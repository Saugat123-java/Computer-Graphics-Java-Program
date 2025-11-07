import java.awt.*;
import java.util.Scanner;
import javax.swing.*;

public class SaugatPantaTriangleReflectionThroughLine extends JPanel {
    private double[][] original, reflected;
    private double slope, intercept;

    public SaugatPantaTriangleReflectionThroughLine(double[][] original, double slope, double intercept) {
        this.original = original;
        this.slope = slope;
        this.intercept = intercept;
        this.reflected = new double[3][2];

        // Apply reflection formula for each vertex
        for (int i = 0; i < 3; i++) {
            double x = original[i][0];
            double y = original[i][1];

            double d = (x + slope * (y - intercept)) / (1 + slope * slope);
            reflected[i][0] = 2 * d - x;
            reflected[i][1] = 2 * d * slope - y + 2 * intercept;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int originX = getWidth() / 2;
        int originY = getHeight() / 2;
        int scale = 40;

        // Draw axes
        g.setColor(Color.LIGHT_GRAY);
        g.drawLine(0, originY, getWidth(), originY);  // X-axis
        g.drawLine(originX, 0, originX, getHeight()); // Y-axis

        // Draw line y = mx + c
        g.setColor(Color.BLACK);
        for (int px = -getWidth() / 2; px < getWidth() / 2; px++) {
            int screenX1 = originX + px;
            int screenY1 = originY - (int)((slope * (px / (double)scale) + intercept) * scale);
            int screenX2 = originX + px + 1;
            int screenY2 = originY - (int)((slope * ((px + 1) / (double)scale) + intercept) * scale);
            g.drawLine(screenX1, screenY1, screenX2, screenY2);
        }

        // Prepare screen coordinates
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

        // Connect corresponding points
        g.setColor(Color.MAGENTA);
        for (int i = 0; i < 3; i++) {
            g.drawLine(xOriginal[i], yOriginal[i], xReflected[i], yReflected[i]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] triangle = new double[3][2];

        System.out.println("Enter coordinates of the triangle:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter x and y for A" + (i + 1) + ": ");
            triangle[i][0] = sc.nextDouble();
            triangle[i][1] = sc.nextDouble();
        }

        System.out.print("Enter slope (m) of the line y = mx + c: ");
        double m = sc.nextDouble();
        System.out.print("Enter intercept (c) of the line y = mx + c: ");
        double c = sc.nextDouble();
        sc.close();

        JFrame frame = new JFrame("Saugat Panta Triangle Reflection Through Line y = mx + c");
        frame.add(new SaugatPantaTriangleReflectionThroughLine(triangle, m, c));
        frame.setSize(800, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
