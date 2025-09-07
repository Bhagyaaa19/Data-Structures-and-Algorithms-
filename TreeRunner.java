package Practice.Trees; //how to define the package TODO:

class TreeNode { // can run in the same file if this is class TODO:
    String data;
    TreeNode child; // cant make these private because the other TreeRunner Class wouldnt see it 
    TreeNode sibling;

    public TreeNode(String data){
        this.data = data;
        this.child = null;
        this.sibling = null;
    }

}
public class TreeRunner{
    public static void main (String[] args){
       TreeNode root = new TreeNode("Dean"); // TODO: 
       root.child = new TreeNode("Maths");
       root.child.sibling = new TreeNode("Science");
       root.child.sibling.sibling = new TreeNode("Physics");
       root.child.child = new TreeNode("A");
       root.child.child.sibling = new TreeNode("B");
       root.child.child.sibling = new TreeNode("C");
       root.child.child.sibling.sibling = new TreeNode("D");


    }
       
    }

