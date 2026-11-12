import java.awt.*;
import javax.swing.*;

public class LSystem extends JPanel {

    public LSystem() {
        setPreferredSize(new Dimension(1000, 700));
        setBackground(Color.WHITE);
    }

    public void paintComponent(Graphics g) {

        String s = "F";
        for (int i = 0; i < 2; i++) {
            String next = "";
            for (int j = 0; j < s.length(); j++) {
                if (s.charAt(j) == 'F') next = next + "F+F-F";
                else                    next = next + s.charAt(j);
            }
            s = next;
        }

        int n = 1;
        double[] xs = new double[s.length() + 1];
        double[] ys = new double[s.length() + 1];
        double x = 0, y = 0, z = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'F') {
                x = x + Math.cos(z);
                y = y + Math.sin(z);
                xs[n] = x;
                ys[n] = y;
                n++;
            } else if (s.charAt(i) == '+') {
                z = z + 2 * Math.PI / 3;
            } else if (s.charAt(i) == '-') {
                z = z - 2 * Math.PI / 3;
            }
        }

        double minx = 0, maxx = 0, miny = 0, maxy = 0;
        for (int i = 0; i < n; i++) {
            if (xs[i] < minx) minx = xs[i];
            if (xs[i] > maxx) maxx = xs[i];
            if (ys[i] < miny) miny = ys[i];
            if (ys[i] > maxy) maxy = ys[i];
        }


        int W = getWidth();
        int H = getHeight();
        double margin = 30;
        double scale = Math.min((W - 2*margin) / (maxx - minx),
                                (H - 2*margin) / (maxy - miny));

  
        g.setColor(Color.BLACK);
        for (int i = 0; i + 1 < n; i++) {
            int x0 = (int)(margin + (xs[i]     - minx) * scale);
            int y0 = (int)(H - margin - (ys[i]     - miny) * scale);
            int x1 = (int)(margin + (xs[i + 1] - minx) * scale);
            int y1 = (int)(H - margin - (ys[i + 1] - miny) * scale);
            g.drawLine(x0, y0, x1, y1);
        }
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("L-system");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.add(new LSystem());
        f.setSize(1000, 700);
        f.setVisible(true);
    }
}
