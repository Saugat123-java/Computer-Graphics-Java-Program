import java.awt.*;
import java.util.Scanner;
import javax.swing.*;

public class Saugat_Shearing_X extends JPanel {
    private int[][] originalCube = new int[8][2];
    private int[][] shearedCube = new int[8][2];

    public Saugat_Shearing_X(int[][] vertices, double shx) {
        // Store original and apply shearing in X
        for (int i = 0; i < 8; i++) {
            originalCube[i][0] = vertices[i][0];
            originalCube[i][1] = vertices[i][1];

            shearedCube[i][0] = (int) Math.round(vertices[i][0] + shx * vertices[i][1]);
            shearedCube[i][1] = vertices[i][1];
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

        // Draw original and sheared cubes
        drawCube(g, originalCube, Color.BLACK, "Original Cube", "CUBE 1", xOffset);
        drawCube(g, shearedCube, Color.ORANGE, "Sheared in X", "CUBE SX", xOffset);
    }

    private void drawCube(Graphics g, int[][] cube, Color color, String label, String name, int xOffset) {
        g.setColor(color);

        // Front and back faces
        drawLine(g, cube, 0, 1, xOffset);
        drawLine(g, cube, 1, 2, xOffset);
        drawLine(g, cube, 2, 3, xOffset);
        drawLine(g, cube, 3, 0, xOffset);

        drawLine(g, cube, 4, 5, xOffset);
        drawLine(g, cube, 5, 6, xOffset);
        drawLine(g, cube, 6, 7, xOffset);
        drawLine(g, cube, 7, 4, xOffset);

        // Vertical lines
        for (int i = 0; i < 4; i++) {
            drawLine(g, cube, i, i + 4, xOffset);
        }

        // Draw vertices
        for (int i = 0; i < 8; i++) {
            g.fillOval(
                cube[i][0] + xOffset - 4,
                flipY(cube[i][1]) - 4,
                8, 8
            );
        }

        // Draw labels
        g.setFont(new Font("Arial", Font.PLAIN, 14));
        g.drawString(label,
            cube[0][0] + xOffset - 20,
            flipY(cube[0][1]) - 20);

        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString(name,
            cube[3][0] + xOffset,
            flipY(cube[3][1]) + 60);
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

        System.out.println("Enter 8 vertices of the cube (x y):");
        for (int i = 0; i < 8; i++) {
            System.out.print("Vertex " + (i + 1) + ": ");
            vertices[i][0] = sc.nextInt();
            vertices[i][1] = sc.nextInt();
        }

        System.out.print("Enter shearing factor in X (shx): ");
        double shx = sc.nextDouble();

        JFrame frame = new JFrame("Saugat 3D Cube Shearing in X Direction");
        frame.add(new Saugat_Shearing_X(vertices, shx));
        frame.setSize(1200, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
