import javax.swing.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.*;

public class Perlin extends JPanel {

    int width = 512;
    int height = 512;
    int[] ARGB;
    int octaves =3;
    int baseOctave = 4;

    static Perlin me = new Perlin();

    Vec[][] vecMap = new Vec[5][5];

    Noise noise = new Noise();

    Shader shader = new Shader();

    ArrayList mapOctaves = new ArrayList <Vec[][]> ();

    double[][] scaledMapValues = new double[width][height];

    BufferedImage rgb_image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

    public static void main (String[] args) throws IOException {

        System.out.print("Perlin.main( ");
        for (int i = 0; i < args.length; i++) {
            System.out.print(args[i] + ", ");
        }
        System.out.println(")");
        me = new Perlin();
        int w = me.width;
        int h = me.height;
        me.init(w, h);

        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(w, h);
        frame.add(me);
        frame.setVisible(true);

        Thread animThread = new Thread() {
            public void run() {
                while (true) {
                    try {
                        Thread.sleep(5);
                        for (int i = 0; i < me.octaves; i++) {
                            me.noise.rotVecMap ((Vec[][]) me.mapOctaves.get(i), 0.05 * (i+1));
                            me.populateScaledMap();
                        }

                        frame.repaint();
                    } catch (Exception e) {

                    }
                }
            }
        };
        animThread.start();

        frame.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
            }

            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {

                }
            }


            @Override
            public void keyReleased(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_M:
                        for (int i = 0; i < me.octaves; i++) {
                            me.mapOctaves.set(i, me.noise.mapGen((i * 2) + me.baseOctave));
                            me.populateScaledMap();
                        }

                }
            }
        });

    }



    public void init(int w, int h) {
        width = w;
        height = h;
        ARGB = new int[width * height];
        int i = 0;
        for (int y = 0; y < height; y++) {
            int red = (y * 255) / (height - 1);
            for (int x = 0; x < width; x++) {
                int green = (x * 255) / (width - 1);
                int blue = 128;
                ARGB[i++] = (red << 16) | (green << 8) | blue;
            }
        }

        for (int j = 0; j < octaves; j++) {
            me.mapOctaves.add(me.noise.mapGen((j * 2) + me.baseOctave));
        }
    }

    public static Perlin get() {
        return me;
    }

    public void paint (Graphics g) {

        g.setColor(Color.white);
        g.clearRect(0, 0, this.getWidth(), this.getHeight());
        g.setColor(Color.black);


        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                int col = shader.topo(
                        scaledMapValues[i][j],
                        0.1,
                        0.05
                        );

                ARGB [(i * width) + j] = col;
             }
        }

        rgb_image.setRGB(0, 0, width, height, ARGB, 0, width);
        g.drawImage(rgb_image, 0, 0, null);
    }

    public void populateScaledMap () {

        double lowvalue = 1;
        double highvalue = 0;
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                double curNoise = fractalPerlin((double) i / (double) width, (double) j / (double) height, octaves,1);
                scaledMapValues[i][j] = curNoise;
                if (curNoise > highvalue) {
                    highvalue = curNoise;
                }
                if (curNoise < lowvalue) {
                    lowvalue = curNoise;
                }
            }
        }

        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                scaledMapValues[i][j] = ((scaledMapValues[i][j] - lowvalue) / (highvalue - lowvalue));
            }
        }
    }

    public double fractalPerlin (double x, double y, int octaves, double amplitude) {
        double mapVal = 0;
        double amp = amplitude;
        double scale = 0;
        for (int i = 0; i < octaves; i++) {
            mapVal += me.noise.noise( (Vec[][])me.mapOctaves.get(i), x, y, amp);
            scale += amp;
            amp /= 2.0;
        }
        mapVal /= scale;
        return mapVal;
    }

    /*public double noiseToLand (double noise, double sea, double beach, double forest) {
        if (noise <= sea) {

        }
    }*/

}
