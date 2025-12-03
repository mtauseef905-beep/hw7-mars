package binary;

public class Const implements Op, Cloneable {

    private double value;

    public Const(double value) {
        this.value = value;
    }

    public double getValue() {
        return value;
    }

    @Override
    public double eval(double[] data) {
        return value;
    }

    @Override
    public String toString() {
        return Double.toString(value);
    }

    @Override
    public Op clone() {
        try {
            return (Op) super.clone();
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }
}
