import java.awt.*;
import javax.swing.*;

public class Saugat_Circle extends JPanel {
    private int saugat_centerX, saugat_centerY, saugat_radius;

    public Saugat_Circle(int centerX, int centerY, int radius) {
        this.saugat_centerX = centerX;
        this.saugat_centerY = centerY;
        this.saugat_radius = radius;
    }

    @Override
    protected void paintComponent(Graphics saugat_g) {
        super.paintComponent(saugat_g);

        int width = getWidth();
        int height = getHeight();

        saugat_g.setColor(Color.LIGHT_GRAY);
        saugat_g.drawLine(0, height / 2, width, height / 2); // X-axis
        saugat_g.drawLine(width / 2, 0, width / 2, height);  // Y-axis

        int adjustedCenterX = saugat_centerX + width / 2;
        int adjustedCenterY = saugat_centerY + height / 2;

        saugat_g.setColor(Color.BLACK);
        drawCircle(saugat_g, adjustedCenterX, adjustedCenterY, saugat_radius);

        saugat_g.setColor(Color.BLUE);
        saugat_g.drawString("General Circle", adjustedCenterX + saugat_radius + 10, adjustedCenterY);
    }

    private void drawCircle(Graphics saugat_g, int centerX, int centerY, int radius) {
        for (int x = -radius; x <= radius; x++) {
            int y = (int) Math.round(Math.sqrt(radius * radius - x * x)); // y = sqrt(r² - x²)
            saugat_g.fillRect(centerX + x, centerY + y, 2, 2); // Plot (x, y)
            saugat_g.fillRect(centerX + x, centerY - y, 2, 2); // Plot (x, -y)
        }
    }

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.print("Enter the center of the circle (x y): ");
        int centerX = scanner.nextInt();
        int centerY = scanner.nextInt();

        System.out.print("Enter the radius of the circle: ");
        int radius = scanner.nextInt();

        JFrame frame = new JFrame("Saugat General Circle Drawing Algorithm");
        Saugat_Circle panel = new Saugat_Circle(centerX, centerY, radius);

        frame.add(panel);
        frame.setSize(800, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

