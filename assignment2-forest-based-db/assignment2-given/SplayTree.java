public class SplayTree {
    SplayTreeNode root;

    public SplayTree() {
    }

    public SplayTree(String input) {
        root = strToDataNode(input);
    }

    private SplayTreeNode strToDataNode(String input) {
        if (input.equals("Empty Tree")) {
            return null;
        }

        input = input.substring(1, input.length() - 1);
        if (input.equals("")) {
            return null;
        }
        String dataStr = input.substring(1, input.indexOf('{') - 1);
        input = input.substring(input.indexOf('{') + 1);
        SplayTreeNode retVal;
        if (dataStr.contains(",")) {
            retVal = new SplayTreeNode();
            while (dataStr.contains(",")) {
                retVal.addData(strToData(dataStr.substring(0, dataStr.indexOf(','))));
                dataStr = dataStr.substring(dataStr.indexOf(',') + 1);
            }
            retVal.addData(strToData(dataStr));
        } else {
            retVal = new SplayTreeNode(strToData(dataStr));
        }
        String leftChild = "{";
        int numBraces = 1;
        while (numBraces != 0) {
            leftChild += input.charAt(0);
            if (input.charAt(0) == '{') {
                numBraces++;
            } else if (input.charAt(0) == '}') {
                numBraces--;
            }
            input = input.substring(1);
        }
        retVal.left = strToDataNode(leftChild);
        retVal.right = strToDataNode(input);
        return retVal;
    }

    private Data strToData(String value) {
        String[] dataStrs = value.split(":");
        return new Data(dataStrs[1], Integer.valueOf(dataStrs[0]));
    }

    public String toString() {
        return (root == null ? "Empty Tree\n" : toStringOneLine() + "\n" + toString(root, "", true));
    }

    private String toString(SplayTreeNode node, String prefix, boolean end) {
        String res = "";
        if (node.right != null) {
            res += toString(node.right, prefix + (end ? "│   " : "    "), false);
        }
        res += prefix + (end ? "└── " : "┌── ") + node.toString() + "\n";
        if (node.left != null) {
            res += toString(node.left, prefix + (end ? "    " : "│   "), true);
        }
        return res;
    }

    public String toStringOneLine() {
        return (root == null ? "Empty Tree" : toStringOneLine(root));
    }

    private String toStringOneLine(SplayTreeNode ptr) {
        if (ptr == null) {
            return "{}";
        }
        return "{" + ptr.toString() + toStringOneLine(ptr.left)
                + toStringOneLine(ptr.right) + "}";
    }

    public void access(Data value) {
    }

    public void insert(Data value) {
    }

    public void remove(Data value) {
    }
}
