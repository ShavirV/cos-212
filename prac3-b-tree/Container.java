
public class Container<T extends Comparable<? super T>> {

    final int m;

    boolean isLeaf = true;
    int keyCount = 0;
    Integer[] containerIDs;
    Container<T>[] children;

    @SuppressWarnings("unchecked")
    public Container(int order) {
        m = order;

        //m-1 keys per container and max m children nodes
        containerIDs = new Integer[order - 1];
        children = new Container[order];
    }

    // Do not edit the below function as it will negatively affect your mark
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        boolean first = true;

        // Add container IDs
        for (int i = 0; i < keyCount; i++) {
            if (!first) {
                sb.append(",");
            }
            sb.append(containerIDs[i]);
            first = false;
        }
        sb.append("]");

        if (isLeaf) {
            sb.append(" {");
            sb.append("leaf");
            sb.append("}");
        }

        return sb.toString();
    }

    public boolean isFull() {
        return keyCount >= m - 1;
    }

    // HELPER FUNCTIONS FOR FUNCTIONALITY WITHIN THE NODE
    // search function
    public Container<T> searchContainer(Integer key) {
        int i = 0;
        while (i < keyCount && key.compareTo(containerIDs[i]) > 0) {
            i++;
        }
        if (i < keyCount && key.equals(containerIDs[i])) {
            return this;
        }
        if (isLeaf) {
            return this; //where key should be if it were inserted
        }
        return children[i].searchContainer(key); //trav subtree
    }

    public void nonFullInsert(int key) {
        int i = keyCount - 1; //indexing

        if (isLeaf) {
            while (i >= 0 && key < containerIDs[i]) {
                containerIDs[i + 1] = containerIDs[i];
                i--;
            }
            containerIDs[i + 1] = key;
            keyCount++;
        } else {
            while (i >= 0 && key < containerIDs[i]) {
                i--;
            }
            i++;

            //cond to split
            if (children[i].isFull()) {
                splitChild(i, children[i], key);

                if (key > containerIDs[i]) {
                    i++;
                }
            }
            children[i].nonFullInsert(key);
        }
    }

    public void splitChild(int i, Container<T> current, Integer key) {
        int mid = (m - 1) / 2; // Correct midpoint calculation
        Container<T> newNode = new Container<>(m);
        newNode.isLeaf = current.isLeaf;

        // Move half of the keys to the new node
        for (int j = 0; j < mid; j++) {
            newNode.containerIDs[j] = current.containerIDs[j + mid];
        }
        //newNode.containerIDs[0] = key;

        current.keyCount = mid;
        newNode.keyCount = mid;

        if (!current.isLeaf) {
            for (int j = 0; j <= mid; j++) {
                newNode.children[j] = current.children[j + mid];
            }
        }

        // Shift children to make room for new child
        for (int j = keyCount; j >= i; j--) {
            children[j + 1] = children[j];
        }
        children[i + 1] = newNode;

        // Shift keys to make space
        for (int j = keyCount - 1; j >= i; j--) {
            containerIDs[j + 1] = containerIDs[j];
        }
        containerIDs[i] = current.containerIDs[mid]; // Promote median key

        keyCount++;
    }

}
