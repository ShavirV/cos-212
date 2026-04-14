public class Database {
    String[][] table;
    String[] columnNames;
    Forest[] indexedColumn;

    public Database(String... columns) {
        this.columnNames = columns;
        table = new String[0][columns.length];
        indexedColumn = new Forest[columns.length];
    }

    public String toString() {
        String res = "";
        int[] allRows = new int[table.length];
        for (int i = 0; i < allRows.length; i++) {
            allRows[i] = i;
        }
        res += rowsToStr(allRows);
        for (int c = 0; c < columnNames.length; c++) {
            if (indexedColumn[c] != null) {
                res += "Forest[" + columnNames[c] + "]\n";
                res += indexedColumn[c] + "\n";
                for (int i = 0; i < 6 + 20 * columnNames.length; i++) {
                    res += "=";
                }
                res += "\n";
            }
        }
        return res;
    }

    private String rowsToStr(int[] rows) {
        String res = "";
        for (int i = 0; i < 6 + 20 * columnNames.length; i++) {
            res += "=";
        }
        res += "\n";
        res += forceLength("Index", 6);
        for (int c = 0; c < columnNames.length; c++) {
            res += forceLength(columnNames[c], 20);
        }
        res += "\n";
        for (int i = 0; i < 6 + 20 * columnNames.length; i++) {
            res += "=";
        }
        res += "\n";

        for (int r : rows) {
            if (table[r] != null) {
                res += forceLength(String.valueOf(r), 6);
                for (int c = 0; c < columnNames.length; c++) {
                    res += forceLength(table[r][c].toString(), 20);
                }
                res += "\n";
            }
        }
        for (int i = 0; i < 6 + 20 * columnNames.length; i++) {
            res += "=";
        }
        res += "\n";

        return res;
    }

    private String forceLength(String inp, int length) {
        if (inp.length() > length) {
            return inp.substring(0, length - 3) + "...";
        }
        return String.format("%-" + length + "s", inp);
    }

    public void createIndex(int forestSize, String... columns) {
    }

    public void insert(String... values) {
    }

    public String selectAll(String... values) {
    }

    public void removeAll(String... values) {

    }
}
