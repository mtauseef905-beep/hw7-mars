package binary;

public interface Op extends Cloneable {
    double eval(double[] data);
    Op clone();
}


