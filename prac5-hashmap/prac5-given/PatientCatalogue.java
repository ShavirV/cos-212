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
       
    }

    public int getBucketIndex(String key) {
        
    }

    public V addRecord(String key, V value) {
        
    }

    public V deleteRecord(String key) {
        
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
