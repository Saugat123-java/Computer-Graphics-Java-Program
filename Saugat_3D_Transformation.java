import java.awt.*;
import java.util.Scanner;
import javax.swing.*;

public class Saugat_3D_Transformation extends JPanel {
    private int[][] saugat_cube1 = new int[8][2];
    private int[][] saugat_cube2 = new int[8][2];

    public Saugat_3D_Transformation(int[][] saugat_vertices, int saugat_tx, int saugat_ty) {
        for (int i = 0; i < 8; i++) {
            saugat_cube1[i] = saugat_vertices[i];
            saugat_cube2[i][0] = saugat_vertices[i][0] + saugat_tx;
            saugat_cube2[i][1] = saugat_vertices[i][1] + saugat_ty;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int width = getWidth();
        int height = getHeight();

        g.setColor(Color.GRAY);
        g.drawLine(0, height / 2, width, height / 2);       // X-axis
        g.drawLine(width / 2, 0, width / 2, height);        // Y-axis

        int xOffset = width / 2;
        int yOffset = height / 2;

        drawCube(g, saugat_cube1, Color.BLACK, "Before Translation", "Cube 1", xOffset, yOffset);
        drawCube(g, saugat_cube2, new Color(150, 75, 0), "After Translation", "Cube 2", xOffset, yOffset);
    }

    private void drawCube(Graphics g, int[][] cube, Color edgeColor, String label, String name, int xOffset, int yOffset) {
        g.setColor(edgeColor);

        // Draw edges
        drawLine(g, cube, 0, 1, xOffset, yOffset);
        drawLine(g, cube, 1, 2, xOffset, yOffset);
        drawLine(g, cube, 2, 3, xOffset, yOffset);
        drawLine(g, cube, 3, 0, xOffset, yOffset);

        drawLine(g, cube, 4, 5, xOffset, yOffset);
        drawLine(g, cube, 5, 6, xOffset, yOffset);
        drawLine(g, cube, 6, 7, xOffset, yOffset);
        drawLine(g, cube, 7, 4, xOffset, yOffset);

        for (int i = 0; i < 4; i++) {
            drawLine(g, cube, i, i + 4, xOffset, yOffset);
        }

        // Draw vertices
        for (int i = 0; i < 8; i++) {
            g.fillOval(cube[i][0] + xOffset - 4, flipY(cube[i][1]) - 4, 8, 8);
        }

        g.setFont(new Font("Arial", Font.PLAIN, 14));
        g.drawString(label, cube[0][0] + xOffset - 20, flipY(cube[0][1]) - 20);
    }

    private void drawLine(Graphics g, int[][] cube, int i, int j, int xOffset, int yOffset) {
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

        System.out.print("Enter translation in x (tx): ");
        int saugat_tx = scanner.nextInt();
        System.out.print("Enter translation in y (ty): ");
        int saugat_ty = scanner.nextInt();

        JFrame frame = new JFrame("Saugat 3D Cube Translation");
        Saugat_3D_Transformation panel = new Saugat_3D_Transformation(saugat_vertices, saugat_tx, saugat_ty);
        frame.add(panel);
        frame.setSize(1200, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

