import java.awt.*;
import java.util.Scanner;
import javax.swing.*;

public class SaugtaPantaTriangleTranslation extends JPanel {
    private int[][] saugatOriginalPoints = new int[3][2];
    private int[][] saugatTranslatedPoints = new int[3][2];
    private int pantaTX, pantaTY;

    public SaugtaPantaTriangleTranslation(int[][] points, int tx, int ty) {
        this.pantaTX = tx;
        this.pantaTY = ty;

        for (int i = 0; i < 3; i++) {
            saugatOriginalPoints[i][0] = points[i][0];
            saugatOriginalPoints[i][1] = points[i][1];
            saugatTranslatedPoints[i][0] = points[i][0] + tx;
            saugatTranslatedPoints[i][1] = points[i][1] + ty;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw axes
        g.setColor(Color.LIGHT_GRAY);
        g.drawLine(300, 0, 300, 600);
        g.drawLine(0, 300, 600, 300);
        g.setColor(Color.BLACK);
        g.drawString("(0,0)", 305, 295);

        int[] origX = new int[3], origY = new int[3];
        int[] transX = new int[3], transY = new int[3];

        for (int i = 0; i < 3; i++) {
            origX[i] = 300 + saugatOriginalPoints[i][0] * 20;
            origY[i] = 300 - saugatOriginalPoints[i][1] * 20;

            transX[i] = 300 + saugatTranslatedPoints[i][0] * 20;
            transY[i] = 300 - saugatTranslatedPoints[i][1] * 20;
        }

        // Draw original triangle (Blue)
        g.setColor(Color.BLUE);
        g.drawPolygon(origX, origY, 3);
        for (int i = 0; i < 3; i++) {
            g.fillOval(origX[i] - 4, origY[i] - 4, 8, 8);
            g.drawString("SaugatP" + (i + 1), origX[i] + 5, origY[i] - 5);
        }

        // Draw translated triangle (Red)
        g.setColor(Color.RED);
        g.drawPolygon(transX, transY, 3);
        for (int i = 0; i < 3; i++) {
            g.fillOval(transX[i] - 4, transY[i] - 4, 8, 8);
            g.drawString("SaugatP" + (i + 1) + "'", transX[i] + 5, transY[i] - 5);
        }

        // Optional: lines connecting original to translated vertices
        g.setColor(Color.MAGENTA);
        for (int i = 0; i < 3; i++) {
            g.drawLine(origX[i], origY[i], transX[i], transY[i]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] points = new int[3][2];

        System.out.println("Enter coordinates for triangle vertices:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter x for SaugatP" + (i + 1) + ": ");
            points[i][0] = sc.nextInt();
            System.out.print("Enter y for SaugatP" + (i + 1) + ": ");
            points[i][1] = sc.nextInt();
        }

        System.out.print("Enter translation in x-direction (pantaTX): ");
        int tx = sc.nextInt();
        System.out.print("Enter translation in y-direction (pantaTY): ");
        int ty = sc.nextInt();
        sc.close();

        JFrame frame = new JFrame("Saugta Panta Triangle 2D Translation");
        SaugtaPantaTriangleTranslation panel = new SaugtaPantaTriangleTranslation(points, tx, ty);
        frame.add(panel);
        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
