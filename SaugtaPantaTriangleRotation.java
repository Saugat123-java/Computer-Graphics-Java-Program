import java.awt.*;
import java.util.Scanner;
import javax.swing.*;

public class SaugtaPantaTriangleRotation extends JPanel {
    private double[][] triangle;          // Original triangle coordinates
    private double[][] rotatedTriangle;   // Rotated triangle coordinates
    private double refX, refY;

    public SaugtaPantaTriangleRotation(double[][] triangle, double refX, double refY, double angleDegrees) {
        this.triangle = triangle;
        this.refX = refX;
        this.refY = refY;
        this.rotatedTriangle = new double[3][2];

        double angleRadians = Math.toRadians(angleDegrees);

        for (int i = 0; i < 3; i++) {
            double tx = triangle[i][0] - refX;
            double ty = triangle[i][1] - refY;

            double rx = tx * Math.cos(angleRadians) - ty * Math.sin(angleRadians);
            double ry = tx * Math.sin(angleRadians) + ty * Math.cos(angleRadians);

            rotatedTriangle[i][0] = rx + refX;
            rotatedTriangle[i][1] = ry + refY;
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
        g.drawLine(0, originY, getWidth(), originY);
        g.drawLine(originX, 0, originX, getHeight());

        // Draw reference point
        int screenRefX = originX + (int)(refX * scale);
        int screenRefY = originY - (int)(refY * scale);
        g.setColor(Color.ORANGE);
        g.fillOval(screenRefX - 5, screenRefY - 5, 10, 10);
        g.drawString("Ref (" + refX + ", " + refY + ")", screenRefX + 5, screenRefY - 5);

        // Draw original triangle
        g.setColor(Color.BLUE);
        for (int i = 0; i < 3; i++) {
            int x1 = originX + (int)(triangle[i][0] * scale);
            int y1 = originY - (int)(triangle[i][1] * scale);
            g.fillOval(x1 - 5, y1 - 5, 10, 10);
            g.drawString("P" + (i + 1), x1 + 5, y1 - 5);
        }
        for (int i = 0; i < 3; i++) {
            int x1 = originX + (int)(triangle[i][0] * scale);
            int y1 = originY - (int)(triangle[i][1] * scale);
            int x2 = originX + (int)(triangle[(i + 1) % 3][0] * scale);
            int y2 = originY - (int)(triangle[(i + 1) % 3][1] * scale);
            g.drawLine(x1, y1, x2, y2);
        }

        // Draw rotated triangle
        g.setColor(Color.RED);
        for (int i = 0; i < 3; i++) {
            int x1 = originX + (int)(rotatedTriangle[i][0] * scale);
            int y1 = originY - (int)(rotatedTriangle[i][1] * scale);
            g.fillOval(x1 - 5, y1 - 5, 10, 10);
            g.drawString("P" + (i + 1) + "'", x1 + 5, y1 - 5);
        }
        for (int i = 0; i < 3; i++) {
            int x1 = originX + (int)(rotatedTriangle[i][0] * scale);
            int y1 = originY - (int)(rotatedTriangle[i][1] * scale);
            int x2 = originX + (int)(rotatedTriangle[(i + 1) % 3][0] * scale);
            int y2 = originY - (int)(rotatedTriangle[(i + 1) % 3][1] * scale);
            g.drawLine(x1, y1, x2, y2);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[][] triangle = new double[3][2];
        System.out.println("Enter coordinates of the triangle's vertices:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter x" + (i + 1) + ": ");
            triangle[i][0] = sc.nextDouble();
            System.out.print("Enter y" + (i + 1) + ": ");
            triangle[i][1] = sc.nextDouble();
        }

        System.out.print("Enter x-coordinate of the reference point: ");
        double refX = sc.nextDouble();
        System.out.print("Enter y-coordinate of the reference point: ");
        double refY = sc.nextDouble();

        System.out.print("Enter rotation angle (in degrees, anticlockwise): ");
        double angle = sc.nextDouble();

        sc.close();

        SaugtaPantaTriangleRotation panel = new SaugtaPantaTriangleRotation(triangle, refX, refY, angle);

        JFrame frame = new JFrame("Saugta Panta - Triangle Anticlockwise Rotation Around Arbitrary Point");
        frame.add(panel);
        frame.setSize(700, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // Print coordinates to console
        System.out.println("\nRotated Triangle Coordinates:");
        for (int i = 0; i < 3; i++) {
            System.out.printf("P%d': (%.2f, %.2f)%n", i + 1, panel.rotatedTriangle[i][0], panel.rotatedTriangle[i][1]);
        }
    }
}
