import java.awt.*;
import java.util.Scanner;
import javax.swing.*;

public class SaugtaPantaTriangleRotationClockwise extends JPanel {
    private double[][] original = new double[3][2];
    private double[][] rotated = new double[3][2];
    private double angleDegrees;

    public SaugtaPantaTriangleRotationClockwise(double[][] original, double angleDegrees) {
        this.original = original;
        this.angleDegrees = angleDegrees;

        double angleRadians = Math.toRadians(angleDegrees);

        for (int i = 0; i < 3; i++) {
            double x = original[i][0];
            double y = original[i][1];
            rotated[i][0] = x * Math.cos(angleRadians) + y * Math.sin(angleRadians);
            rotated[i][1] = -x * Math.sin(angleRadians) + y * Math.cos(angleRadians);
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

        // Draw original triangle
        g.setColor(Color.BLUE);
        for (int i = 0; i < 3; i++) {
            int x1 = originX + (int)(original[i][0] * scale);
            int y1 = originY - (int)(original[i][1] * scale);
            int x2 = originX + (int)(original[(i+1)%3][0] * scale);
            int y2 = originY - (int)(original[(i+1)%3][1] * scale);
            g.drawLine(x1, y1, x2, y2);
            g.fillOval(x1 - 4, y1 - 4, 8, 8);
            g.drawString("SaugatP" + (i+1), x1 + 5, y1 - 5);
        }

        // Draw rotated triangle
        g.setColor(Color.RED);
        for (int i = 0; i < 3; i++) {
            int x1 = originX + (int)(rotated[i][0] * scale);
            int y1 = originY - (int)(rotated[i][1] * scale);
            int x2 = originX + (int)(rotated[(i+1)%3][0] * scale);
            int y2 = originY - (int)(rotated[(i+1)%3][1] * scale);
            g.drawLine(x1, y1, x2, y2);
            g.fillOval(x1 - 4, y1 - 4, 8, 8);
            g.drawString("RotatedP" + (i+1), x1 + 5, y1 - 5);
        }

        // Connect original to rotated points
        g.setColor(Color.MAGENTA);
        for (int i = 0; i < 3; i++) {
            int x1 = originX + (int)(original[i][0] * scale);
            int y1 = originY - (int)(original[i][1] * scale);
            int x2 = originX + (int)(rotated[i][0] * scale);
            int y2 = originY - (int)(rotated[i][1] * scale);
            g.drawLine(x1, y1, x2, y2);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] triangle = new double[3][2];

        System.out.println("Enter coordinates for triangle vertices (SaugatP1, P2, P3):");
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter x for SaugatP" + (i + 1) + ": ");
            triangle[i][0] = sc.nextDouble();
            System.out.print("Enter y for SaugatP" + (i + 1) + ": ");
            triangle[i][1] = sc.nextDouble();
        }

        System.out.print("Enter rotation angle (in degrees, clockwise): ");
        double angle = sc.nextDouble();
        sc.close();

        JFrame frame = new JFrame("Saugta Panta 2D Clockwise Rotation Around Origin");
        SaugtaPantaTriangleRotationClockwise panel = new SaugtaPantaTriangleRotationClockwise(triangle, angle);
        frame.add(panel);
        frame.setSize(700, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

