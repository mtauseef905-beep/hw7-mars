package binary;

public interface UnOp extends Op {
    double eval(double value);
    Op clone();
}




