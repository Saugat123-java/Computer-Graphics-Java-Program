import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class Saugat_BoundaryFill extends JPanel {
    private int[][] pixels;
    private final int width = 800;
    private final int height = 800;
    public final int cellSize = 10;

    private int saugat_rectX, saugat_rectY, saugat_rectWidth, saugat_rectHeight;

    public Saugat_BoundaryFill(int rectX, int rectY, int rectWidth, int rectHeight) {
        int rows = height / cellSize;
        int cols = width / cellSize;
        pixels = new int[rows][cols];

        this.saugat_rectX = rectX / cellSize;
        this.saugat_rectY = rectY / cellSize;
        this.saugat_rectWidth = rectWidth / cellSize;
        this.saugat_rectHeight = rectHeight / cellSize;

        drawRectangleBorder();

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = e.getX() / cellSize;
                int y = e.getY() / cellSize;
                if (x >= 0 && x < cols && y >= 0 && y < rows) {
                    boundaryFill8(x, y, 2, 1); // Fill from white (0) to red (2), black (1) as boundary
                    repaint();
                }
            }
        });
    }

    private void drawRectangleBorder() {
        // Draw top and bottom borders
        for (int i = saugat_rectX; i < saugat_rectX + saugat_rectWidth; i++) {
            pixels[saugat_rectY][i] = 1; // Top border
            pixels[saugat_rectY + saugat_rectHeight - 1][i] = 1; // Bottom border
        }
        // Draw left and right borders
        for (int i = saugat_rectY; i < saugat_rectY + saugat_rectHeight; i++) {
            pixels[i][saugat_rectX] = 1; // Left border
            pixels[i][saugat_rectX + saugat_rectWidth - 1] = 1; // Right border
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int i = 0; i < pixels.length; i++) {
            for (int j = 0; j < pixels[i].length; j++) {
                if (pixels[i][j] == 0) {
                    g.setColor(Color.WHITE); // White cell
                } else if (pixels[i][j] == 1) {
                    g.setColor(Color.BLACK); // Black border
                } else if (pixels[i][j] == 2) {
                    g.setColor(Color.RED); // Filled cell
                }
                g.fillRect(j * cellSize, i * cellSize, cellSize, cellSize);
                g.setColor(Color.GRAY); // Grid lines
                g.drawRect(j * cellSize, i * cellSize, cellSize, cellSize);
            }
        }
    }

    private void boundaryFill8(int x, int y, int fillColor, int boundaryColor) {
        if (x < 0 || x >= pixels[0].length || y < 0 || y >= pixels.length) return;
        if (pixels[y][x] == boundaryColor || pixels[y][x] == fillColor) return;

        pixels[y][x] = fillColor;

        // 8-connected fill
        boundaryFill8(x + 1, y, fillColor, boundaryColor);     // Right
        boundaryFill8(x - 1, y, fillColor, boundaryColor);     // Left
        boundaryFill8(x, y + 1, fillColor, boundaryColor);     // Down
        boundaryFill8(x, y - 1, fillColor, boundaryColor);     // Up
        boundaryFill8(x + 1, y + 1, fillColor, boundaryColor); // Bottom-right
        boundaryFill8(x - 1, y - 1, fillColor, boundaryColor); // Top-left
        boundaryFill8(x + 1, y - 1, fillColor, boundaryColor); // Top-right
        boundaryFill8(x - 1, y + 1, fillColor, boundaryColor); // Bottom-left
    }

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.print("Enter the top-left corner of the rectangle (x y): ");
        int saugat_rectX = scanner.nextInt();
        int saugat_rectY = scanner.nextInt();

        System.out.print("Enter the width and height of the rectangle: ");
        int saugat_rectWidth = scanner.nextInt();
        int saugat_rectHeight = scanner.nextInt();

        JFrame frame = new JFrame("Saugat Boundary Fill Algorithm with Rectangle");
        Saugat_BoundaryFill panel = new Saugat_BoundaryFill(saugat_rectX, saugat_rectY, saugat_rectWidth, saugat_rectHeight);
        frame.add(panel);
        frame.setSize(800, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
