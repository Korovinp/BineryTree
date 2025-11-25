import java.util.*;

public class BinTree <T extends Comparable<T>>{
    static class Node<T>{
        T value;
        ArrayList<Node<T>> children = new ArrayList<>();
        Node(T value){this.value = value;}
        void addChild(Node<T> child){
            if(children.size() < 2)children.add(child);
            else System.out.println("У ветки уже 2 потомка");
        }
    }

    Node<T> root;
    public BinTree(T root_val){
        this.root = new Node<T>(root_val);
    }
    public BinTree(T root_val,T left_val,T right_val){
        this.root = new Node<T>(root_val);
        this.root.addChild(new Node<T>(left_val));
        this.root.addChild(new Node<T>(right_val));
    }
    public Node<T> getLeftChildren(Node<T> parent){
        if (parent == null )return null;
        if (!parent.children.isEmpty()){return parent.children.get(0);}
        else return null;
    }
    public Node<T> getRightChildren(Node<T> parent){
        if (parent == null )return null;
        if (parent.children.size() > 1) return parent.children.get(1);
        else return null;
    }
    public int compare(T a, T b) {
        return a.compareTo(b);
    }

    public int countLeaves(){
        return countLeaves(this.root);
    }
    private int countLeaves(Node<T> node){
        if(node == null) return 0;
        if (node.children.isEmpty()) return 1;
        int count = 0;
        for (Node<T> ch : node.children){count += countLeaves(ch);}
        return count;
    }
    public int maxDeep(){
     return maxDeep(this.root);
    }
    private int maxDeep(Node<T> node){
        int deep = 0;
        if(node == null) return 0;
        for (Node<T> ch : node.children){
            deep = Integer.max(deep,maxDeep(ch));
        }
        return deep + 1;
    }
    public boolean isBST() {
        return isBST(this.root, root.value);
    }

    private boolean isBST(Node<T> node, T root_value) {
        if (node == null) return true;
        if (root_value != null && compare(node.value, root_value) <= 0) return false;
        if (root_value != null && compare(node.value, root_value) >= 0) return false;
        Node<T> left = getLeftChildren(node);
        Node<T> right = getRightChildren(node);
        return isBST(left, root_value) && isBST(right, root_value);
    }
    public Map<Integer, Integer> countNode(){
        Map<Integer, Integer> levelCount = new HashMap<>();
        countNode(this.root,levelCount, 0);
        return levelCount;
    }
    private void countNode(Node<T> node,Map<Integer,Integer> levelCount,int level){
        if(node == null) return;
        levelCount.put(level, levelCount.getOrDefault(level, 0) + 1);
        countNode(getLeftChildren(node),levelCount, level + 1);
        countNode(getRightChildren(node), levelCount, level + 1);
    }
    public boolean isSymmetrical(){return isSymmetrical(getLeftChildren(this.root),getRightChildren(this.root));}
    private boolean isSymmetrical(Node left, Node right){
        if (left == null && right == null) return true;
        if (left == null || right == null) return false;
        if (!left.value.equals(right.value)) return false;
        return isSymmetrical(getLeftChildren(left),getRightChildren(right)) &&
                isSymmetrical(getRightChildren(left),getLeftChildren(right));
    }
    public Node<T> LCA(Node<T> leftNode ,Node<T> rightNode){
        return LCA( leftNode ,rightNode,root);
    }
    private Node<T> LCA(Node<T> leftNode ,Node<T> rightNode,Node<T> lsa){
        if(getLeftChildren(lsa) == leftNode && getRightChildren(lsa) == rightNode)return lsa;
        for (Node<T> child : lsa.children) {
            Node<T> result = LCA(leftNode, rightNode, child);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
    public Map<String, Integer> countSubtree(Node<T> node){
        Map<String, Integer> countTree = new HashMap<>();
        countSubtree(node,countTree);
        return countTree;
    }
    private int countSubtree(Node<T> node, Map<String, Integer> subtreeSizes) {
        if (node == null) return 0;
        int leftSize = countSubtree(getLeftChildren(node), subtreeSizes);
        int rightSize = countSubtree(getRightChildren(node), subtreeSizes);
        int currentSize = 1 + leftSize + rightSize;
        subtreeSizes.put("Поддерево с корнем: " + node.value, currentSize);
        return currentSize;
    }
}
