public class AVLTree {
    public static class Node {
        Node left;
        Node right;
        int data;
        int height;

        Node(int data) {
            this.data = data;
            this.left = this.right = null;
            this.height = 1;
        }
    }

    Node root;

    AVLTree() {
        root = null;
    }

    void insert(int data) {
        root = createBST(data, root);
    }

    Node createBST(int data, Node root) {
        if (root == null) {
            return new Node(data);
        }

        if (data < root.data) {
            root.left = createBST(data, root.left);
        } else if (data > root.data) {
            root.right = createBST(data, root.right);
        } else {
            return root; 
        }

        root.height = 1 + Math.max(getHeight(root.left), getHeight(root.right));

       
        int balancefactor = getBalanceFactor(root);

        
        if (balancefactor > 1 && data < root.left.data) {
            return rightRotation(root);
        }

     
        if (balancefactor > 1 && data > root.left.data) {
            root.left = leftRotation(root.left);
            return rightRotation(root);
        }

      
        if (balancefactor < -1 && data > root.right.data) {
            return leftRotation(root);
        }

   
        if (balancefactor < -1 && data < root.right.data) {
            root.right = rightRotation(root.right);
            return leftRotation(root);
        }

        return root;
    }

    Node leftRotation(Node x) {
        if (x == null || x.right == null) return x; 
        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = 1 + Math.max(getHeight(x.left), getHeight(x.right));
        y.height = 1 + Math.max(getHeight(y.left), getHeight(y.right));

        return y;
    }

    Node rightRotation(Node y) {
        if (y == null || y.left == null) return y; 
        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = 1 + Math.max(getHeight(y.left), getHeight(y.right));
        x.height = 1 + Math.max(getHeight(x.left), getHeight(x.right));

        return x;
    }

    int getBalanceFactor(Node root) {
        if (root == null) return 0;
        return getHeight(root.left) - getHeight(root.right);
    }

    int getHeight(Node root) {
        if (root == null) {
            return 0;
        }
        return root.height;
    }

    void inorder(Node root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {
        AVLTree tree = new AVLTree();
        tree.insert(30);
        tree.insert(20);
        tree.insert(10); 
        tree.insert(25); 
        tree.insert(40);
        tree.insert(50); 
        tree.insert(45); 

        System.out.print("Inorder Traversal: ");
        tree.inorder(tree.root);  
    }
}
