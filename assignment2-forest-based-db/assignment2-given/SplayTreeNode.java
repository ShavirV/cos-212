public class SplayTreeNode {
    public Data[] data;
    public SplayTreeNode left;
    public SplayTreeNode right;

    public SplayTreeNode() {
        data = new Data[0];
    }

    public SplayTreeNode(Data data) {
        this.data = new Data[1];
        this.data[0] = data;
    }

    public Data getData() {
        if (data.length == 0) {
            return null;
        }
        return data[0];
    }

    public void addData(Data newData) {
        Data[] newArr = new Data[data.length + 1];
        for (int i = 0; i < data.length; i++) {
            newArr[i] = data[i];
        }
        newArr[data.length] = newData;
        data = newArr;
    }

    @Override
    public String toString() {
        String retVal = "";
        for (int i = 0; i < data.length; i++) {
            if (i != 0) {
                retVal += ",";
            }
            retVal += data[i].toString();
        }
        return "[" + retVal + "]";
    }
}
