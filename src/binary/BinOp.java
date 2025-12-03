package binary;

public interface BinOp extends Op {
    double eval(double left, double right);

    @Override
    Op clone();
}




