public class Main {
    public static void main(String[] args) {
        BinTree<Integer> tree = new BinTree<>(1, 2, 3);
        BinTree.Node<Integer> leftChild = tree.getLeftChildren(tree.root);
        BinTree.Node<Integer> rightChild = tree.getRightChildren(tree.root);
        if (leftChild != null) {
            leftChild.addChild(new BinTree.Node<>(4));
            leftChild.addChild(new BinTree.Node<>(5));
        }
        if (rightChild != null) {rightChild.addChild(new BinTree.Node<>(6));}
        BinTree.Node<Integer> rightChilddeep = tree.getLeftChildren(rightChild);
        if (rightChilddeep != null){rightChilddeep.addChild(new BinTree.Node<>(7));}

        System.out.println("Количество листьев: " + tree.countLeaves());
        System.out.println("Максимальная глубина: " + tree.maxDeep());
        System.out.println("BTS: " + tree.isBST());
        System.out.println(tree.countNode());

        System.out.println("Симметрия: " + tree.isSymmetrical());
        System.out.println("LCA: " + tree.LCA(tree.getLeftChildren(leftChild),tree.getRightChildren(leftChild)).value);
        System.out.println("Поддеревья: "  + tree.countSubtree(leftChild));
    }
}