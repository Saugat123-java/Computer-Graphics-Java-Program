import java.awt.*;
import java.util.Scanner;
import javax.swing.*;

public class SaugatTriangleScaling2D extends JPanel {
    private double[][] saugatOriginalPoints = new double[3][2];
    private double[][] saugatScaledPoints = new double[3][2];
    private double saugatScaleX, saugatScaleY;

    public SaugatTriangleScaling2D(double[][] points, double scaleX, double scaleY) {
        this.saugatOriginalPoints = points;
        this.saugatScaleX = scaleX;
        this.saugatScaleY = scaleY;
        scaleTriangle();
    }

    private void scaleTriangle() {
        for (int i = 0; i < 3; i++) {
            saugatScaledPoints[i][0] = saugatOriginalPoints[i][0] * saugatScaleX;
            saugatScaledPoints[i][1] = saugatOriginalPoints[i][1] * saugatScaleY;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int originX = getWidth() / 2;
        int originY = getHeight() / 2;
        int scale = 20;

        // Draw coordinate axes
        g.setColor(Color.LIGHT_GRAY);
        g.drawLine(originX, 0, originX, getHeight());
        g.drawLine(0, originY, getWidth(), originY);

        // Convert to screen coordinates
        int[] origX = new int[3], origY = new int[3];
        int[] scaledX = new int[3], scaledY = new int[3];
        for (int i = 0; i < 3; i++) {
            origX[i] = originX + (int)(saugatOriginalPoints[i][0] * scale);
            origY[i] = originY - (int)(saugatOriginalPoints[i][1] * scale);

            scaledX[i] = originX + (int)(saugatScaledPoints[i][0] * scale);
            scaledY[i] = originY - (int)(saugatScaledPoints[i][1] * scale);
        }

        // Draw original triangle in BLUE
        g.setColor(Color.BLUE);
        g.drawPolygon(origX, origY, 3);
        for (int i = 0; i < 3; i++) {
            g.fillOval(origX[i] - 4, origY[i] - 4, 8, 8);
            g.drawString("SaugatP" + (i + 1), origX[i] + 5, origY[i] - 5);
        }

        // Draw scaled triangle in RED
        g.setColor(Color.RED);
        g.drawPolygon(scaledX, scaledY, 3);
        for (int i = 0; i < 3; i++) {
            g.fillOval(scaledX[i] - 4, scaledY[i] - 4, 8, 8);
            g.drawString("SaugatP" + (i + 1) + "'", scaledX[i] + 5, scaledY[i] - 5);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] saugatPoints = new double[3][2];
        System.out.println("Enter coordinates for Saugat's triangle (3 vertices):");
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter x for SaugatP" + (i + 1) + ": ");
            saugatPoints[i][0] = sc.nextDouble();
            System.out.print("Enter y for SaugatP" + (i + 1) + ": ");
            saugatPoints[i][1] = sc.nextDouble();
        }
        System.out.print("Enter Saugat's scaling factor in x-direction: ");
        double saugatScaleX = sc.nextDouble();
        System.out.print("Enter Saugat's scaling factor in y-direction: ");
        double saugatScaleY = sc.nextDouble();
        sc.close();

        JFrame frame = new JFrame("Saugat's 2D Triangle Scaling Through Origin");
        SaugatTriangleScaling2D panel = new SaugatTriangleScaling2D(saugatPoints, saugatScaleX, saugatScaleY);
        frame.add(panel);
        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
