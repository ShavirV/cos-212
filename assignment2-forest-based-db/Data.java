public class Data implements Comparable<Data> {
    public String data;
    public int index;

    public Data(String data, int index) {
        this.data = data;
        this.index = index;
    }

    public int hashCode() {
        return data.hashCode();
    }

    public boolean equals(Data obj) {
        return data.equals(obj.data);
    }

    public int compareTo(Data o) {
        return data.compareTo(o.data);
    }

    public String toString() {
        return String.valueOf(index) + ":" + data.toString();
    }

}
