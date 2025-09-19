import java.lang.Math;

public class Noise {

    Vec vec = new Vec ();

    public Vec [][] mapGen (int frequency) {
        Vec [][] map = new Vec [frequency][frequency];

        double angle;
        for (int i = 0; i < frequency; i++) {
            for (int j = 0; j < frequency; j++) {
                angle = Math.random() * 2.0 * Math.PI;
                map[i][j] = new Vec( Math.cos(angle), Math.sin(angle));
                map[i][j].normalize();
            }
        }
        return map;
    }

    public double noise (Vec[][] vecMap, double x1, double y1, double amplitude) {

        double x = x1 * (double)(vecMap.length - 1);
        double y = y1 * (double)(vecMap.length - 1);

        Vec v00 = vecMap [(int)Math.floor(x)][(int)Math.floor(y)];
        Vec v01 = vecMap [(int)Math.floor(x)][(int)Math.ceil(y)];
        Vec v02 = vecMap [(int)Math.ceil(x)][(int)Math.ceil(y)];
        Vec v03 = vecMap [(int)Math.ceil(x)][(int)Math.floor(y)];

        Vec v10 = new Vec(x - Math.floor(x), y - Math.floor(y));
        Vec v11 = new Vec(x - Math.floor(x), y - Math.ceil(y));
        Vec v12 = new Vec(x - Math.ceil(x), y - Math.ceil(y));
        Vec v13 = new Vec(x - Math.ceil(x), y - Math.floor(y));

        v10.normalize();
        v11.normalize();
        v12.normalize();
        v13.normalize();

        double temp1 = lerp (
                Vec.dotProd(v00, v10),
                Vec.dotProd(v01, v11),
                (y - (int)y)
        );

        double temp2 = lerp (
                Vec.dotProd(v03, v13),
                Vec.dotProd(v02, v12),
                (y - (int)y)
        );

        double temp3 = lerp (
                temp1,
                temp2,
                (x - (int)x)
        );

        return amplitude * ((temp3/2.0) + 0.5);
    }

    public double lerp (double in1, double in2, double amt) {
        return in1 + ((in2-in1) * fade(amt));
    }

    public double fade (double t) {
        return t * t * t * (t * (t * 6 - 15) + 10);
    }

    public void rotVec (Vec v, double angle) {
        double newX = v.vec[0] * Math.cos(angle) - v.vec[1] * Math.sin(angle);
        double newY = v.vec[0] * Math.sin(angle) + v.vec[1] * Math.cos(angle);
        v.vec[0] = newX;
        v.vec[1] = newY;
    }

    public void rotVecMap (Vec[][] vecMap, double angle) {
        for (int i = 0; i < vecMap.length; i++) {
            for (int j = 0; j < vecMap[0].length; j++) {
                rotVec(vecMap[i][j], angle);
            }
        }

    }


}
