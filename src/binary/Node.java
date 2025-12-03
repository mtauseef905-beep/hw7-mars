package binary;

public class Node implements Cloneable {

    private Node lChild;
    private Node rChild;
    private Op operation;

    public Node(Op op) {
        this.operation = op;
        this.lChild = null;
        this.rChild = null;
    }

    public Node(Node other) {
        if (other.operation != null) {
            this.operation = (Op) other.operation.clone();
        }
        if (other.lChild != null) {
            this.lChild = new Node(other.lChild);
        }
        if (other.rChild != null) {
            this.rChild = new Node(other.rChild);
        }
    }

    public double eval(double[] data) {
        if (operation instanceof Variable v) {
            return data[v.getIndex()];
        }
        if (operation instanceof Const c) {
            return c.getValue();
        }
        if (operation instanceof BinOp b) {
            double leftVal = lChild.eval(data);
            double rightVal = rChild.eval(data);
            return b.eval(leftVal, rightVal);
        }
        if (operation instanceof UnOp u) {
            double val = lChild.eval(data);
            return u.eval(val);
        }
        return 0;
    }

    public void randomKids(int depth, int maxDepth, java.util.Random rand, NodeFactory f) {
        if (depth >= maxDepth || operation instanceof Variable || operation instanceof Const) {
            return;
        }
        lChild = f.getOperator(rand);
        rChild = f.getOperator(rand);
        lChild.randomKids(depth + 1, maxDepth, rand, f);
        rChild.randomKids(depth + 1, maxDepth, rand, f);
    }

    public String toString() {
        if (isLeaf()) {
            return operation.toString();
        }
        return "(" + lChild.toString() + " " + operation.toString() + " " + rChild.toString() + ")";
    }

    @Override
    public Object clone() {
        try {
            Node cloned = (Node) super.clone();
            if (this.operation != null) cloned.operation = (Op) this.operation.clone();
            if (this.lChild != null) cloned.lChild = (Node) this.lChild.clone();
            if (this.rChild != null) cloned.rChild = (Node) this.rChild.clone();
            return cloned;
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    public void traverse(Collector c) {
        c.collect(this);
        if (this.lChild != null) this.lChild.traverse(c);
        if (this.rChild != null) this.rChild.traverse(c);
    }

    public boolean isLeaf() {
        return this.lChild == null && this.rChild == null;
    }

    public void swapLeft(Node trunk) {
        Node temp = this.lChild;
        this.lChild = trunk.lChild;
        trunk.lChild = temp;
    }

    public void swapRight(Node trunk) {
        Node temp = this.rChild;
        this.rChild = trunk.rChild;
        trunk.rChild = temp;
    }
}
