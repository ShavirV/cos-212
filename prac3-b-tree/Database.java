
public class Database<T extends Comparable<? super T>> {

    Container<T> firstContainer;
    int m;

    public Database(int m) {
        firstContainer = null;
        this.m = m;
    }

    //traverse the B-Tree
    public Container<T> findContainer(int containerID) {
        if (firstContainer == null) {
            return null;
        }
        return firstContainer.searchContainer(containerID);
    }

    public void addContainerRecord(int containerID) {
        if (firstContainer == null) {
            firstContainer = new Container<>(m);
            firstContainer.isLeaf = true;
            firstContainer.containerIDs[0] = containerID;
            firstContainer.keyCount = 1;
        } else {
            if (firstContainer.isFull()) {
                // Split the root
                Container newRoot = new Container<>(m);
                newRoot.isLeaf = false;
                newRoot.children[0] = firstContainer;

                // Split the firstContainer and promote median
                newRoot.splitChild(0, firstContainer, containerID);
                firstContainer = newRoot;
            } else {
                firstContainer.nonFullInsert(containerID);
            }
        }
    }

    // Count the total number of container IDs in the B-Tree
    public int countContainerIDs() {
        if (firstContainer == null || firstContainer.keyCount == 0) {
            return 0;  // No keys
        }

        return countContainerIDs(firstContainer);
    }

    // Helper method to count container IDs in a container recursively
    private int countContainerIDs(Container<T> node) {
        int count = node.keyCount;  // Start with the number of container IDs in this node

        // If the node is not a leaf, traverse the children and count container IDs
        if (!node.isLeaf) {
            for (int i = 0; i <= node.keyCount; i++) {
                if (node.children[i] != null) {
                    count += countContainerIDs(node.children[i]);
                }
            }
        }

        return count;
    }

    // Count the total number of records in the B-Tree
    public int countRecords() {
        if (firstContainer == null) {
            return 0;  // No records in the tree
        }

        return countRecords(firstContainer);
    }

    // Helper method to count records recursively in a container
    private int countRecords(Container<T> node) {
        int count = 1;

        // If the node is not a leaf, traverse the children and count records
        if (!node.isLeaf) {
            for (int i = 0; i <= node.keyCount; i++) {
                if (node.children[i] != null) {
                    count += countRecords(node.children[i]);
                }
            }
        }

        return count;
    }

    //  Do not edit the below functions as it will negatively affect your mark
    public String printTree() {
        if (firstContainer == null) {
            return "Empty tree";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("\nTree structure:\n");
        sb.append(printNode(firstContainer, "", true));
        return sb.toString();
    }

    private String printNode(Container<T> node, String prefix, boolean isTail) {
        if (node == null) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        sb.append(prefix).append(isTail ? "└── " : "├── ").append(node.toString()).append("\n");

        if (!node.isLeaf) {
            // Print all children except the last
            for (int i = 0; i < node.keyCount && i < node.children.length - 1; i++) {
                if (node.children[i] != null) {
                    sb.append(printNode(node.children[i],
                            prefix + (isTail ? "    " : "│   "),
                            false));
                }
            }

            if (node.keyCount < node.children.length && node.children[node.keyCount] != null) {
                sb.append(printNode(node.children[node.keyCount],
                        prefix + (isTail ? "    " : "│   "),
                        true));
            }
        }
        return sb.toString();
    }

}
