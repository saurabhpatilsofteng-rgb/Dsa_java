package Dsa.binarytree;


import java.util.*;

public class binarytree_1 {

    static class TreeNode{
    int data;
    TreeNode left;
    TreeNode right;
    TreeNode(int data){
        this.data = data;
        this.left = null;
        this.right = null;
    }


}

//function to crealulate height of tree
static int height(TreeNode root){
    if(root == null){
return 0;
    }

    int leftHeight = height(root.left);
    int rightHeight = height(root.right);

    return 1 + Math.max(leftHeight, rightHeight);
}

//helper function to insert nodes manually (sample tree)
public static TreeNode createSampleTree(){
       /*
                 1
                / \
               2   3
              / \
             4   5
        */

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        return root;
}

//Binary Tree Traversal (Iterative DFS)


//main method
public static void main(String[] args){
    TreeNode root = createSampleTree();
    int height = height(root);

    System.out.println("height of tree is: " + height);
}
    
}
