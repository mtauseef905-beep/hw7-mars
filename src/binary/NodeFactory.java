package binary;

import java.util.Random;

public class NodeFactory {

    private BinOp[] ops;
    private int numVars;

    public NodeFactory(BinOp[] ops, int numVars) {
        this.ops = ops;
        this.numVars = numVars;
    }

    public Node getOperator(Random rand) {

        // total operators = binary ops + variables + constants
        int r = rand.nextInt(ops.length + numVars + 1);

        // Case 1: Choose a binary operator
        if (r < ops.length) {
            return new Node((Op) ops[r].clone());
        }

        // Shift index
        r -= ops.length;

        // Case 2: Choose a variable
        if (r < numVars) {
            return new Node(new Variable(r));
        }

        // Case 3: Choose a constant
        return new Node(new Const(1.0));
    }
}
