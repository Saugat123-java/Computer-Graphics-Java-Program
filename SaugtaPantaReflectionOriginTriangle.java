import java.awt.*;
import java.util.Scanner;
import javax.swing.*;

public class SaugtaPantaReflectionOriginTriangle extends JPanel {
    private double[] saugatX = new double[3];
    private double[] saugatY = new double[3];
    private double[] reflectedSaugtaX = new double[3];
    private double[] reflectedSaugtaY = new double[3];

    public SaugtaPantaReflectionOriginTriangle(double[] saugatX, double[] saugatY) {
        this.saugatX = saugatX;
        this.saugatY = saugatY;

        // Reflect each point of the triangle through the origin
        for (int i = 0; i < 3; i++) {
            reflectedSaugtaX[i] = -saugatX[i];
            reflectedSaugtaY[i] = -saugatY[i];
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int originX = getWidth() / 2;
        int originY = getHeight() / 2;
        int scale = 40;

        // Convert logical coordinates to screen coordinates for original triangle
        int[] originalX = new int[3];
        int[] originalY = new int[3];
        for (int i = 0; i < 3; i++) {
            originalX[i] = originX + (int)(saugatX[i] * scale);
            originalY[i] = originY - (int)(saugatY[i] * scale);
        }

        // Convert logical coordinates to screen coordinates for reflected triangle
        int[] reflectedX = new int[3];
        int[] reflectedY = new int[3];
        for (int i = 0; i < 3; i++) {
            reflectedX[i] = originX + (int)(reflectedSaugtaX[i] * scale);
            reflectedY[i] = originY - (int)(reflectedSaugtaY[i] * scale);
        }

        // Draw axes
        g.setColor(Color.LIGHT_GRAY);
        g.drawLine(0, originY, getWidth(), originY);  // X-axis
        g.drawLine(originX, 0, originX, getHeight()); // Y-axis

        // Draw original triangle in blue
        g.setColor(Color.BLUE);
        g.drawPolygon(originalX, originalY, 3);
        for (int i = 0; i < 3; i++) {
            g.fillOval(originalX[i] - 5, originalY[i] - 5, 10, 10);
            g.drawString("(" + saugatX[i] + ", " + saugatY[i] + ")", originalX[i] + 5, originalY[i] - 5);
        }

        // Draw reflected triangle in red
        g.setColor(Color.RED);
        g.drawPolygon(reflectedX, reflectedY, 3);
        for (int i = 0; i < 3; i++) {
            g.fillOval(reflectedX[i] - 5, reflectedY[i] - 5, 10, 10);
            g.drawString("(" + String.format("%.2f", reflectedSaugtaX[i]) + ", " + String.format("%.2f", reflectedSaugtaY[i]) + ")", reflectedX[i] + 5, reflectedY[i] - 5);
        }

        // Draw lines connecting original and reflected vertices
        g.setColor(Color.MAGENTA);
        for (int i = 0; i < 3; i++) {
            g.drawLine(originalX[i], originalY[i], reflectedX[i], reflectedY[i]);
        }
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

        JFrame frame = new JFrame("Saugta Panta 2D Reflection Through Origin - Triangle");
        frame.add(new SaugtaPantaReflectionOriginTriangle(saugatX, saugatY));
        frame.setSize(700, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

