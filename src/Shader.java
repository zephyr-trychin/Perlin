import java.lang.Math;

public class Shader {

    Noise noise = new Noise();

    public int grayscale (double noise) {
        int col = (int) (255.0 * noise);
        return (col << 16) | (col << 8) | (col);
    }

    public int zeroLine (double noise, double width) {
        if (Math.abs(noise-0.5) < width) {
            return 0x000000;
        } else {
            return 0xFFFFFF;
        }
    }

    public int duotone (double noise, double cutoff) {
        if (noise < cutoff) {
            return 0x880088;
        } else {
            return 0x00AA00;
        }
    }

    public int map (double noise, double beach, double forest, double mountain) {
        if (noise < beach) {
            return (int)(noise * 255.0);
        } else if (noise < forest) {
            return 0xE5CCAF;
        } else if (noise < mountain) {
            return ((int)((noise) * 192.0)) << 8;
        } else {
            return (int)(noise * 128.0) << 16 | (int)(noise * 128.0) <<8 | (int)(noise * 128.0);
        }
    }

    public int topo (double noise, double spacing, double width) {
        try {
            if (noise == 0) {
                return 0x000000;
            } else {
                if (noise % spacing < width) {
                    return 0x000000;
                } else {
                    return 0xFFFFFF;
                }
            }
        } catch (Exception e) {
            System.out.println(e);
            return 0;
        }
    }
}
