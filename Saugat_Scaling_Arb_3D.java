import java.awt.*;
import java.util.Scanner;
import javax.swing.*;

public class Saugat_Scaling_Arb_3D extends JPanel {
    private int[][] saugat_originalCube = new int[8][2];
    private int[][] saugat_scaledCube = new int[8][2];

    public Saugat_Scaling_Arb_3D(int[][] vertices, double sx, double sy, int a, int b) {
        for (int i = 0; i < 8; i++) {
            saugat_originalCube[i][0] = vertices[i][0];
            saugat_originalCube[i][1] = vertices[i][1];
        }

        for (int i = 0; i < 8; i++) {
            saugat_scaledCube[i][0] = (int) Math.round((vertices[i][0] - a) * sx + a);
            saugat_scaledCube[i][1] = (int) Math.round((vertices[i][1] - b) * sy + b);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int width = getWidth();
        int height = getHeight();

        g.setColor(Color.GRAY);
        g.drawLine(0, height / 2, width, height / 2);  // X-axis
        g.drawLine(width / 2, 0, width / 2, height);   // Y-axis

        int xOffset = width / 2;

        drawCube(g, saugat_originalCube, Color.BLACK, "Before Scaling", "Cube 1", xOffset);
        drawCube(g, saugat_scaledCube, new Color(0, 128, 255), "After Scaling", "Cube 2", xOffset);
    }

    private void drawCube(Graphics g, int[][] cube, Color color, String label, String name, int xOffset) {
        g.setColor(color);

        drawLine(g, cube, 0, 1, xOffset);
        drawLine(g, cube, 1, 2, xOffset);
        drawLine(g, cube, 2, 3, xOffset);
        drawLine(g, cube, 3, 0, xOffset);

        drawLine(g, cube, 4, 5, xOffset);
        drawLine(g, cube, 5, 6, xOffset);
        drawLine(g, cube, 6, 7, xOffset);
        drawLine(g, cube, 7, 4, xOffset);

        for (int i = 0; i < 4; i++) {
            drawLine(g, cube, i, i + 4, xOffset);
        }

        for (int i = 0; i < 8; i++) {
            g.fillOval(cube[i][0] + xOffset - 4, flipY(cube[i][1]) - 4, 8, 8);
        }

        g.setFont(new Font("Arial", Font.PLAIN, 14));
        g.drawString(label, cube[0][0] + xOffset - 20, flipY(cube[0][1]) - 20);
        g.setFont(new Font("Arial", Font.BOLD, 16));
    }

    private void drawLine(Graphics g, int[][] cube, int i, int j, int xOffset) {
        g.drawLine(
            cube[i][0] + xOffset, flipY(cube[i][1]),
            cube[j][0] + xOffset, flipY(cube[j][1])
        );
    }

    private int flipY(int y) {
        return getHeight() / 2 - y;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] saugat_vertices = new int[8][2];

        System.out.println("Enter 8 vertices of the cube:");
        for (int i = 0; i < 8; i++) {
            System.out.print("Vertex " + (i + 1) + ": ");
            saugat_vertices[i][0] = scanner.nextInt();
            saugat_vertices[i][1] = scanner.nextInt();
        }

        System.out.print("Enter scaling factor in x (sx): ");
        double sx = scanner.nextDouble();

        System.out.print("Enter scaling factor in y (sy): ");
        double sy = scanner.nextDouble();

        System.out.print("Enter arbitrary point x (a): ");
        int a = scanner.nextInt();

        System.out.print("Enter arbitrary point y (b): ");
        int b = scanner.nextInt();

        JFrame frame = new JFrame("Saugat 3D Cube Scaling about Arbitrary Point");
        frame.add(new Saugat_Scaling_Arb_3D(saugat_vertices, sx, sy, a, b));
        frame.setSize(1200, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
