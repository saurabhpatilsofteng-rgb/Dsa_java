import java.util.*;

public class Main {

    // =========================================================
    // Binary Tree Node
    // =========================================================

    static class Node {

        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }


    // =========================================================
    // 1. Create a Binary Tree
    // =========================================================

    static Node createTree() {

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);
        root.right.right = new Node(7);

        return root;
    }


    // =========================================================
    // 2. Preorder Traversal
    // Root -> Left -> Right
    // =========================================================

    static void preorder(Node root) {

        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");

        preorder(root.left);

        preorder(root.right);
    }


    // =========================================================
    // 3. Inorder Traversal
    // Left -> Root -> Right
    // =========================================================

    static void inorder(Node root) {

        if (root == null) {
            return;
        }

        inorder(root.left);

        System.out.print(root.data + " ");

        inorder(root.right);
    }


    // =========================================================
    // 4. Postorder Traversal
    // Left -> Right -> Root
    // =========================================================

    static void postorder(Node root) {

        if (root == null) {
            return;
        }

        postorder(root.left);

        postorder(root.right);

        System.out.print(root.data + " ");
    }


    // =========================================================
    // 5. Level Order Traversal
    // =========================================================

    static void levelOrder(Node root) {

        if (root == null) {
            return;
        }

        Queue<Node> queue =
                new LinkedList<>();

        queue.add(root);

        while (!queue.isEmpty()) {

            Node current =
                    queue.remove();

            System.out.print(
                    current.data + " "
            );

            if (current.left != null) {
                queue.add(current.left);
            }

            if (current.right != null) {
                queue.add(current.right);
            }
        }
    }


    // =========================================================
    // 6. Count Number of Nodes
    // =========================================================

    static int countNodes(Node root) {

        if (root == null) {
            return 0;
        }

        int leftCount =
                countNodes(root.left);

        int rightCount =
                countNodes(root.right);

        return 1 + leftCount + rightCount;
    }


    // =========================================================
    // 7. Find Height of Binary Tree
    // =========================================================

    static int height(Node root) {

        if (root == null) {
            return 0;
        }

        int leftHeight =
                height(root.left);

        int rightHeight =
                height(root.right);

        return 1 + Math.max(
                leftHeight,
                rightHeight
        );
    }


    // =========================================================
    // 8. Find Maximum Element
    // =========================================================

    static int findMaximum(Node root) {

        if (root == null) {
            return Integer.MIN_VALUE;
        }

        int leftMaximum =
                findMaximum(root.left);

        int rightMaximum =
                findMaximum(root.right);

        return Math.max(
                root.data,
                Math.max(
                        leftMaximum,
                        rightMaximum
                )
        );
    }


    // =========================================================
    // 9. Check Whether Two Trees Are Identical
    // =========================================================

    static boolean areIdentical(
            Node root1,
            Node root2) {

        // Both are empty
        if (root1 == null
                && root2 == null) {

            return true;
        }

        // One is empty and other is not
        if (root1 == null
                || root2 == null) {

            return false;
        }

        // Values are different
        if (root1.data != root2.data) {
            return false;
        }

        // Check left and right subtree
        return areIdentical(
                root1.left,
                root2.left
        )
                &&
                areIdentical(
                        root1.right,
                        root2.right
                );
    }


    // =========================================================
    // 10. Check Whether Tree is Balanced
    // =========================================================

    static boolean isBalanced(Node root) {

        return checkHeight(root) != -1;
    }


    static int checkHeight(Node root) {

        if (root == null) {
            return 0;
        }

        int leftHeight =
                checkHeight(root.left);

        if (leftHeight == -1) {
            return -1;
        }

        int rightHeight =
                checkHeight(root.right);

        if (rightHeight == -1) {
            return -1;
        }

        if (Math.abs(
                leftHeight - rightHeight
        ) > 1) {

            return -1;
        }

        return 1 + Math.max(
                leftHeight,
                rightHeight
        );
    }


    // =========================================================
    // MAIN METHOD
    // =========================================================

    public static void main(String[] args) {

        System.out.println(
                "========== BINARY TREE PROGRAMS ==========\n"
        );


        // -----------------------------------------------------
        // 1. Create Binary Tree
        // -----------------------------------------------------

        Node root = createTree();

        System.out.println(
                "1. Binary Tree Created"
        );


        // -----------------------------------------------------
        // Tree Structure
        // -----------------------------------------------------

        /*
                    1
                   / \
                  2   3
                 / \ / \
                4  5 6  7
        */


        // -----------------------------------------------------
        // 2. Preorder
        // -----------------------------------------------------

        System.out.print(
                "2. Preorder: "
        );

        preorder(root);

        System.out.println();


        // -----------------------------------------------------
        // 3. Inorder
        // -----------------------------------------------------

        System.out.print(
                "3. Inorder: "
        );

        inorder(root);

        System.out.println();


        // -----------------------------------------------------
        // 4. Postorder
        // -----------------------------------------------------

        System.out.print(
                "4. Postorder: "
        );

        postorder(root);

        System.out.println();


        // -----------------------------------------------------
        // 5. Level Order
        // -----------------------------------------------------

        System.out.print(
                "5. Level Order: "
        );

        levelOrder(root);

        System.out.println();


        // -----------------------------------------------------
        // 6. Count Nodes
        // -----------------------------------------------------

        System.out.println(
                "6. Number of Nodes: "
                        + countNodes(root)
        );


        // -----------------------------------------------------
        // 7. Height
        // -----------------------------------------------------

        System.out.println(
                "7. Height of Tree: "
                        + height(root)
        );


        // -----------------------------------------------------
        // 8. Maximum Element
        // -----------------------------------------------------

        System.out.println(
                "8. Maximum Element: "
                        + findMaximum(root)
        );


        // -----------------------------------------------------
        // 9. Identical Trees
        // -----------------------------------------------------

        Node root2 = createTree();

        System.out.println(
                "9. Trees are Identical: "
                        + areIdentical(
                                root,
                                root2
                        )
        );


        // -----------------------------------------------------
        // 10. Balanced Tree
        // -----------------------------------------------------

        System.out.println(
                "10. Tree is Balanced: "
                        + isBalanced(root)
        );
    }
}