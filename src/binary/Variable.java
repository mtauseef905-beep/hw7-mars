package binary;

public class Variable implements Op, Cloneable {

    private int index;

    public Variable(int index) {
        this.index = index;
    }

    public int getIndex() {
        return index;
    }

    @Override
    public double eval(double[] data) {
        return data[index];
    }

    @Override
    public String toString() {
        return "x" + index;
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
