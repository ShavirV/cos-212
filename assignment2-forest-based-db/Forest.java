public class Forest {
    public SplayTree[] trees;

    public Forest(int size) {
        trees = new SplayTree[size];
        for (int i = 0; i < size; i++) {
            trees[i] = new SplayTree();
        }
    }

    @Override
    public String toString() {
        String res = "";
        for (int i = 0; i < trees.length; i++) {
            res += "Tree " + String.valueOf(i) + ": " + trees[i].toStringOneLine()+"\n";
        }
        return res;
    }

    public void insert(Data data) {
        if (data == null){
            return;
        }
        //get tree to insert into
        //indices will never be null so just add to tree
        int treeIndex = Math.abs(data.hashCode()) % trees.length;
        trees[treeIndex].insert(data);
    }

    public void remove(Data data) {
        //same thing, get the tree that it should be in and remove from there
        //everything is handled by splayTree
        if (data == null){
            return;
        }

        int treeIndex = Math.abs(data.hashCode()) % trees.length;
        trees[treeIndex].remove(data);
    }

    public Data[] search(Data data) {
        if (data == null){
            return null;
        }

        int treeIndex = Math.abs(data.hashCode()) % trees.length;
        trees[treeIndex].access(data);
        //not found
        SplayTreeNode rootNode = trees[treeIndex].root;
        if (rootNode != null && rootNode.getData().equals(data)){
            return trees[treeIndex].root.data;
        }
        return null;
    }

}
