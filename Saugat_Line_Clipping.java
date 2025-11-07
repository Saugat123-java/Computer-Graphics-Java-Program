import java.awt.*;
import java.awt.event.*;
import java.util.Scanner;
import javax.swing.*;

public class Saugat_Line_Clipping extends JPanel {
    private int xmin, ymin, xmax, ymax;
    private int x1, y1, x2, y2;
    private int cx1, cy1, cx2, cy2;
    private boolean clipped = false;
    private boolean showClipped = false;

    public Saugat_Line_Clipping(int xmin, int ymin, int xmax, int ymax, int x1, int y1, int x2, int y2) {
        this.xmin = xmin;
        this.ymin = ymin;
        this.xmax = xmax;
        this.ymax = ymax;
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;

        // Perform clipping
        clipped = cohenSutherlandClip();

        // Toggle view on mouse click
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                showClipped = !showClipped;
                repaint();
            }
        });
    }

    // Region codes
    private static final int INSIDE = 0; // 0000
    private static final int LEFT = 1;   // 0001
    private static final int RIGHT = 2;  // 0010
    private static final int BOTTOM = 4; // 0100
    private static final int TOP = 8;    // 1000

    private int computeOutCode(int x, int y) {
        int code = INSIDE;
        if (x < xmin) code |= LEFT;
        else if (x > xmax) code |= RIGHT;
        if (y < ymin) code |= BOTTOM;
        else if (y > ymax) code |= TOP;
        return code;
    }

    private boolean cohenSutherlandClip() {
        int x0 = x1, y0 = y1;
        int x1_ = x2, y1_ = y2;

        int outcode0 = computeOutCode(x0, y0);
        int outcode1 = computeOutCode(x1_, y1_);

        boolean accept = false;

        while (true) {
            if ((outcode0 | outcode1) == 0) {
                // Both points inside
                accept = true;
                break;
            } else if ((outcode0 & outcode1) != 0) {
                // Both points share outside region
                break;
            } else {
                int outcodeOut = (outcode0 != 0) ? outcode0 : outcode1;
                int x = 0, y = 0;

                if ((outcodeOut & TOP) != 0) {
                    x = x0 + (x1_ - x0) * (ymax - y0) / (y1_ - y0);
                    y = ymax;
                } else if ((outcodeOut & BOTTOM) != 0) {
                    x = x0 + (x1_ - x0) * (ymin - y0) / (y1_ - y0);
                    y = ymin;
                } else if ((outcodeOut & RIGHT) != 0) {
                    y = y0 + (y1_ - y0) * (xmax - x0) / (x1_ - x0);
                    x = xmax;
                } else if ((outcodeOut & LEFT) != 0) {
                    y = y0 + (y1_ - y0) * (xmin - x0) / (x1_ - x0);
                    x = xmin;
                }

                // Replace point outside with intersection
                if (outcodeOut == outcode0) {
                    x0 = x;
                    y0 = y;
                    outcode0 = computeOutCode(x0, y0);
                } else {
                    x1_ = x;
                    y1_ = y;
                    outcode1 = computeOutCode(x1_, y1_);
                }
            }
        }

        if (accept) {
            cx1 = x0; cy1 = y0;
            cx2 = x1_; cy2 = y1_;
            return true;
        }
        return false;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw clipping window (rectangle)
        g.setColor(Color.BLUE);
        g.drawRect(xmin, getHeight() - ymax, xmax - xmin, ymax - ymin);

        if (!showClipped) {
            // Original line (gray)
            g.setColor(Color.GRAY);
            g.drawLine(x1, getHeight() - y1, x2, getHeight() - y2);
            g.setColor(Color.BLACK);
            g.drawString("Before Clipping (Click to see After Clipping)", 20, 20);
        } else {
            if (clipped) {
                // Clipped line (red)
                g.setColor(Color.RED);
                g.drawLine(cx1, getHeight() - cy1, cx2, getHeight() - cy2);
                g.setColor(Color.BLACK);
                g.drawString("After Clipping (Click to see Before Clipping)", 20, 20);
            } else {
                // Line is outside the window
                g.setColor(Color.RED);
                g.drawString("Line is completely outside (Click to see Before Clipping)", 20, 20);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter window (xmin ymin xmax ymax):");
        int xmin = sc.nextInt();
        int ymin = sc.nextInt();
        int xmax = sc.nextInt();
        int ymax = sc.nextInt();

        System.out.println("Enter line endpoints (x1 y1 x2 y2):");
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();

        JFrame frame = new JFrame("Saugat Line Clipping - Cohen Sutherland");
        frame.add(new Saugat_Line_Clipping(xmin, ymin, xmax, ymax, x1, y1, x2, y2));
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

