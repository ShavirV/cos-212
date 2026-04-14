public class MemoryLimitedHeap {
    private Integer[] data;
    private int size;

    public MemoryLimitedHeap() {
        // Creates a heap with no elements
        data = new Integer[Main.getMemorySize()];
        size = 0;
    }

    @Override
    public String toString() {
        // Returns string representation of the heap
        String res = "";
        for (int i = 0; i < size; i++) {
            res += (i == 0 ? "" : " ") + (data[i] == null ? "-" : data[i]);
        }
        return res;
    }

    private int nullCompare(Integer i1, Integer i2) {
        // Helper function
        if (i1 == null) {
            return 1;
        }
        if (i2 == null) {
            return -1;
        }
        return i1.compareTo(i2);
    }

    public void enqueue(Integer newVal) {
        // Adds element at the end of the heap. If the heap is full this function does
        // nothing
        if (size == Main.getMemorySize()) {
            return;
        }
        int idx = size;
        size++;
        data[idx] = newVal;
        while (true) {
            int parent = idx == 0 ? -1 : (idx - 1) / 2;
            if (parent < 0 || nullCompare(data[idx], data[parent]) > 0) {
                return;
            }
            Integer tmp = data[idx];
            data[idx] = data[parent];
            data[parent] = tmp;
            idx = parent;
        }
    }

    public Integer dequeue() {
        // Removes and returns the minimum value in the heap. Calling this on an empty
        // heap returns null.
        if (size == 0) {
            return null;
        }
        Integer res = data[0];
        data[0] = data[size - 1];
        data[size - 1] = null;
        size--;
        int idx = 0;
        while (true) {
            int lChild = 2 * idx + 1;
            int rChild = 2 * idx + 2;
            if ((lChild < size && nullCompare(data[idx], data[lChild]) > 0) ||
                    (rChild < size && nullCompare(data[idx], data[rChild]) > 0)) {
                int swapIdx;
                if (rChild >= size) {
                    swapIdx = lChild;
                } else if (lChild >= size) {
                    swapIdx = rChild;
                } else if (nullCompare(data[lChild], data[rChild]) < 0) {
                    swapIdx = lChild;
                } else {
                    swapIdx = rChild;
                }
                Integer tmp = data[swapIdx];
                data[swapIdx] = data[idx];
                data[idx] = tmp;
                idx = swapIdx;
            } else {
                return res;
            }
        }
    }

    public Integer peak() {
        // Returns the minimum value in the heap
        return data[0];
    }

    public int length() {
        // Returns the number of elements in the heap
        return size;
    }
}
