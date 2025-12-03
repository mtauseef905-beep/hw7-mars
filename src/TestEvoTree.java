import java.util.*;
import binary.*;
import evolution.EvoTree;

public class TestEvoTree {
    static int numOperands = 3;
    static int maxDepth = 5;
    static Random rand = new Random();

    public static void main(String[] args) {

        double[] data = {3.14, 2.78, 1.69};

        BinOp[] ops = { new Plus(), new Minus(), new Mult(), new Divide() };
        NodeFactory f = new NodeFactory(ops, numOperands);

        EvoTree evo1 = new EvoTree(f, maxDepth, rand);
        EvoTree evo2 = new EvoTree(f, maxDepth, rand);

        System.out.println("Evo1 = " + evo1 + " = " + evo1.eval(data));
        System.out.println("Evo2 = " + evo2 + " = " + evo2.eval(data));

        evo1.crossover(evo2, rand);

        System.out.println("\nAfter crossover:");
        System.out.println("Evo1 = " + evo1 + " = " + evo1.eval(data));
        System.out.println("Evo2 = " + evo2 + " = " + evo2.eval(data));
    }
}


