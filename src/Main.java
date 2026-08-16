import javax.swing.*;
import java.awt.*;


public class Main {

    private static final JFrame frame = new JFrame();
    private static final JPanel panel = new JPanel();
    private static final Graphics2D gr = new Graps2D();

    public static void main(String[] args) {
        frame.setSize(600,600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle("3D Renderer in pure Java");
        panel.setBackground(Color.BLACK);
        panel.paintComponents();
        frame.add(panel);


        frame.setVisible(true);


        //----------------------------------------
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
    }
}