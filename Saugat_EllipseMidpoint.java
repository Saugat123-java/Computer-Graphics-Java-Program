import java.awt.*;
import javax.swing.*;

public class Saugat_EllipseMidpoint extends JPanel {
    private int saugat_centerX, saugat_centerY, saugat_rx, saugat_ry; // Center and radii of the ellipse

    public Saugat_EllipseMidpoint(int centerX, int centerY, int rx, int ry) {
        this.saugat_centerX = centerX;
        this.saugat_centerY = centerY;
        this.saugat_rx = rx;
        this.saugat_ry = ry;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int width = getWidth();
        int height = getHeight();

        g.setColor(Color.LIGHT_GRAY);
        g.drawLine(0, height / 2, width, height / 2); // X-axis
        g.drawLine(width / 2, 0, width / 2, height);  // Y-axis

        int adjustedCenterX = saugat_centerX + width / 2;
        int adjustedCenterY = saugat_centerY + height / 2;

        g.setColor(Color.BLACK);
        drawEllipseMidpoint(g, adjustedCenterX, adjustedCenterY, saugat_rx, saugat_ry);

        g.setColor(Color.BLUE);
        g.drawString("Ellipse", adjustedCenterX + saugat_rx + 10, adjustedCenterY);
    }

    private void drawEllipseMidpoint(Graphics g, int centerX, int centerY, int rx, int ry) {
        int x = 0;
        int y = ry;
        double p1 = ry * ry - rx * rx * ry + 0.25 * rx * rx;
        int dx = 2 * ry * ry * x;
        int dy = 2 * rx * rx * y;

        // Region 1
        while (dx < dy) {
            plotEllipsePoints(g, centerX, centerY, x, y);
            if (p1 < 0) {
                x++;
                dx += 2 * ry * ry;
                p1 += dx + ry * ry;
            } else {
                x++;
                y--;
                dx += 2 * ry * ry;
                dy -= 2 * rx * rx;
                p1 += dx - dy + ry * ry;
            }
        }

        // Region 2
        double p2 = ry * ry * (x + 0.5) * (x + 0.5)
                  + rx * rx * (y - 1) * (y - 1)
                  - rx * rx * ry * ry;

        while (y >= 0) {
            plotEllipsePoints(g, centerX, centerY, x, y);
            if (p2 > 0) {
                y--;
                dy -= 2 * rx * rx;
                p2 += rx * rx - dy;
            } else {
                y--;
                x++;
                dx += 2 * ry * ry;
                dy -= 2 * rx * rx;
                p2 += dx - dy + rx * rx;
            }
        }
    }

    private void plotEllipsePoints(Graphics g, int centerX, int centerY, int x, int y) {
        g.fillRect(centerX + x, centerY + y, 2, 2); // Quadrant 1
        g.fillRect(centerX - x, centerY + y, 2, 2); // Quadrant 2
        g.fillRect(centerX + x, centerY - y, 2, 2); // Quadrant 3
        g.fillRect(centerX - x, centerY - y, 2, 2); // Quadrant 4
    }

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.print("Enter the center of the ellipse (x y): ");
        int centerX = scanner.nextInt();
        int centerY = scanner.nextInt();

        System.out.print("Enter the x-radius (Rx): ");
        int rx = scanner.nextInt();

        System.out.print("Enter the y-radius (Ry): ");
        int ry = scanner.nextInt();

        JFrame frame = new JFrame("Saugat Midpoint Ellipse Drawing Algorithm");
        Saugat_EllipseMidpoint panel = new Saugat_EllipseMidpoint(centerX, centerY, rx, ry);

        frame.add(panel);
        frame.setSize(800, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

