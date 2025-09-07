package Practice.Trees;

public class BinarySearchTree2 {
        public BinaryTreeNode2 root;

// traversal, insert, min, max, delete 

 public void inOrderTraversal2(BinaryTreeNode2 root){
    System.out.println("[");
    inOrderTraversalImp2(root);
    System.out.println("]");


 }

 public void inOrderTraversalImp2(BinaryTreeNode2 root){
    inOrderTraversalImp2(root.left);
    System.out.print(root.data);
    System.out.print(" ");
    inOrderTraversalImp2(root.right);
    }

public void levelOrderTraversal2(BinaryTreeNode2 root){
    System.out.println("[");
    levelOrderTraversalImp2(root);
    System.out.println("]");
}
public void levelOrderTraversalImp2(BinaryTreeNode2 root){
    java.util.Queue<BinaryTreeNode2> queue = new java.util.LinkedList<BinaryTreeNode2>(); //Q capital TODO:
    queue.add(root);

    while(!queue.isEmpty()){
        BinaryTreeNode2 node = queue.remove();
        System.out.print(node.data);
        System.out.print(" ");

        if(node.left != null){
            queue.add(node.left);
        }
        if (node.right !=null ){
            queue.add(node.right);
        }
    }
    }

public void insert2(int element){
    BinaryTreeNode2 newNode = new BinaryTreeNode2(element);
        if (root ==null){
            root = newNode;
    }
    else{
        insertImp2(root, newNode);
    }
}

public void insertImp2(BinaryTreeNode2 root, BinaryTreeNode2 newNode){
        if(root.data >= newNode.data){
            if(root.left == null){
                root.left = newNode;                  
            }
            else if(root.left !=null){
                insertImp2(root.left,newNode); // goes back to the originial root so tree is not affected?                 
            }
        }
        else if(root.data < newNode.data){
            if(root.right == null){
                root.right = newNode;                  
            }
            else if(root.right !=null){
                insertImp2(root.right,newNode);                 
            }
    }
}

    public int max2(BinaryTreeNode2 root){ // return the int TODO:
        if(root == null){
            return -1;
        }
        else{
            BinaryTreeNode2 current = root;
                while(current.right!=null){
                    current = current.right;
                    }
                return current.data;
    }
}

    public int min(BinaryTreeNode2 root){
           if(root == null){
            return -1;
        }
        else{
            BinaryTreeNode2 current = root;
                while(current.left!=null){
                    current = current.left;
                    }
                return current.data;
    }
    }
}


