package Practice.Trees;

public class TreeNode2 {
    
    // what do we have in one node
    String data;
    TreeNode2 child;
    TreeNode2 sibling;

    public TreeNode2(String data){
        this.data = data;
        this.child = null;
        this.sibling = null;
    }
        
    public static void main(String[] args){
        TreeNode2 root = new TreeNode2("judy");
        root.child = new TreeNode2("bill"); // new key word is important here TODO:
        root.child.sibling = new TreeNode2("Mary");
        root.child.child = new TreeNode2("Alice");
        root.child.child.sibling  = new TreeNode2("Fred");
        root.child.sibling.child = new TreeNode2("tom");
        root.child.child.sibling.child = new TreeNode2("dave");
        root.child.child.sibling.child.sibling = new TreeNode2("jane");
        root.child.child.sibling.child.sibling.child  = new TreeNode2("joe");

    }
    }
