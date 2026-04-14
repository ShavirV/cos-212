public class LeftistHeap<T extends Comparable<T>> extends MaxHeap<T> {
    public Node<T> root;

    public String toString() {
        return (root == null ? "Empty Heap" : toStringOneLine() + "\n" + toString(root, "", true));
    }

    private String toString(Node<T> ptr, String prefix, boolean end) {
        String res = "";
        if (ptr.right != null) {
            res += toString(ptr.right, prefix + (end ? "│   " : "    "), false);
        }
        res += prefix + (end ? "└── " : "┌── ") + ptr.toString() + "\n";
        if (ptr.left != null) {
            res += toString(ptr.left, prefix + (end ? "    " : "│   "), true);
        }
        return res;
    }

    public String toStringOneLine() {
        return (root == null ? "Empty Heap" : toStringOneLine(root));
    }

    private String toStringOneLine(Node<T> ptr) {
        if (ptr == null) {
            return "{}";
        }
        return "{" + ptr.toString() + toStringOneLine(ptr.left) + toStringOneLine(ptr.right) + "}";
    }

    @Override
    public void enqueue(T newValue) {
        //just treat it as merging with a heap with one element
        root = merge(root, new Node<T>(newValue));
    }

    @Override
    public T peak() {
        if (root != null){
            return root.data;
        }
        return null;
    }

    @Override
    public T dequeue() {
        //merge left and right subtrees discarding root
        if (root == null) return null;

        T rooot = root.data;
        root = merge(root.left, root.right);
        return rooot;
    }

    private Node<T> merge(Node<T> left, Node<T> right){
        //already fully merged
        if (left == null){
            return right;
        }
        else if (right == null){
            return left;
        }
        else if (left.data.compareTo(right.data) < 0){
            Node<T> temp = left;
            left = right;
            right = temp;
        }

        left.right = merge(left.right, right);

        if (left.left == null || npl(left.left) < npl(left.right)){
            //swap(left.left, left.right); doesnt work since youd need a copy constructor
            Node<T> temp = left.left;
            left.left = left.right;
            left.right = temp;
        }

        return left;

    }

    private void swap(Node<T> a, Node<T> b){
        Node<T> temp = a;
        a = b;
        b = temp;
    }

    private int npl(Node<T> node){
        if (node == null) return 0;
        else return Math.min(npl(node.left), npl(node.right)) + 1;
    }

}
