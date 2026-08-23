public class Main {

    // =========================================================
    // BST Node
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
    // 1. Insert Node into BST
    // =========================================================

    static Node insert(Node root, int value) {

        // If tree is empty
        if (root == null) {
            return new Node(value);
        }

        // Smaller values go left
        if (value < root.data) {

            root.left =
                    insert(root.left, value);

        }

        // Greater values go right
        else if (value > root.data) {

            root.right =
                    insert(root.right, value);
        }

        return root;
    }


    // =========================================================
    // 2. Search Element in BST
    // =========================================================

    static boolean search(
            Node root,
            int target) {

        if (root == null) {
            return false;
        }

        if (root.data == target) {
            return true;
        }

        if (target < root.data) {

            return search(
                    root.left,
                    target
            );

        } else {

            return search(
                    root.right,
                    target
            );
        }
    }


    // =========================================================
    // 3. Delete Node from BST
    // =========================================================

    static Node delete(
            Node root,
            int value) {

        if (root == null) {
            return null;
        }

        // Search left
        if (value < root.data) {

            root.left =
                    delete(
                            root.left,
                            value
                    );
        }

        // Search right
        else if (value > root.data) {

            root.right =
                    delete(
                            root.right,
                            value
                    );
        }

        // Node found
        else {

            // Case 1: No child
            if (root.left == null
                    && root.right == null) {

                return null;
            }

            // Case 2: Only right child
            if (root.left == null) {

                return root.right;
            }

            // Case 2: Only left child
            if (root.right == null) {

                return root.left;
            }

            // Case 3: Two children
            int successor =
                    findMinimum(
                            root.right
                    );

            root.data = successor;

            root.right =
                    delete(
                            root.right,
                            successor
                    );
        }

        return root;
    }


    // =========================================================
    // 4. Find Minimum Value
    // =========================================================

    static int findMinimum(Node root) {

        if (root == null) {
            return -1;
        }

        while (root.left != null) {

            root = root.left;
        }

        return root.data;
    }


    // =========================================================
    // 5. Find Maximum Value
    // =========================================================

    static int findMaximum(Node root) {

        if (root == null) {
            return -1;
        }

        while (root.right != null) {

            root = root.right;
        }

        return root.data;
    }


    // =========================================================
    // 6. Find Inorder Successor
    // =========================================================

    static Node findSuccessor(
            Node root,
            int value) {

        Node successor = null;

        while (root != null) {

            if (value < root.data) {

                successor = root;

                root = root.left;

            } else {

                root = root.right;
            }
        }

        return successor;
    }


    // =========================================================
    // 7. Find Inorder Predecessor
    // =========================================================

    static Node findPredecessor(
            Node root,
            int value) {

        Node predecessor = null;

        while (root != null) {

            if (value > root.data) {

                predecessor = root;

                root = root.right;

            } else {

                root = root.left;
            }
        }

        return predecessor;
    }


    // =========================================================
    // 8. Check Whether Tree is BST
    // =========================================================

    static boolean isBST(Node root) {

        return isBST(
                root,
                Long.MIN_VALUE,
                Long.MAX_VALUE
        );
    }


    static boolean isBST(
            Node root,
            long min,
            long max) {

        if (root == null) {
            return true;
        }

        if (root.data <= min
                || root.data >= max) {

            return false;
        }

        return isBST(
                root.left,
                min,
                root.data
        )
                &&
                isBST(
                        root.right,
                        root.data,
                        max
                );
    }


    // =========================================================
    // 9. Find LCA of Two Nodes
    // Lowest Common Ancestor
    // =========================================================

    static Node findLCA(
            Node root,
            int n1,
            int n2) {

        if (root == null) {
            return null;
        }

        // Both values are smaller
        if (n1 < root.data
                && n2 < root.data) {

            return findLCA(
                    root.left,
                    n1,
                    n2
            );
        }

        // Both values are greater
        if (n1 > root.data
                && n2 > root.data) {

            return findLCA(
                    root.right,
                    n1,
                    n2
            );
        }

        // Split point
        return root;
    }


    // =========================================================
    // 10. Find Kth Smallest Element
    // =========================================================

    static int count = 0;
    static int kthSmallestValue = -1;

    static void kthSmallest(
            Node root,
            int k) {

        if (root == null) {
            return;
        }

        // Left
        kthSmallest(
                root.left,
                k
        );

        // Root
        count++;

        if (count == k) {

            kthSmallestValue =
                    root.data;

            return;
        }

        // Right
        kthSmallest(
                root.right,
                k
        );
    }


    // =========================================================
    // Inorder Traversal
    // Used to display BST
    // =========================================================

    static void inorder(Node root) {

        if (root == null) {
            return;
        }

        inorder(root.left);

        System.out.print(
                root.data + " "
        );

        inorder(root.right);
    }


    // =========================================================
    // MAIN METHOD
    // =========================================================

    public static void main(String[] args) {

        System.out.println(
                "========== BST PROGRAMS ==========\n"
        );


        // -----------------------------------------------------
        // Create BST
        // -----------------------------------------------------

        Node root = null;

        root = insert(root, 50);
        root = insert(root, 30);
        root = insert(root, 70);
        root = insert(root, 20);
        root = insert(root, 40);
        root = insert(root, 60);
        root = insert(root, 80);

        /*
                    50
                   /  \
                 30    70
                / \    / \
              20  40  60 80
        */


        // -----------------------------------------------------
        // 1. Insert Node
        // -----------------------------------------------------

        root = insert(root, 65);

        System.out.println(
                "1. After Inserting 65:"
        );

        inorder(root);

        System.out.println();


        // -----------------------------------------------------
        // 2. Search Element
        // -----------------------------------------------------

        int searchValue = 60;

        System.out.println(
                "2. Search 60: "
                        + search(
                                root,
                                searchValue
                        )
        );


        // -----------------------------------------------------
        // 3. Delete Node
        // -----------------------------------------------------

        root = delete(root, 20);

        System.out.println(
                "3. After Deleting 20:"
        );

        inorder(root);

        System.out.println();


        // -----------------------------------------------------
        // 4. Minimum Value
        // -----------------------------------------------------

        System.out.println(
                "4. Minimum Value: "
                        + findMinimum(root)
        );


        // -----------------------------------------------------
        // 5. Maximum Value
        // -----------------------------------------------------

        System.out.println(
                "5. Maximum Value: "
                        + findMaximum(root)
        );


        // -----------------------------------------------------
        // 6. Inorder Successor
        // -----------------------------------------------------

        Node successor =
                findSuccessor(
                        root,
                        60
                );

        if (successor != null) {

            System.out.println(
                    "6. Inorder Successor of 60: "
                            + successor.data
            );

        } else {

            System.out.println(
                    "6. Inorder Successor: Not Found"
            );
        }


        // -----------------------------------------------------
        // 7. Inorder Predecessor
        // -----------------------------------------------------

        Node predecessor =
                findPredecessor(
                        root,
                        60
                );

        if (predecessor != null) {

            System.out.println(
                    "7. Inorder Predecessor of 60: "
                            + predecessor.data
            );

        } else {

            System.out.println(
                    "7. Inorder Predecessor: Not Found"
            );
        }


        // -----------------------------------------------------
        // 8. Check Whether Tree is BST
        // -----------------------------------------------------

        System.out.println(
                "8. Is Tree a BST: "
                        + isBST(root)
        );


        // -----------------------------------------------------
        // 9. LCA
        // -----------------------------------------------------

        int n1 = 40;
        int n2 = 65;

        Node lca =
                findLCA(
                        root,
                        n1,
                        n2
                );

        if (lca != null) {

            System.out.println(
                    "9. LCA of "
                            + n1
                            + " and "
                            + n2
                            + ": "
                            + lca.data
            );

        } else {

            System.out.println(
                    "9. LCA: Not Found"
            );
        }


        // -----------------------------------------------------
        // 10. Kth Smallest
        // -----------------------------------------------------

        count = 0;
        kthSmallestValue = -1;

        int k = 3;

        kthSmallest(
                root,
                k
        );

        System.out.println(
                "10. "
                        + k
                        + "rd Smallest Element: "
                        + kthSmallestValue
        );
    }
}