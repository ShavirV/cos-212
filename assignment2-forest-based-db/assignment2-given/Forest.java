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
    }

    public void remove(Data data) {
    }

    public Data[] search(Data data) {
    }

}
