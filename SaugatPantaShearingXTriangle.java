import java.awt.*;
import java.util.Scanner;
import javax.swing.*;

public class SaugatPantaShearingXTriangle extends JPanel {
    private double[][] original = new double[3][2];
    private double[][] sheared = new double[3][2];
    private double shx;

    public SaugatPantaShearingXTriangle(double[][] points, double shx) {
        this.shx = shx;

        // Store original and calculate sheared coordinates
        for (int i = 0; i < 3; i++) {
            original[i][0] = points[i][0];
            original[i][1] = points[i][1];
            sheared[i][0] = points[i][0] + shx * points[i][1]; // x' = x + shx*y
            sheared[i][1] = points[i][1];                      // y' = y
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
        g.drawLine(0, originY, getWidth(), originY); // X-axis
        g.drawLine(originX, 0, originX, getHeight()); // Y-axis

        // Draw original triangle
        g.setColor(Color.BLUE);
        int[] origX = new int[3];
        int[] origY = new int[3];
        for (int i = 0; i < 3; i++) {
            origX[i] = originX + (int) (original[i][0] * scale);
            origY[i] = originY - (int) (original[i][1] * scale);
        }
        g.drawPolygon(origX, origY, 3);
        g.fillPolygon(origX, origY, 3);

        // Draw sheared triangle
        g.setColor(Color.RED);
        int[] shearX = new int[3];
        int[] shearY = new int[3];
        for (int i = 0; i < 3; i++) {
            shearX[i] = originX + (int) (sheared[i][0] * scale);
            shearY[i] = originY - (int) (sheared[i][1] * scale);
        }
        g.drawPolygon(shearX, shearY, 3);
        g.fillPolygon(shearX, shearY, 3);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[][] points = new double[3][2];
        System.out.println("Enter coordinates of triangle:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Point " + (i + 1) + " - X: ");
            points[i][0] = sc.nextDouble();
            System.out.print("Point " + (i + 1) + " - Y: ");
            points[i][1] = sc.nextDouble();
        }

        System.out.print("Enter shear factor in X-direction (shx): ");
        double shx = sc.nextDouble();
        sc.close();

        JFrame frame = new JFrame("Saugat Panta - Triangle Shearing in X-Direction");
        frame.add(new SaugatPantaShearingXTriangle(points, shx));
        frame.setSize(800, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

