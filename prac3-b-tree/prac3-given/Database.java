
public class Database<T extends Comparable<? super T>> {
    Container<T> firstContainer;
    int m;

    public Database(int m) {
        // impliment this function
    }

    public Container<T> findContainer(int containerID) {
        // impliment this function

    }

    public void addContainerRecord(int containerID) {
        // impliment this function

    }

    public int countContainerIDs() {
        // impliment this function
    }

    public int countRecords() {
        // return countRecords(firstContainer);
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
