@SuppressWarnings("unchecked")
public class DHeap<T extends Comparable<T>> extends MaxHeap<T> {
    public int d;
    public T[] data;

    public DHeap(int d) {
        if (d <= 1) {
            d = 2;
        }
        this.d = d;
        data = (T[]) new Comparable[0];
    }

    public DHeap(int d, T... values) {
    }

    public String toString() {
        return (data.length == 0 ? "Empty Heap" : toStringOneLine() + "\n" + toString(0, "", true));
    }

    private String toString(int idx, String prefix, boolean end) {
        String res = prefix + (end ? "└── " : "├── ") + data[idx].toString() + "\n";
        for (int i = 0; i < d; i++) {
            if (d * idx + i + 1 < data.length) {
                boolean isEnd = ((i == d - 1) || (d * idx + i + 2 >= data.length));
                res += toString(d * idx + i + 1, prefix + (end ? "   " : "│  "), isEnd);
            }
        }
        return res;
    }

    public String toStringOneLine() {
        return String.valueOf(d) + ":"
                + (data.length == 0 ? "Empty Heap" : String.valueOf(data.length) + ":" + toStringOneLine(0));
    }

    private String toStringOneLine(int idx) {
        if (idx >= data.length) {
            return "{}";
        }
        String res = "{" + data[idx].toString();
        for (int i = 0; i < d; i++) {
            res += toStringOneLine(d * idx + i + 1);
        }
        return res + "}";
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
