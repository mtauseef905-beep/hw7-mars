package binary;

public class Divide implements BinOp, Cloneable {

    @Override
    public double eval(double left, double right) {
        if (Math.abs(right) < 0.0001) return 1.0;
        return left / right;
    }

    @Override
    public double eval(double[] data) {
        throw new UnsupportedOperationException("Node handles array eval for BinOp");
    }

    @Override
    public String toString() {
        return "/";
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

