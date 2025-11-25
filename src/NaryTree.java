import java.util.ArrayList;
import java.util.List;

public class NaryTree<T>{
    static class Node<T>{
        T value;
        ArrayList<Node<T>> children = new ArrayList<>();
        Node(T value){this.value = value;}
        void addChild(Node<T> child){children.add(child);}
    }
    Node <T> root;
    public NaryTree(T rootval){this.root = new Node<>(rootval);}
    public List<T> dfs(){
        List<T> res = new ArrayList<>();
        dfs(root,res);
        return res;
    }
    private void dfs(Node<T> node,List<T> res){
        if (node == null){return;}
        res.add(node.value);
        for (Node<T> ch : node.children){dfs(ch,res);}
    }
}
