import java.lang.Math;

public class Noise {

    Vec v10 = new Vec();
    Vec v11 = new Vec();
    Vec v12 = new Vec();
    Vec v13 = new Vec();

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

        int fX = (int)x;
        int fY = (int)y;
        int cX = (int)(x + 1.0);
        int cY = (int)(y + 1.0);

        Vec v00 = vecMap [fX][fY]; // floor = (int)x
        Vec v01 = vecMap [fX][cY]; // ceil = (int)(x+1.0)
        Vec v02 = vecMap [cX][cY];
        Vec v03 = vecMap [cX][fY];

        v10.set(fX, fY);
        v11.set(fX, cY);
        v12.set(cX, cY);
        v13.set(cX, fY);

        v10.normalize();
        v11.normalize();
        v12.normalize();
        v13.normalize();

        double temp1 = slerp(
                Vec.dotProd(v00, v10),
                Vec.dotProd(v01, v11),
                (y - (int)y)
        );

        double temp2 = slerp(
                Vec.dotProd(v03, v13),
                Vec.dotProd(v02, v12),
                (y - (int)y)
        );

        double temp3 = slerp(
                temp1,
                temp2,
                (x - (int)x)
        );

        return amplitude * ((temp3/2.0) + 0.5);
    }

    public double slerp(double in1, double in2, double amt) {
        return in1 + ((in2-in1) * fade(amt));
    }

    public double lerp(double in1, double in2, double amt) {
        return in1 + ((in2 - in1) * amt);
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
