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
    }

    @Override
    public T peak() {
    }

    @Override
    public T dequeue() {
    }
}
