import java.awt.*;
import java.util.Scanner;
import javax.swing.*;

public class SaugtaPantaReflectionParallelToXAxis extends JPanel {
    private double[] saugatX = new double[3];
    private double[] saugatY = new double[3];
    private double[] reflectedSaugtaX = new double[3];
    private double[] reflectedSaugtaY = new double[3];

    public SaugtaPantaReflectionParallelToXAxis(double[] saugatX, double[] saugatY) {
        this.saugatX = saugatX;
        this.saugatY = saugatY;

        // Reflection parallel to X-axis (negate the y-coordinate)
        for (int i = 0; i < 3; i++) {
            reflectedSaugtaX[i] = saugatX[i];        // X remains same
            reflectedSaugtaY[i] = -saugatY[i];       // Y negated
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int originX = getWidth() / 2;
        int originY = getHeight() / 2;
        int scale = 40;

        // Convert and draw original triangle
        int[] origX = new int[3];
        int[] origY = new int[3];
        for (int i = 0; i < 3; i++) {
            origX[i] = originX + (int)(saugatX[i] * scale);
            origY[i] = originY - (int)(saugatY[i] * scale);
        }
        g.setColor(Color.BLUE);
        g.drawPolygon(origX, origY, 3);

        // Draw original points with coordinates
        for (int i = 0; i < 3; i++) {
            g.fillOval(origX[i] - 5, origY[i] - 5, 10, 10);
            g.drawString("Orig (" + saugatX[i] + ", " + saugatY[i] + ")", origX[i] + 5, origY[i] - 5);
        }

        // Convert and draw reflected triangle
        int[] refX = new int[3];
        int[] refY = new int[3];
        for (int i = 0; i < 3; i++) {
            refX[i] = originX + (int)(reflectedSaugtaX[i] * scale);
            refY[i] = originY - (int)(reflectedSaugtaY[i] * scale);
        }
        g.setColor(Color.RED);
        g.drawPolygon(refX, refY, 3);

        // Draw reflected points with coordinates
        for (int i = 0; i < 3; i++) {
            g.fillOval(refX[i] - 5, refY[i] - 5, 10, 10);
            g.drawString("Ref (" + String.format("%.2f", reflectedSaugtaX[i]) + ", " + String.format("%.2f", reflectedSaugtaY[i]) + ")", refX[i] + 5, refY[i] - 5);
        }

        // Draw axes
        g.setColor(Color.LIGHT_GRAY);
        g.drawLine(0, originY, getWidth(), originY);  // X-axis
        g.drawLine(originX, 0, originX, getHeight()); // Y-axis
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] saugatX = new double[3];
        double[] saugatY = new double[3];

        System.out.println("Enter coordinates of the triangle vertices:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Vertex " + (i + 1) + " x: ");
            saugatX[i] = sc.nextDouble();
            System.out.print("Vertex " + (i + 1) + " y: ");
            saugatY[i] = sc.nextDouble();
        }
        sc.close();

        JFrame frame = new JFrame("Saugta Panta 2D Reflection Parallel to X-Axis (Triangle)");
        frame.add(new SaugtaPantaReflectionParallelToXAxis(saugatX, saugatY));
        frame.setSize(700, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
