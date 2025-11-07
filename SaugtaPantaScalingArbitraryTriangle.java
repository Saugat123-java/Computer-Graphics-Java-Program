import java.awt.*;
import java.util.Scanner;
import javax.swing.*;

public class SaugtaPantaScalingArbitraryTriangle extends JPanel {
    private double[][] original = new double[3][2];
    private double[][] scaled = new double[3][2];
    private double sx, sy, refX, refY;

    public SaugtaPantaScalingArbitraryTriangle(
            double[][] original, double sx, double sy, double refX, double refY) {
        this.sx = sx;
        this.sy = sy;
        this.refX = refX;
        this.refY = refY;

        for (int i = 0; i < 3; i++) {
            this.original[i][0] = original[i][0];
            this.original[i][1] = original[i][1];
            this.scaled[i][0] = refX + (original[i][0] - refX) * sx;
            this.scaled[i][1] = refY + (original[i][1] - refY) * sy;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int originX = getWidth() / 2;
        int originY = getHeight() / 2;
        int scale = 20;

        // Draw axes
        g.setColor(Color.LIGHT_GRAY);
        g.drawLine(originX, 0, originX, getHeight());
        g.drawLine(0, originY, getWidth(), originY);

        // Draw reference point
        int refScreenX = originX + (int) (refX * scale);
        int refScreenY = originY - (int) (refY * scale);
        g.setColor(Color.ORANGE);
        g.fillOval(refScreenX - 5, refScreenY - 5, 10, 10);
        g.drawString("Ref (" + refX + "," + refY + ")", refScreenX + 5, refScreenY - 5);

        // Draw original triangle
        g.setColor(Color.BLUE);
        for (int i = 0; i < 3; i++) {
            int x1 = originX + (int) (original[i][0] * scale);
            int y1 = originY - (int) (original[i][1] * scale);
            int x2 = originX + (int) (original[(i + 1) % 3][0] * scale);
            int y2 = originY - (int) (original[(i + 1) % 3][1] * scale);
            g.drawLine(x1, y1, x2, y2);
            g.fillOval(x1 - 4, y1 - 4, 8, 8);
            g.drawString("SaugatP" + (i + 1), x1 + 5, y1 - 5);
        }

        // Draw scaled triangle
        g.setColor(Color.RED);
        for (int i = 0; i < 3; i++) {
            int x1 = originX + (int) (scaled[i][0] * scale);
            int y1 = originY - (int) (scaled[i][1] * scale);
            int x2 = originX + (int) (scaled[(i + 1) % 3][0] * scale);
            int y2 = originY - (int) (scaled[(i + 1) % 3][1] * scale);
            g.drawLine(x1, y1, x2, y2);
            g.fillOval(x1 - 4, y1 - 4, 8, 8);
            g.drawString("ScaledP" + (i + 1), x1 + 5, y1 - 5);
        }

        // Connect original to scaled with magenta lines
        g.setColor(Color.MAGENTA);
        for (int i = 0; i < 3; i++) {
            int x1 = originX + (int) (original[i][0] * scale);
            int y1 = originY - (int) (original[i][1] * scale);
            int x2 = originX + (int) (scaled[i][0] * scale);
            int y2 = originY - (int) (scaled[i][1] * scale);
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

        System.out.print("Enter scaling factor in x-direction: ");
        double sx = sc.nextDouble();
        System.out.print("Enter scaling factor in y-direction: ");
        double sy = sc.nextDouble();
        System.out.print("Enter x of reference point: ");
        double refX = sc.nextDouble();
        System.out.print("Enter y of reference point: ");
        double refY = sc.nextDouble();
        sc.close();

        JFrame frame = new JFrame("Saugta Panta Triangle Scaling Through Arbitrary Point");
        SaugtaPantaScalingArbitraryTriangle panel = new SaugtaPantaScalingArbitraryTriangle(triangle, sx, sy, refX, refY);
        frame.add(panel);
        frame.setSize(700, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
