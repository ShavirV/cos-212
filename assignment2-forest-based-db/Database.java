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
            if (table[r] != null && table[r][0] != null) {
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

    //any number of column strings 
    public void createIndex(int forestSize, String... columns) {
        //best guess is that we make the forest for the specified columns sized to forestSize
        //so 3 and 'name' means make the name column have a forest of 3 trees? 
        
        //iterate through passed in strings and check if in columnNames
        //O(n^2) ahh solution because im scared to use sets or maps
        for (int i = 0; i < columns.length; i++){
            int j;
            for (j = 0; j < columnNames.length; j++){
                if (columns[i].equals(columnNames[j]) && indexedColumn[j] != null){
                    //can overwrite this since the data is also stored in table
                    indexedColumn[j] = new Forest(forestSize);
                    //i forgot to copy over data i think thats why ive been getting cooked
                    for (int k = 0; k < table.length; k++){
                        if (table[k] != null){
                            indexedColumn[j].insert(new Data(table[k][j], k)); //not sure if k is correct here
                        }
                    }
                    //match found so move on
                    break;
                }
            }
        }
    }

    //all input will be valid so no checking on values array
    public void insert(String... values) {
        //loop through and first look for null rows
        int insertIdx = -1;
        for (int i = 0; i < table.length; i++){
            if (table[i] == null || table[i][0] == null){
                insertIdx = i;
                break;
            }
        }
        
        //if we need to grow the table
        if (insertIdx == -1){
            String[][] newTable = new String[table.length + 1][columnNames.length + 1];
            //copy over (i gotta check if arraycopy is a newer java thing vs code keeps whining)
            for (int i = 0; i < table.length; i++){
                newTable[i] = table[i];
            }
            insertIdx = table.length;
            table = newTable;
        }
        //actually insert the data
        table[insertIdx] = values;
        //now insert data from the tuple into the respective tree in the forest
        //this is probably incorrect
        for (int i = 0; i < values.length; i++){
            if (indexedColumn[i] != null){
                indexedColumn[i].insert(new Data(values[i], insertIdx));
            }
        }
    }

    public String selectAll(String... values) {
        String ret = "";
    
        int[] validRowIdx = new int[table.length]; //max possible matches
        int matchCount = 0;
        int rowNum = 0;
    
        for (String[] row : table) {
            //prevent some npe by skippping null rows
            if (row == null) {
                rowNum++;
                continue;
            }
    
            boolean valid = true;
    
            for (int i = 0; i < values.length; i++) {
                String[] currentValue = values[i].split("==");
                if (currentValue.length != 2) {
                    valid = false;
                    break; //invalid input (though i dont think this is needed)
                }
                
                //key value pair
                String key = currentValue[0].trim();
                String expected = currentValue[1].trim();
    
                int colIndex = -1;
                for (int j = 0; j < columnNames.length; j++) {
                    if (columnNames[j].equals(key)) {
                        colIndex = j;
                        break;
                    }
                }
                
                //not found
                if (colIndex == -1 || row[colIndex] == null || !row[colIndex].equals(expected)) {
                    valid = false;
                    break;
                }
            }
    
            if (valid) {
             validRowIdx[matchCount++] = rowNum;
            }
    
            rowNum++;
        }
    
        //now convert matchCount worth of validRowIdx to proper array
        int[] trimmed = new int[matchCount];
        for (int i = 0; i < matchCount; i++) {
            trimmed[i] = validRowIdx[i];
        }
    
        return rowsToStr(trimmed);
    }
    
    

    //use the same logic as the previous functions
    //which is to say not much logic at all that shit is spaghetti
    public void removeAll(String... values) {
        //traverse the columns, looking for a column name match to get an index to search in the table
        //then traverse down the table, looking for matches for that column field
        for (int row = 0; row < table.length; row++) {
            //prevent npe by skipping nulls
            if (table[row] == null){
                continue;
            }
            boolean valid = true;
            //check if each row meets the requirements then add to string if valid
            for (int i = 0; i < values.length; i++){
                //now look for the key in columns and match that to a column name
                //i misread the spec, format is key==value 
                String[] currentValue = values[i].split("==");
                int j;
                for (j = 0; j < columnNames.length; j++){
                    if (columnNames[j].equals(currentValue[0])){ //check for match, now j is the column in table
                        break;
                    } 
                }
                //now have all the info we need to make the comparison
                //NPE HERE, ADDED EXTRA NULL CHECKS 
                if (table[row] == null || table[row][j] == null ||
                    !table[row][j].equals(currentValue[1])){
                    valid = false;
                    break; //may be wrong and exit the whole thing idk
                }
            }
            if (valid){
                //remove from each forest
                for (int i = 0; i < indexedColumn.length; i++){
                    //check value in row and remove matches
                    if (indexedColumn[i] != null){
                        indexedColumn[i].remove(new Data(table[row][i], row)); //not sure about the index value
                    }
                }
                //just null the row, maybe it will work
                table[row] = null;
            }
        }
    }
}
