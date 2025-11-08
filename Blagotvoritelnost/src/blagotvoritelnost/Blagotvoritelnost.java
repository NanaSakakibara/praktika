package blagotvoritelnost;
import java.awt.Graphics;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
/**
 *
 * @author Lebedeva Anna
 */
public class Blagotvoritelnost extends JFrame {
    private static Blagotvoritelnost goj_goj;
    private static long last_frame_time;
    private static float drop_v = 200;
    private static int score = 0;
    private static int is_drop = 2;
    private static int drop_top = 2;
    private static int drop_left = 2;
    private static int end = 2;

    public static void main(String[] args) {
        goj_goj = new Blagotvoritelnost();
	goj_goj.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
	goj_goj.setLocation(200,50);
	goj_goj.setSize(900, 600);
	goj_goj.setResizable(false);
        BlagoField blago_field = new BlagoField();
        goj_goj.add(blago_field);
	goj_goj.setVisible(true);
        last_frame_time = System.nanoTime();
    }
    public static void onRepaint(Graphics g){
        long current_time = System.nanoTime();
        float delt_time = (current_time - last_frame_time) * 0.000000001f;
        last_frame_time = current_time;
    }
    
    public static class BlagoField extends JPanel {
        @Override
        protected void paintComponent(Graphics g){
            
                super.paintComponent(g);
                onRepaint(g);
                repaint();
        }
        if (is_drop 2){
            drop_top = -100;
            drop_left = (int) (Math.random() * (blago_field.getWidth() - end.getWidth(null)));
            drop_v = drop_v + 10;
            score
    }
    }

}
