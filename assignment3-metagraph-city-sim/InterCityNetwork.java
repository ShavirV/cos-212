import java.util.Arrays;

public class InterCityNetwork {

    public static class Node {
        int targetCity;
        int sourceDistrict;
        int targetDistrict;
        int weight;
        Node next;

        public Node(int targetCity, int sourceDistrict, int targetDistrict, int weight) {
            this.targetCity = targetCity;
            this.sourceDistrict = sourceDistrict;
            this.targetDistrict = targetDistrict;
            this.weight = weight;
        }

        public String toString() {
            return String.format("Node{targetCity=%d, sourceDistrict=%d, targetDistrict=%d, weight=%d}",
                    targetCity, sourceDistrict, targetDistrict, weight);
        }
    }

    private Node[] adjacencyList;

    public InterCityNetwork(int numCities) {
        this.adjacencyList = new Node[numCities];
    }

    public void addConnection(int fromCity, int toCity, int fromDistrict, int toDistrict, int weight) {
        //bidirectional connections between 2 districts
        //create nodes with data for both 
        Node fromNode = new Node(toCity, fromDistrict, toDistrict, weight);   
        Node toNode = new Node(fromCity, toDistrict, fromDistrict, weight);

        //the spec is speaking the language of gods (i dont know what its saying)
        //index in adjacency list is the fromCity? makes sense since that way all data in each node is 'complete'
        fromNode.next = adjacencyList[fromCity];
        adjacencyList[fromCity] = fromNode;

        toNode.next = adjacencyList[toCity];
        adjacencyList[toCity] = toNode; 
    }

    //who is Brelaz and why are they doing segregation i dont want to do it with them
    public String colorIntercityWithBrelaz(MetaCity[] cities) {
        int n = cities.length;

        //check for 0 length. idk why its 0 length exactly
         if (n == 0 || adjacencyList == null || adjacencyList.length != n) {
            return "";
        }

        int[] colors = new int[n];
        int[] saturation = new int[n];
        int[] uncoloredNeighbours = new int[n];
        Arrays.fill(colors, -1); //all start with -1 for uncolored

        //adjacency matrix 
        boolean[][] neighbours = new boolean[n][n];
        for (int i = 0; i < n; i++){
            Node current = adjacencyList[i];
            while (current != null){
                //bidirectional connection
                neighbours[i][current.targetCity] = true;
                neighbours[current.targetCity][i] = true;
                current = current.next;
            }
        }
        //initialise uncolored neighbours
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (neighbours[i][j]) count++;
            }
            uncoloredNeighbours[i] = count;
        }
        
        for (int i = 0; i < n; i++) {
            // Select node with highest saturation (and highest degree as tie-breaker)
            int selected = -1;
            for (int j = 0; j < n; j++) {
                if (colors[j] == -1) {
                    if (selected == -1 || 
                    saturation[j] > saturation[selected] ||
                    (saturation[j] == saturation[selected] && uncoloredNeighbours[j] > uncoloredNeighbours[selected])) {
                        selected = j;
                    }
                }
            }

            //make sure that selection works
            if (selected == -1) break;
        
        //determine available colors
        boolean[] unavailableColors = new boolean[5];
        for (int j = 0; j < n; j++) {
            if (neighbours[selected][j] && colors[j] != -1) {
                unavailableColors[colors[j]] = true;
            }
        }
        
        //assign the lowest possible color
        int assignedColor = -1;
        for (int c = 0; c < 5; c++) {
            if (!unavailableColors[c]) {
                assignedColor = c;
                break;
            }
        }
        colors[selected] = assignedColor;
        
        //update neighbors saturation and uncoloredNeighbor count
        for (int j = 0; j < n; j++) {
            if (neighbours[selected][j] && colors[j] == -1) {
                uncoloredNeighbours[j]--;
                boolean[] neighborUsed = new boolean[5];
                
                for (int k = 0; k < n; k++) {
                    if (neighbours[j][k] && colors[k] != -1) {
                        neighborUsed[colors[k]] = true;
                    }
                }
                int sat = 0;
                for (boolean used : neighborUsed) if (used) sat++;
                saturation[j] = sat;
            }
        }
    }
    
    //i assume we use the given function for this
    return printCompactFinalColoring(cities, colors, saturation, uncoloredNeighbours);

    }
    
    public Node[] getAdjacencyList() {
        return this.adjacencyList;
    }

    private String getColorName(int color) {
        switch (color){
            case 0: return "Red";
            case 1: return "Green";
            case 2: return "Blue";
            case 3: return "Yellow";
            case 4: return "Purple";
            default: return "";
        }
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