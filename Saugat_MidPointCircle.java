import java.awt.*;
import javax.swing.*;

public class Saugat_MidPointCircle extends JPanel {
    private int saugat_centerX, saugat_centerY, saugat_radius;

    public Saugat_MidPointCircle(int centerX, int centerY, int radius) {
        this.saugat_centerX = centerX;
        this.saugat_centerY = centerY;
        this.saugat_radius = radius;
    }

    @Override
    protected void paintComponent(Graphics saugat_g) {
        super.paintComponent(saugat_g);

        int width = getWidth();
        int height = getHeight();

        // Draw coordinate axes
        saugat_g.setColor(Color.LIGHT_GRAY);
        saugat_g.drawLine(0, height / 2, width, height / 2);  // X-axis
        saugat_g.drawLine(width / 2, 0, width / 2, height);   // Y-axis

        // Adjust user input to screen coordinates
        int adjustedCenterX = saugat_centerX + width / 2;
        int adjustedCenterY = saugat_centerY + height / 2;

        saugat_g.setColor(Color.BLACK);
        drawCircleMidpoint(saugat_g, adjustedCenterX, adjustedCenterY, saugat_radius);

        saugat_g.setColor(Color.BLUE);
        saugat_g.drawString("Circle (Center: [" + saugat_centerX + ", " + saugat_centerY + "], Radius: "
                + saugat_radius + ")", adjustedCenterX + saugat_radius + 10, adjustedCenterY);
    }

    private void drawCircleMidpoint(Graphics g, int centerX, int centerY, int radius) {
        int x = 0;
        int y = radius;
        int p = 1 - radius;

        plotCirclePoints(g, centerX, centerY, x, y);

        while (x < y) {
            x++;
            if (p < 0) {
                p += 2 * x + 1;
            } else {
                y--;
                p += 2 * x - 2 * y + 1;
            }
            plotCirclePoints(g, centerX, centerY, x, y);
        }
    }

    private void plotCirclePoints(Graphics g, int centerX, int centerY, int x, int y) {
        g.fillRect(centerX + x, centerY + y, 2, 2); // Octant 1
        g.fillRect(centerX - x, centerY + y, 2, 2); // Octant 2
        g.fillRect(centerX + x, centerY - y, 2, 2); // Octant 3
        g.fillRect(centerX - x, centerY - y, 2, 2); // Octant 4
        g.fillRect(centerX + y, centerY + x, 2, 2); // Octant 5
        g.fillRect(centerX - y, centerY + x, 2, 2); // Octant 6
        g.fillRect(centerX + y, centerY - x, 2, 2); // Octant 7
        g.fillRect(centerX - y, centerY - x, 2, 2); // Octant 8
    }

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.print("Enter the center of the circle (x y): ");
        int centerX = scanner.nextInt();
        int centerY = scanner.nextInt();

        System.out.print("Enter the radius of the circle: ");
        int radius = scanner.nextInt();

        JFrame frame = new JFrame("Saugat Midpoint Circle Drawing Algorithm");
        Saugat_MidPointCircle panel = new Saugat_MidPointCircle(centerX, centerY, radius);

        frame.add(panel);
        frame.setSize(800, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
