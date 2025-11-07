import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class Saugat_Floodfill extends JPanel {
    private int[][] pixels; // 2D array to represent the canvas
    private final int width = 800;   // Canvas width
    private final int height = 800;  // Canvas height
    public final int cellSize = 10;  // Size of each cell in the grid

    private int saugat_rectX, saugat_rectY, saugat_rectWidth, saugat_rectHeight;

    public Saugat_Floodfill(int rectX, int rectY, int rectWidth, int rectHeight) {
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
                    floodFill(x, y, 0, 2); // Fill from white (0) to red (2)
                    repaint();
                }
            }
        });
    }

    private void drawRectangleBorder() {
        for (int i = saugat_rectX; i < saugat_rectX + saugat_rectWidth; i++) {
            pixels[saugat_rectY][i] = 1; // Top border
            pixels[saugat_rectY + saugat_rectHeight - 1][i] = 1; // Bottom border
        }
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
                g.setColor(Color.GRAY);
                g.drawRect(j * cellSize, i * cellSize, cellSize, cellSize);
            }
        }
    }

    private void floodFill(int x, int y, int targetColor, int replacementColor) {
        if (x < 0 || x >= pixels[0].length || y < 0 || y >= pixels.length) return; // Out of bounds
        if (pixels[y][x] != targetColor) return; // Not the target color
        if (pixels[y][x] == replacementColor) return; // Already filled

        pixels[y][x] = replacementColor;

        floodFill(x + 1, y, targetColor, replacementColor); // Right
        floodFill(x - 1, y, targetColor, replacementColor); // Left
        floodFill(x, y + 1, targetColor, replacementColor); // Down
        floodFill(x, y - 1, targetColor, replacementColor); // Up
    }

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.print("Enter the top-left corner of the rectangle (x y): ");
        int saugat_rectX = scanner.nextInt();
        int saugat_rectY = scanner.nextInt();

        System.out.print("Enter the width and height of the rectangle: ");
        int saugat_rectWidth = scanner.nextInt();
        int saugat_rectHeight = scanner.nextInt();

        JFrame frame = new JFrame("Saugat Flood Fill Algorithm with Rectangle");
        Saugat_Floodfill panel = new Saugat_Floodfill(saugat_rectX, saugat_rectY, saugat_rectWidth, saugat_rectHeight);
        frame.add(panel);
        frame.setSize(800, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        try {
            Thread.sleep(10000); // Delay for visual click or animation
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        int fillX = (saugat_rectX + saugat_rectWidth / 2) / panel.cellSize;
        int fillY = (saugat_rectY + saugat_rectHeight / 2) / panel.cellSize;
        panel.floodFill(fillX, fillY, 0, 2); // Fill the area inside rectangle
        panel.repaint();
    }
}
