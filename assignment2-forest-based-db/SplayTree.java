

public class SplayTree {
    public SplayTreeNode root;

    //empty splay tree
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

    //this is the important one, will be called by other things 
    public void access(Data value) {
        root = splay(value, root);
    }

    public void insert(Data value) {
        if (value == null) return;
    
        if (root == null) {
            root = new SplayTreeNode(value);
            return;
        }
    
        //splay on value for easy insertion 
        root = splay(value, root);
    
        int cmp = value.compareTo(root.getData());
        if (cmp == 0) {
            //duplicate key, append to the same node
            root.addData(value);
        } else {
            SplayTreeNode newNode = new SplayTreeNode(value);
            if (cmp < 0) {
                // Insert as new root with current root on the right
                newNode.left = root.left;
                newNode.right = root;
                root.left = null;
            } else {
                // Insert as new root with current root on the left
                newNode.right = root.right;
                newNode.left = root;
                root.right = null;
            }
            root = newNode;
        }
    }
    

    public void remove(Data value) {
        //will remove all occurences so no special cases for multiple values 
        if (root == null){
            return;
        }
        //this will change the tree structure and leave the value at root if found
        root = splay(value, root);
        //not found case
        if (!root.getData().equals(value)){
            return;
        }
        //found so rearrange tree to lose access to deleted node
        SplayTreeNode newTree = new SplayTreeNode();
        if (root.left == null){
            newTree = root.right;
        }
        else{
            //get max in left subtree and splay it to the root
            newTree = root.left;
            newTree = splay(value, newTree);
            newTree.right = root.right;
        }
        root = newTree;
    }

    private SplayTreeNode splay(Data target, SplayTreeNode root) {
        if (root == null) return null;
    
        SplayTreeNode header = new SplayTreeNode(); // Dummy node
        SplayTreeNode leftTreeMax = header;
        SplayTreeNode rightTreeMin = header;
    
        while (true) {
            int cmp = target.compareTo(root.getData());
    
            if (cmp < 0) {
                if (root.left == null) break;
    
                if (target.compareTo(root.left.getData()) < 0) {
                    // Zig-zig (right rotation)
                    root = rightRotate(root);
                    if (root.left == null) break;
                }
    
                // Link root into right tree
                rightTreeMin.left = root;
                rightTreeMin = root;
                root = root.left;
            }
            else if (cmp > 0) {
                if (root.right == null) break;
    
                if (target.compareTo(root.right.getData()) > 0) {
                    // Zig-zig (left rotation)
                    root = leftRotate(root);
                    if (root.right == null) break;
                }
    
                // Link root into left tree
                leftTreeMax.right = root;
                leftTreeMax = root;
                root = root.right;
            }
            else {
                break;
            }
        }
    
        // Reassemble
        leftTreeMax.right = root.left;
        rightTreeMin.left = root.right;
        root.left = header.right;
        root.right = header.left;
    
        return root;
    }
    
    

    //these helper functions are all copy pasted from my treap which is copy pasted from my red black tree so it probably doesnt work
    //channges have been made to the rotate functions, since its top down, rotate around the child which is much easier
    private SplayTreeNode rightRotate(SplayTreeNode y) {
        SplayTreeNode x = y.left;
        if (x == null) return y;
        y.left = x.right;
        x.right = y;
        return x;
    }

    private SplayTreeNode leftRotate(SplayTreeNode x) {
        SplayTreeNode y = x.right;
        if (y == null) return x;
        x.right = y.left;
        y.left = x;
        return y;
    }
}
