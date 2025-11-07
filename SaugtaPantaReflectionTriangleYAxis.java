import java.awt.*;
import java.util.Scanner;
import javax.swing.*;

public class SaugtaPantaReflectionTriangleYAxis extends JPanel {
    private double[] saugatX = new double[3];
    private double[] saugatY = new double[3];
    private double[] reflectedSaugatX = new double[3];
    private double[] reflectedSaugatY = new double[3];

    public SaugtaPantaReflectionTriangleYAxis(double[] saugatX, double[] saugatY) {
        this.saugatX = saugatX;
        this.saugatY = saugatY;

        // Reflect each vertex through Y-axis
        for (int i = 0; i < 3; i++) {
            reflectedSaugatX[i] = -saugatX[i];
            reflectedSaugatY[i] = saugatY[i];
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int originX = getWidth() / 2;
        int originY = getHeight() / 2;
        int scale = 40;

        int[] screenX = new int[3];
        int[] screenY = new int[3];
        int[] screenReflectedX = new int[3];
        int[] screenReflectedY = new int[3];

        for (int i = 0; i < 3; i++) {
            screenX[i] = originX + (int)(saugatX[i] * scale);
            screenY[i] = originY - (int)(saugatY[i] * scale);
            screenReflectedX[i] = originX + (int)(reflectedSaugatX[i] * scale);
            screenReflectedY[i] = originY - (int)(reflectedSaugatY[i] * scale);
        }

        // Draw axes
        g.setColor(Color.LIGHT_GRAY);
        g.drawLine(0, originY, getWidth(), originY);   // X-axis
        g.drawLine(originX, 0, originX, getHeight());  // Y-axis

        // Draw original triangle
        g.setColor(Color.BLUE);
        g.drawPolygon(screenX, screenY, 3);
        for (int i = 0; i < 3; i++) {
            g.fillOval(screenX[i] - 5, screenY[i] - 5, 10, 10);
            g.drawString("A" + (i+1) + " (" + saugatX[i] + ", " + saugatY[i] + ")", screenX[i] + 5, screenY[i] - 5);
        }

        // Draw reflected triangle
        g.setColor(Color.RED);
        g.drawPolygon(screenReflectedX, screenReflectedY, 3);
        for (int i = 0; i < 3; i++) {
            g.fillOval(screenReflectedX[i] - 5, screenReflectedY[i] - 5, 10, 10);
            g.drawString("A" + (i+1) + "' (" + String.format("%.2f", reflectedSaugatX[i]) + ", " + String.format("%.2f", reflectedSaugatY[i]) + ")", screenReflectedX[i] + 5, screenReflectedY[i] - 5);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] saugatX = new double[3];
        double[] saugatY = new double[3];

        System.out.println("Enter coordinates of the triangle vertices:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter x" + (i + 1) + ": ");
            saugatX[i] = sc.nextDouble();
            System.out.print("Enter y" + (i + 1) + ": ");
            saugatY[i] = sc.nextDouble();
        }
        sc.close();

        JFrame frame = new JFrame("Saugta Panta 2D Triangle Reflection Through Y-Axis");
        frame.add(new SaugtaPantaReflectionTriangleYAxis(saugatX, saugatY));
        frame.setSize(700, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
