package binary;

public class Minus implements BinOp, Cloneable {

    @Override
    public double eval(double left, double right) {
        return left - right;
    }

    @Override
    public double eval(double[] data) {
        throw new UnsupportedOperationException("Node handles array eval for BinOp");
    }

    @Override
    public String toString() {
        return "-";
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


