import java.awt.*;
import java.util.Scanner;
import javax.swing.*;

public class TriangleRotationClockwiseArbitrary extends JPanel {
    private double[][] originalPoints = new double[3][2];
    private double[][] rotatedPoints = new double[3][2];
    private double refX, refY, angleDeg;

    public TriangleRotationClockwiseArbitrary(double[][] points, double refX, double refY, double angleDeg) {
        this.originalPoints = points;
        this.refX = refX;
        this.refY = refY;
        this.angleDeg = angleDeg;

        double theta = Math.toRadians(angleDeg);

        // Apply rotation to each point
        for (int i = 0; i < 3; i++) {
            double tx = points[i][0] - refX;
            double ty = points[i][1] - refY;

            double rx = tx * Math.cos(theta) + ty * Math.sin(theta);
            double ry = -tx * Math.sin(theta) + ty * Math.cos(theta);

            rotatedPoints[i][0] = rx + refX;
            rotatedPoints[i][1] = ry + refY;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int originX = getWidth() / 2;
        int originY = getHeight() / 2;
        int scale = 40;

        // Convert to screen coordinates
        int[] originalX = new int[3];
        int[] originalY = new int[3];
        int[] rotatedX = new int[3];
        int[] rotatedY = new int[3];

        for (int i = 0; i < 3; i++) {
            originalX[i] = originX + (int)(originalPoints[i][0] * scale);
            originalY[i] = originY - (int)(originalPoints[i][1] * scale);

            rotatedX[i] = originX + (int)(rotatedPoints[i][0] * scale);
            rotatedY[i] = originY - (int)(rotatedPoints[i][1] * scale);
        }

        int screenRefX = originX + (int)(refX * scale);
        int screenRefY = originY - (int)(refY * scale);

        // Draw coordinate axes
        g.setColor(Color.LIGHT_GRAY);
        g.drawLine(0, originY, getWidth(), originY);
        g.drawLine(originX, 0, originX, getHeight());

        // Draw reference point
        g.setColor(Color.ORANGE);
        g.fillOval(screenRefX - 5, screenRefY - 5, 10, 10);
        g.drawString("Ref (" + refX + ", " + refY + ")", screenRefX + 5, screenRefY - 5);

        // Draw original triangle
        g.setColor(Color.BLUE);
        g.drawPolygon(originalX, originalY, 3);
        for (int i = 0; i < 3; i++) {
            g.fillOval(originalX[i] - 4, originalY[i] - 4, 8, 8);
            g.drawString("P" + (i+1), originalX[i] + 5, originalY[i] - 5);
        }

        // Draw rotated triangle
        g.setColor(Color.RED);
        g.drawPolygon(rotatedX, rotatedY, 3);
        for (int i = 0; i < 3; i++) {
            g.fillOval(rotatedX[i] - 4, rotatedY[i] - 4, 8, 8);
            g.drawString("P" + (i+1) + "'", rotatedX[i] + 5, rotatedY[i] - 5);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] triangle = new double[3][2];

        System.out.println("Enter coordinates of triangle vertices:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Vertex P" + (i+1) + " (x y): ");
            triangle[i][0] = sc.nextDouble();
            triangle[i][1] = sc.nextDouble();
        }

        System.out.print("Enter x-coordinate of reference point: ");
        double refX = sc.nextDouble();
        System.out.print("Enter y-coordinate of reference point: ");
        double refY = sc.nextDouble();

        System.out.print("Enter rotation angle (in degrees, clockwise): ");
        double angle = sc.nextDouble();

        sc.close();

        JFrame frame = new JFrame("Triangle Rotation Clockwise Through Arbitrary Point");
        frame.add(new TriangleRotationClockwiseArbitrary(triangle, refX, refY, angle));
        frame.setSize(700, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
