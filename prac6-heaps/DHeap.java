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

    public DHeap(int d, T... values) { //... means any number of type T passed in as an argument
        if (d <= 1) {
            d = 2;
        }
        this.d = d;
        //values works as an array
        data = (T[]) new Comparable[values.length];

        //or System.arraycopy but idk if its a newer version of java
        for (int i = 0; i < values.length; i++){
            data[i] = values[i];
        }

        //ensure that we end up with a valid heap
        floydAlg();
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
        //resize the array to prevent problems
        T[] resized = (T[]) new Comparable[data.length + 1];
        for (int i = 0; i < data.length; i++){
            resized[i] = data[i];
        }
        resized[data.length] = newValue; //insert at bottom
        data = resized;

        //restore heap properties
        percolateUp(data.length-1);

    }

    @Override
    public T peak() {
        if (data != null && data.length > 0){
            return data[0];
        }
        return null;
    }

    @Override
    public T dequeue() {
        if (data.length == 0 || data[0] == null){
            return null;
        }

        //store max value to return later
        T ret = data[0];
        
        //replace with rightmost lowest level, last element
        data[0] = data[data.length-1];

        //resize the array to prevent problems
        T[] resized = (T[]) new Comparable[data.length - 1];
        for (int i = 0; i < resized.length; i++){
            resized[i] = data[i];
        }
        data = resized;

        //restore property 2
        if (data.length > 0)
            percolateDown(0);
        return ret;
    }

    //apply the floyd alg to make sure the heap is valid
    private void floydAlg(){
        int i = (int)Math.floor((data.length - 1) / d);

        while (i >= 0){
            percolateDown(i--);
        }
    }

    private void percolateDown(int i){
        int child;
        T temp = data[i];

        //i * d because the order of the tree can differ according to d
        while (true) { 
            int max = i;
            
            //check all d children of i
            for (int j = 1; j <= d; j++){
                child = d * i + j;

                if (child < data.length && data[child].compareTo(data[max]) > 0){
                    max = child;
                }
            }

            //no need to continue swaps
            if (i == max) break;

            //else swap and continue
            swap(i, max);
            i = max;
        }
    }

    private void percolateUp(int i){
        while (i > 0){
            int parent = (int)Math.floor((i-1) / d);

            if (data[i].compareTo(data[parent]) <= 0){
                break;
            }
            
            swap (i, parent);
            i = parent;
        }
    }

    private void swap(int a, int b){
        T temp = data[a];
        data[a] = data[b];
        data[b] = temp;
    }
}
