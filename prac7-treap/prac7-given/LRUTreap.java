public class LRUTreap {

    public class LRUNode {
        int timestamp;
        LRUNode left, right;
        int priority = 1;

        LRUNode(int timestamp) {
        }
    }

    public int capacity;
    public int size = 0;
    public LRUNode root;

    LRUTreap(int capacity) {
    }

    // Get current size
    public int getSize() {
    }

    // Get capacity
    public int getCapacity() {
    }

    // Check if the BST is full
    public boolean isFull() {
    }

    public boolean isLeaf(LRUNode LRUNode) {
    }

    public void accessLRUNode(long timestamp) {
    }

    private LRUNode balanceAfterPriorityIncrease(LRUNode root) {

    }

    private LRUNode rightRotate(LRUNode y) {

    }

    private LRUNode leftRotate(LRUNode x) {

    }

    public void addToLRU(int timestamp) {

    }

    public void evictFromLRU(int timestamp) {
    }

    public LRUNode findLeastPriorityOldestLRUNode() {
    }

    // PLEASE DO NOT MODIFY ANY OF THE CODE BELOW AS THIS WILL NEGATIVELY IMPACT
    // YOUR MARKS
    String printTree() {
        StringBuilder sb = new StringBuilder();
        buildTreeString(root, 0, sb, "", "");
        return sb.toString();
    }

    private void buildTreeString(LRUNode LRUNode, int level, StringBuilder sb, String prefix, String childrenPrefix) {
        if (LRUNode == null)
            return;

        // Add current LRUNode to the string
        sb.append(prefix);
        sb.append(LRUNode.timestamp).append(" (p:").append(LRUNode.priority).append(")");
        sb.append('\n');

        // Create prefixes for children
        // When both children exist, use different prefixes
        if (LRUNode.left != null && LRUNode.right != null) {
            buildTreeString(LRUNode.right, level + 1, sb, childrenPrefix + "├── ", childrenPrefix + "│   ");
            buildTreeString(LRUNode.left, level + 1, sb, childrenPrefix + "└── ", childrenPrefix + "    ");
        }
        // When only right child exists
        else if (LRUNode.right != null) {
            buildTreeString(LRUNode.right, level + 1, sb, childrenPrefix + "└── ", childrenPrefix + "    ");
        }
        // When only left child exists
        else if (LRUNode.left != null) {
            buildTreeString(LRUNode.left, level + 1, sb, childrenPrefix + "└── ", childrenPrefix + "    ");
        }
    }

}