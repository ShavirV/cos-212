public class File {
    private Integer[] data;
    private int runSize;

    public File() {
        // Creates an empty File
        runSize = -1;
        data = new Integer[0];
    }

    public File(Integer... data) {
        // Creates a file using the passed-in array
        runSize = -1;
        this.data = data;
    }

    public int getRunSize() {
        // Returns the runSize
        return runSize;
    }

    public void setRunSize(int runSize) {
        // Changes the runSize
        this.runSize = runSize;
    }

    public int length() {
        // Returns the number of elements in the file
        return data.length;
    }

    @Override
    public String toString() {
        // Returns string representation of the file
        String res = "(" + String.valueOf(runSize) + ") ";
        for (int i = 0; i < data.length; i++) {
            if (runSize != -1) {
                res += (i % runSize == 0 ? "| " : "");
            }
            res += (i == 0 ? "" : " ") + (data[i] == null ? "-" : data[i]);
        }
        if (runSize != -1 && data.length > 0) {
            res += "|";
        }
        return res;
    }

    public void addData(Integer d) {
        // Adds the passed-in data at the end of the file
        Integer[] newData = new Integer[data.length + 1];
        for (int i = 0; i < data.length; i++) {
            newData[i] = data[i];
        }
        newData[data.length] = d;
        data = newData;
    }

    public Integer showData() {
        // Returns the first element in the file. Returns null if the file is empty
        if (data.length == 0) {
            return null;
        }
        return data[0];
    }

    public Integer removeData() {
        // Returns and removes the first element in the file. Returns null if the file
        // is empty
        Integer ret = showData();
        if (data.length != 0) {
            Integer[] newData = new Integer[data.length - 1];
            for (int i = 0; i < newData.length; i++) {
                newData[i] = data[i + 1];
            }
            data = newData;
        }
        return ret;
    }

    public static void printFiles(File[] files) {
        // Prints out an array of files with nice formatting
        System.out.println("====================");
        for (int i = 0; i < files.length; i++) {
            System.out.println("File " + (i + 1) + " : " + files[i]);
        }
        System.out.println("====================");
    }
}
