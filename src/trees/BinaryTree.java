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
     Node root;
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
    public Node findMin(Node root){
        while(root.left!=null){
            root=root.left;
        }
        return root;
    }
    /* For deletion there are 3 cases

     Case 1) if the node to be deleted is leaf ie node without any children
            -> simply make the parent pointer null

     Case 2) if node has exactly 1 child
             -> then we just skip that node , connect parent directly to child

     Case 3) if node has 2 children
             -> here we find the inOrder Successor first and
             -> then replace the root with the successor
             -> then delete the original successor that way the BST properties will remain intact

    * */
    public Node delete(Node root,int key){
        if(root==null){
            return null; // if tree is empty
        }
        if(key< root.data){ // go left
            root.left=delete(root.left,key);
        } else if (key> root.data) { // go right
            root.right=delete(root.right,key);
        }
        else{
            // for cases 1 and 2
            if(root.right==null){
                return root.left;
            }
            if(root.left==null){
                return root.right;
            }
            // for case 3 which have 2 children
            Node successor=findMin(root.right); // to find inOrder successor i.e smallest in the right subtree
            root.data=successor.data; // replace root with the successor
            root.right=delete(root.right,successor.data); // now delete the original successor
        }
        return root;
    }
    public static void main(String[]args){
        BinaryTree tree = new BinaryTree();
        // creating node
        tree.root= new Node(50);
        tree.insert(tree.root,30);
        tree.insert(tree.root,20);
        tree.insert(tree.root,40);
        tree.insert(tree.root,70);
        tree.insert(tree.root,60);
        tree.insert(tree.root,80);
        //create children
//        root.left=new Node(2);
//        root.right= new Node(3);
//        root.right.right=new Node(4);
//        tree.delete(root,80); // case 1
//        tree.delete(root,70); // case 2
        tree.delete(tree.root,50); // case 3

        tree.inOrder(tree.root);

//        tree.preOrder(root);
//        tree.postOrder(root);

    }
}
