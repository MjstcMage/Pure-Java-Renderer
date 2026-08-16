import javax.swing.*;
import java.awt.*;

public class RendererPanel extends JPanel {

    @Override
    public void paintComponents(Graphics g){
        super.paintComponents(g); //Call the original JPanel function for setup. My own changes below

        Graphics2D gr = (Graphics2D) g; //Typecast to Graphics2D since it extends JPanel and thus includes more functions

        //gr.setColor(Color.BLACK);
        //gr.fillRect(0,0,getWidth(),getHeight());
        //NOTE: The above to

        //rest of the renderer code
    }
}
