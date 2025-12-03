package evolution;

import java.util.ArrayList;
import java.util.Random;
import binary.*;

public class EvoTree implements Collector {

    private Node root;
    private ArrayList<Node> crossNodes;

    @Override
    public void collect(Node node) {
        // Collect only nodes that can participate in crossover
        if (!node.isLeaf()) {
            crossNodes.add(node);
        }
    }

    public void traverse() {
        crossNodes = new ArrayList<>();
        root.traverse(this);
    }

    public String getCrossNodes() {
        StringBuilder sb = new StringBuilder();
        int last = crossNodes.size() - 1;

        for (int i = 0; i < last; i++) {
            sb.append(crossNodes.get(i).toString());
            sb.append("; ");
        }

        if (last >= 0) {
            sb.append(crossNodes.get(last).toString());
        }

        return sb.toString();
    }

    public void crossover(EvoTree tree, Random rand) {

        // Collect crossover candidates
        this.traverse();
        tree.traverse();

        // SAFETY FIX: ensure both lists have at least 1 internal node
        if (this.crossNodes.isEmpty() || tree.crossNodes.isEmpty()) {
            // No legal crossover points → skip crossover
            return;
        }

        // Random internal nodes
        int thisPoint = rand.nextInt(this.crossNodes.size());
        int treePoint = rand.nextInt(tree.crossNodes.size());

        Node thisTrunk = this.crossNodes.get(thisPoint);
        Node treeTrunk = tree.crossNodes.get(treePoint);

        // Random left/right swap
        if (rand.nextBoolean()) {
            thisTrunk.swapLeft(treeTrunk);
        } else {
            thisTrunk.swapRight(treeTrunk);
        }
    }

    public EvoTree(NodeFactory f, int maxDepth, Random rand) {
        root = f.getOperator(rand);
        root.randomKids(0, maxDepth, rand, f);
    }

    @Override
    public String toString() {
        return root.toString();
    }

    public double eval(double[] data) {
        return root.eval(data);
    }
}
