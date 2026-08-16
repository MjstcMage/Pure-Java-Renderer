import javax.swing.*;
import java.awt.*;


public class Main {

    private static final JFrame frame = new JFrame();
    private static final JSlider slider_x = new JSlider();
    private static final JSlider slider_y = new JSlider();
    private static final JPanel panel = new JPanel();
    private static final Graphics2D gr = new Graphics2D();

    public static void main(String[] args) {
        frame.setSize(600,600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle("3D Renderer in pure Java");
        panel.setBackground(Color.BLACK);

        slider_x.setMaximum(360);
        slider_x.setMaximum(0);
        slider_x.
        slider_x.addChangeListener();

        frame.add(slider_x);
        frame.add(panel);



        frame.setVisible(true);


        //----------------------------------------
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
    }

    public void paintComponents(Graphics g){

    }
}