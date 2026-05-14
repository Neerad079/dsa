package trees;
class Node{
    int data;
    Node left,right; // for left and right child
    Node(int value){
        data=value;
        left=null;
        right=null;
    }
}
public class BinaryTree {
    static Node root;
    public BinaryTree(){
        root=null; // initially the tree is empty
    }
    void inOrder(Node node){ // left-> root-> right
        if(node==null){
            return;
        }
        inOrder(node.left);// Traverse left
        System.out.println(node.data);// Visit root
        inOrder(node.right);// Traverse right
    }
    void postOrder(Node node){ // left -> right -> root
        if(node==null){
            return;
        }
        postOrder(node.left);// traverse left
        postOrder(node.right); // traverse right
        System.out.println(node.data); // root
    }
    void preOrder(Node node){// root-> left-> right
        if(node==null){
            return;
        }
        System.out.println(node.data);
        preOrder(node.left);
        preOrder(node.right);
    }
    public Node insert(Node node,int value){
        if(node==null){
            return new Node(value);
        }
        if(value<node.data){
            node.left= insert(node.left,value);
        }
        else if(value> node.data){
            node.right=insert(node.right,value);
        }
        return node;
    }
    public boolean search(Node node,int target){
        if(node==null){
            System.out.println("node is empty");
            return false;
        }
        if(target==node.data){
            return true;
        } else if (target<node.data) {
            return search(node.left,target);
        }
        else{
            return search(node.right,target);
        }
    }
    public static void main(String[]args){
        BinaryTree tree = new BinaryTree();
        // creating node
        root= new Node(1);
        //create children
        root.left=new Node(2);
        root.right= new Node(3);
        root.right.right=new Node(4);
//        tree.inOrder(root);
//        tree.preOrder(root);
        tree.postOrder(root);
    }
}
