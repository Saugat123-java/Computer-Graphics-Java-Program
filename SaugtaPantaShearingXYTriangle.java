import java.awt.*;
import java.util.Scanner;
import javax.swing.*;

public class SaugtaPantaShearingXYTriangle extends JPanel {
    private double[][] original = new double[3][2];
    private double[][] sheared = new double[3][2];
    private double shx, shy;

    public SaugtaPantaShearingXYTriangle(double[][] points, double shx, double shy) {
        this.shx = shx;
        this.shy = shy;
        for (int i = 0; i < 3; i++) {
            original[i][0] = points[i][0];
            original[i][1] = points[i][1];
            // Apply XY-direction shearing
            sheared[i][0] = points[i][0] + shx * points[i][1]; // x' = x + shx * y
            sheared[i][1] = points[i][1] + shy * points[i][0]; // y' = y + shy * x
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int originX = getWidth() / 2;
        int originY = getHeight() / 2;
        int scale = 40;

        // Draw coordinate axes
        g.setColor(Color.LIGHT_GRAY);
        g.drawLine(0, originY, getWidth(), originY);
        g.drawLine(originX, 0, originX, getHeight());

        // Draw original triangle (blue)
        g.setColor(Color.BLUE);
        for (int i = 0; i < 3; i++) {
            int x1 = originX + (int)(original[i][0] * scale);
            int y1 = originY - (int)(original[i][1] * scale);
            int x2 = originX + (int)(original[(i + 1) % 3][0] * scale);
            int y2 = originY - (int)(original[(i + 1) % 3][1] * scale);
            g.drawLine(x1, y1, x2, y2);
        }

        // Draw sheared triangle (red)
        g.setColor(Color.RED);
        for (int i = 0; i < 3; i++) {
            int x1 = originX + (int)(sheared[i][0] * scale);
            int y1 = originY - (int)(sheared[i][1] * scale);
            int x2 = originX + (int)(sheared[(i + 1) % 3][0] * scale);
            int y2 = originY - (int)(sheared[(i + 1) % 3][1] * scale);
            g.drawLine(x1, y1, x2, y2);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] points = new double[3][2];

        System.out.println("Enter coordinates of the triangle:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter x" + (i + 1) + ": ");
            points[i][0] = sc.nextDouble();
            System.out.print("Enter y" + (i + 1) + ": ");
            points[i][1] = sc.nextDouble();
        }

        System.out.print("Enter shear factor in X-direction (shx): ");
        double shx = sc.nextDouble();

        System.out.print("Enter shear factor in Y-direction (shy): ");
        double shy = sc.nextDouble();
        sc.close();

        JFrame frame = new JFrame("Saugta Panta - Triangle Shearing in XY-Direction");
        frame.add(new SaugtaPantaShearingXYTriangle(points, shx, shy));
        frame.setSize(800, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
