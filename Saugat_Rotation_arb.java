import java.awt.*;
import java.util.Scanner;
import javax.swing.*;

public class Saugat_Rotation_arb extends JPanel {
    private int[][] originalCube = new int[8][2];
    private int[][] rotatedCube = new int[8][2];

    public Saugat_Rotation_arb(int[][] vertices, double angleDegrees, int a, int b) {
        for (int i = 0; i < 8; i++) {
            originalCube[i][0] = vertices[i][0];
            originalCube[i][1] = vertices[i][1];
        }
        for (int i = 0; i < 8; i++) {
            rotatedCube[i] = rotatePoint(vertices[i], angleDegrees, a, b);
        }
    }

    private int[] rotatePoint(int[] point, double angleDegrees, int a, int b) {
        double angleRad = Math.toRadians(-angleDegrees);
        int x = point[0];
        int y = point[1];
        double x1 = x - a;
        double y1 = y - b;

        double xr = x1 * Math.cos(angleRad) - y1 * Math.sin(angleRad);
        double yr = x1 * Math.sin(angleRad) + y1 * Math.cos(angleRad);

        int xFinal = (int) Math.round(xr + a);
        int yFinal = (int) Math.round(yr + b);

        return new int[]{xFinal, yFinal};
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int width = getWidth();
        int height = getHeight();

        g.setColor(Color.GRAY);
        g.drawLine(0, height / 2, width, height / 2);
        g.drawLine(width / 2, 0, width / 2, height);

        int xOffset = width / 2;

        drawCube(g, originalCube, Color.BLACK, "Before Rotation", "CUBE 1", xOffset);
        drawCube(g, rotatedCube, new Color(200, 100, 0), "After Rotation", "CUBE 2", xOffset);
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
        g.drawString(name, cube[3][0] + xOffset, flipY(cube[3][1]) + 60);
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
        Scanner sc = new Scanner(System.in);
        int[][] vertices = new int[8][2];

        System.out.println("Enter 8 vertices of the cube (2D points x y):");
        for (int i = 0; i < 8; i++) {
            System.out.print("Vertex " + (i + 1) + ": ");
            vertices[i][0] = sc.nextInt();
            vertices[i][1] = sc.nextInt();
        }

        System.out.print("Enter rotation angle (degrees, positive=CCW, negative=CW): ");
        double angle = sc.nextDouble();

        System.out.print("Enter arbitrary point x (a): ");
        int a = sc.nextInt();

        System.out.print("Enter arbitrary point y (b): ");
        int b = sc.nextInt();

        JFrame frame = new JFrame("Saugat 3D Cube Rotation about Arbitrary Point");
        frame.add(new Saugat_Rotation_arb(vertices, angle, a, b));
        frame.setSize(1200, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

