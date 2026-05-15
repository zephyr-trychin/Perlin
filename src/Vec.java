public class Vec {
    double[] vec = new double[2];
    public Vec() {

    }

    public Vec (double x, double y) {
        vec[0] = x;
        vec[1] = y;
    }

    public void set (double x, double y) {
        vec[0] = x;
        vec[1] = y;
    }
    public static double dotProd(Vec in1, Vec in2) {
        return (in1.vec[0]*in2.vec[0])+
                (in1.vec[1]*in2.vec[1]);
    }

    public static Vec crossProd(Vec in1, Vec in2){
        Vec cross = new Vec();
        cross.vec[0] = (in1.vec[1] * in2.vec[2]) - (in1.vec[2] * in2.vec[1]);
        cross.vec[1] = (in1.vec[2] * in2.vec[0]) - (in1.vec[0] * in2.vec[2]);
        cross.vec[2] = (in1.vec[0] * in2.vec[1]) - (in1.vec[1] * in2.vec[0]);
        return cross;
    }

    public void normalize () {

        double d = vec[0]*vec[0]+vec[1]*vec[1];
        double sqrt = Double.longBitsToDouble( ( ( Double.doubleToLongBits( d )-(1l<<52) )>>1 ) + ( 1l<<61 ) );
        double length = (sqrt + d/sqrt)/2.0;

        vec[0] /= length;
        vec[1] /= length;

    }

}