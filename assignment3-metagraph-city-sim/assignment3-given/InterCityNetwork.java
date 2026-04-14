import java.util.Arrays;

public class InterCityNetwork {

    public static class Node {
        int targetCity;
        int sourceDistrict;
        int targetDistrict;
        int weight;
        Node next;

        public Node(int targetCity, int sourceDistrict, int targetDistrict, int weight) {

        }

        public String toString() {
            return String.format("Node{targetCity=%d, sourceDistrict=%d, targetDistrict=%d, weight=%d}",
                    targetCity, sourceDistrict, targetDistrict, weight);
        }
    }

    private Node[] adjacencyList;

    public InterCityNetwork(int numCities) {
    }

    public void addConnection(int fromCity, int toCity, int fromDistrict, int toDistrict, int weight) {

    }

    public String colorIntercityWithBrelaz(MetaCity[] cities) {

    }

    public Node[] getAdjacencyList() {
    }

    private String getColorName(int color) {

    }

    // DO NOT ALTER THIS METHOD AS IT WILL NEGATIVELY IMPACT YOUR MARKS

    public String printCompactFinalColoring(MetaCity[] cities, int[] colors, int[] saturation,
            int[] uncoloredNeighbors) {
        StringBuilder result = new StringBuilder();
        result.append("=== Final Coloring ===\n");
        for (int i = 0; i < colors.length; i++) {
            result.append(String.format("%-12s: %-6s (DSATUR=%d, Uncolored=%d)\n",
                    cities[i].getName(),
                    getColorName(colors[i]),
                    saturation[i],
                    uncoloredNeighbors[i]));
        }
        return result.toString();
    }

    // DO NOT ALTER THIS METHOD AS IT WILL NEGATIVELY IMPACT YOUR MARKS
    public String printConnections(MetaCity[] cities) {
        StringBuilder result = new StringBuilder();
        boolean hasConnections = false;

        for (int i = 0; i < adjacencyList.length; i++) {
            if (adjacencyList[i] != null) {
                String cityName = cities[i].getName();

                Node current = adjacencyList[i];
                while (current != null) {
                    String targetCityName = cities[current.targetCity].getName();
                    String sourceDistrictName = cities[i].getDistrict(current.sourceDistrict).getName();
                    String targetDistrictName = cities[current.targetCity].getDistrict(current.targetDistrict)
                            .getName();

                    result.append(String.format("%s (%s) ---> %s (%s) [Weight: %d]\n",
                            cityName, sourceDistrictName,
                            targetCityName, targetDistrictName,
                            current.weight));

                    hasConnections = true;
                    current = current.next;
                }
            }
        }

        if (!hasConnections) {
            result.append("No intercity connections\n");
        }

        return result.toString();
    }
}