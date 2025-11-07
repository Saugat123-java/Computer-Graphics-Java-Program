import java.awt.*; 
import java.util.Scanner; 

public class Saugat_Reflection_on_X extends Frame { 
    // Original triangle points
    int Sau_x1, Sau_y1, Sau_x2, Sau_y2, Sau_x3, Sau_y3; 

    // Reflected triangle points
    int Sau_x1Ref, Sau_y1Ref, Sau_x2Ref, Sau_y2Ref, Sau_x3Ref, Sau_y3Ref; 

    public Saugat_Reflection_on_X() { 
        Scanner Sau_s = new Scanner(System.in); 

        // Input original triangle vertices
        System.out.print("Enter x1: ");
        Sau_x1 = Sau_s.nextInt(); 
        System.out.print("Enter y1: ");
        Sau_y1 = Sau_s.nextInt(); 
        System.out.print("Enter x2: ");
        Sau_x2 = Sau_s.nextInt(); 
        System.out.print("Enter y2: ");
        Sau_y2 = Sau_s.nextInt(); 
        System.out.print("Enter x3: ");
        Sau_x3 = Sau_s.nextInt(); 
        System.out.print("Enter y3: ");
        Sau_y3 = Sau_s.nextInt(); 

        // Reflection over X-axis: negate the y-values
        Sau_x1Ref = Sau_x1; 
        Sau_y1Ref = -Sau_y1; 
        Sau_x2Ref = Sau_x2; 
        Sau_y2Ref = -Sau_y2; 
        Sau_x3Ref = Sau_x3; 
        Sau_y3Ref = -Sau_y3; 

        // Set up the frame
        this.setTitle("Saugat Reflection of Triangle Across X-Axis"); 
        this.setBounds(100, 100, 800, 800); 
        this.setVisible(true); 
    } 

    @Override 
    public void paint(Graphics Sau_g) { 
        // Draw original triangle
        Sau_g.setColor(Color.BLUE);
        Sau_g.drawPolygon(
            new int[]{Sau_x1 + 400, Sau_x2 + 400, Sau_x3 + 400}, 
            new int[]{Sau_y1 + 400, Sau_y2 + 400, Sau_y3 + 400}, 3
        ); 
        Sau_g.drawString("Original Triangle", Sau_x1 + 400, Sau_y1 + 400); 

        // Draw reflected triangle
        Sau_g.setColor(Color.RED);
        Sau_g.drawPolygon(
            new int[]{Sau_x1Ref + 400, Sau_x2Ref + 400, Sau_x3Ref + 400}, 
            new int[]{Sau_y1Ref + 400, Sau_y2Ref + 400, Sau_y3Ref + 400}, 3
        ); 
        Sau_g.drawString("Reflected Triangle", Sau_x1Ref + 400, Sau_y1Ref + 400); 

        // Draw coordinate axes
        Sau_g.setColor(Color.BLACK); 
        Sau_g.drawLine(0, 400, 800, 400); // X-axis 
        Sau_g.drawLine(400, 0, 400, 800); // Y-axis 
    } 

    public static void main(String[] Sau_args) { 
        new Saugat_Reflection_on_X(); 
    } 
}
