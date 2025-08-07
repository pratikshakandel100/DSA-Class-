public class BinarySearchTree {

    public static class Node {
        Node left, right;
        int data;

        Node(int data) {
            this.data = data;
            this.left = this.right = null;
        }
    }

    private Node root;

    BinarySearchTree() {
        root = null;
    }

    void insert(int data) {
        root = createBST(data, root);
    }

    private Node createBST(int data, Node root) {
        if (root == null) {
            return new Node(data);
        }
        if (data < root.data) {
            root.left = createBST(data, root.left);
        } else if (data > root.data) {
            root.right = createBST(data, root.right);
        }
        return root;
    }

    void inorder() {
        inorder(root);
    }

    private void inorder(Node root) {
        if (root == null) return;
        inorder(root.left);
        System.out.println(root.data);
        inorder(root.right);
    }

    public static void main(String[] args) {
        BinarySearchTree t = new BinarySearchTree();
        t.insert(50);
        t.insert(40);
        t.insert(70);
        t.insert(30);
        t.inorder();  // no need to pass root anymore
    }
}
