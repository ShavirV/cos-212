public class PatientCatalogue<V> {
    // Record class for the linked lists used in each bucket
    private static class Record<V> {
        String key;
        V value;
        Record<V> next;

        Record(String key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    private Record<V>[] buckets; // Array of linked lists
    private final HashFunctions primaryHashFunction;
    private final HashFunctions secondaryHashFunction;
    private final HashFunctions tertiaryHashFunction;

    @SuppressWarnings("unchecked")
    public PatientCatalogue(int capacity, HashFunctions primary, HashFunctions secondary, HashFunctions tertiary) {
       this.buckets = new Record[capacity];
       this.primaryHashFunction = primary;
       this.secondaryHashFunction = secondary;
       this.tertiaryHashFunction = tertiary;
    }

    public int getBucketIndex(String key) {
        if (key == null || key.isEmpty()) return -1;
        int primary = primaryHashFunction.hash(key);
        //System.out.println("Primary hash for " + key + ": " + primary);
        if (primary == -1) return -1;
        int secondary = secondaryHashFunction.hash(String.valueOf(primary));
        //System.out.println("Secondary hash: " + secondary);
        int tertiary = tertiaryHashFunction.hash(String.valueOf(secondary));
        //System.out.println("Tertiary hash (bucket index): " + (Math.abs(tertiary) % buckets.length));
        return Math.abs(tertiary) % buckets.length;
    }

    public V addRecord(String key, V value) {
        int index = getBucketIndex(key);
        if (index == -1) return null;
        
        Record<V> current = buckets[index];
        while (current != null) {
            if (current.key.equals(key)) {
                V oldValue = current.value;
                current.value = value;
                return oldValue;
            }
            current = current.next;
        }
        
        Record<V> newRecord = new Record<>(key, value);
        newRecord.next = buckets[index];
        buckets[index] = newRecord;
        return null;
    }

    public V deleteRecord(String key) {
        if (key == null || key.isEmpty()) return null; // Edge case: Null or empty key

        int index = getBucketIndex(key);
        if (index == -1 || buckets[index] == null) return null; // Edge case: Invalid index or empty bucket
    
        Record<V> current = buckets[index];
        Record<V> prev = null;
    
        while (current != null) {
            if (current.key.equals(key)) {
                V deletedValue = current.value;
                if (prev == null) {
                    // Deleting the head of the list
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next; // Bypass the deleted node
                }
                return deletedValue; // Return the deleted value
            }
            prev = current;
            current = current.next;
        }
        
        return null; // Key not found
    }

//DO NOT MODIFY THIS METHOD AS IT WILL NEGATIVELY AFFECT YOUR MARKS
    public String printMap() {
        StringBuilder result = new StringBuilder();
        result.append("\n========== HASH MAP STRUCTURE ==========\n");

        for (int i = 0; i < buckets.length; i++) {
            Record<V> current = buckets[i];

            result.append("Bucket[").append(i).append("]: ");

            if (current == null) {
                result.append("[ empty ]\n");
                continue;
            }

            result.append("[ ").append(current.key).append(":").append(current.value).append(" ]");
            current = current.next;

            while (current != null) {
                result.append(" --> [ ").append(current.key).append(":").append(current.value).append(" ]");
                current = current.next;
            }
            result.append("\n");
        }

        return result.toString();
    }

}
