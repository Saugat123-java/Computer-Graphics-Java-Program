import java.awt.*;
import java.util.Scanner;
import javax.swing.*;

public class Saugat_3D_Rotation extends JPanel {
    private int[][] saugat_cube1 = new int[8][2];
    private int[][] saugat_cube2 = new int[8][2];

    public Saugat_3D_Rotation(int[][] vertices, double rotationAngleDegrees) {
        for (int i = 0; i < 8; i++) {
            saugat_cube1[i][0] = vertices[i][0];
            saugat_cube1[i][1] = vertices[i][1];
        }
        for (int i = 0; i < 8; i++) {
            saugat_cube2[i] = saugat_rotatePoint(vertices[i], rotationAngleDegrees);
        }
    }

    private int[] saugat_rotatePoint(int[] point, double angleDegrees) {
        double angleRad = Math.toRadians(-angleDegrees);
        int x = point[0];
        int y = point[1];

        int xr = (int) Math.round(x * Math.cos(angleRad) - y * Math.sin(angleRad));
        int yr = (int) Math.round(x * Math.sin(angleRad) + y * Math.cos(angleRad));
        return new int[]{xr, yr};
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

        saugat_drawCube(g, saugat_cube1, Color.BLACK, "Before Rotation", "CUBE 1", xOffset);
        saugat_drawCube(g, saugat_cube2, new Color(150, 75, 0), "After Rotation", "Cube 2", xOffset);
    }

    private void saugat_drawCube(Graphics g, int[][] cube, Color edgeColor, String label, String name, int xOffset) {
        g.setColor(edgeColor);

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
        g.drawLine(cube[i][0] + xOffset, flipY(cube[i][1]), cube[j][0] + xOffset, flipY(cube[j][1]));
    }

    private int flipY(int y) {
        return getHeight() / 2 - y;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] vertices = new int[8][2];

        System.out.println("Enter 8 vertices of the cube (2D points x y):");
        for (int i = 0; i < 8; i++) {
            System.out.print("Vertex " + (i + 1) + ": ");
            vertices[i][0] = scanner.nextInt();
            vertices[i][1] = scanner.nextInt();
        }

        System.out.print("Enter rotation angle (degrees, positive=CCW, negative=CW): ");
        double rotationAngle = scanner.nextDouble();

        JFrame frame = new JFrame("2D Cube Rotation - Saugat");
        Saugat_3D_Rotation panel = new Saugat_3D_Rotation(vertices, rotationAngle);
        frame.add(panel);
        frame.setSize(1200, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
