

public class UtilityNetwork {
    private String type;
    private int[][] adjacencyMatrix;

    public UtilityNetwork(String type, int numDistricts) {
        if (!"POWER".equals(type) && !"TRANSPORTATION".equals(type) && !"WATER".equals(type)){
            throw new IllegalArgumentException("Invalid type. Must be 'POWER', 'TRANSPORTATION', or 'WATER'." + type) ;
        }

        if (numDistricts <= 0){ //<= or < not sure
            throw new IllegalArgumentException("Number of districts must be greater than or equal 0.");
        }

        this.type = type;
        this.adjacencyMatrix = new int[numDistricts][numDistricts];
        //init to all 0s
        for (int i = 0; i < numDistricts; i++){
            for (int j = 0; j < numDistricts; j++){
                adjacencyMatrix[i][j] = 0;
            }
        }
    }

    public void addConnection(int from, int to, int weight) {
        if (from > adjacencyMatrix[0].length || from < 0
        || to > adjacencyMatrix[0].length || to < 0){
            throw new IllegalArgumentException("Invalid district indices.");
        }
        
        if (weight < 0){
            throw new IllegalArgumentException("Weight must be greater than 0.");
        }

        //undirected connection so symmetric [i][j] == [j][i]
        adjacencyMatrix[to][from] = weight;
        adjacencyMatrix[from][to] = weight;
    }

    public void addTransportConnection(int from, int to, int weight) {
        if (from > adjacencyMatrix[0].length || from < 0
        || to > adjacencyMatrix[0].length || to < 0){
            throw new IllegalArgumentException("Invalid district indices.");
        }
        
        if (weight < 0){
            throw new IllegalArgumentException("Weight must be greater than 0.");
        }
        
        //same idea but only [from][to]
        adjacencyMatrix[from][to] = weight;
    }

    public int getWeight(int from, int to) {
        if (from > adjacencyMatrix[0].length || from < 0
        || to > adjacencyMatrix[0].length || to < 0){
            return 0;
        }

        return adjacencyMatrix[from][to];
    }

    public boolean hasConnection(int from, int to) {
        if (from > adjacencyMatrix[0].length || from < 0
            || to > adjacencyMatrix[0].length || to < 0){
                return false;
            }

        return adjacencyMatrix[from][to] > 0;
    }

    public String getType() {
        return type;
    }

    public int[][] getAdjacencyMatrix() {
        return adjacencyMatrix;
    }

    public int getNumDistricts() {
        return adjacencyMatrix[0].length;
    }

    // DO NOT MODIFY THIS METHOD AS IT WILL NEGATIVELY AFFECT YOUR MARKS
    public String printNetwork() {
        int n = adjacencyMatrix.length;
        StringBuilder output = new StringBuilder();

        output.append("    ");
        for (int i = 0; i < n; i++) {
            output.append(String.format("%3d ", i));
        }
        StringBuilder separator = new StringBuilder();
        for (int i = 0; i < n; i++) {
            separator.append("----");
        }
        output.append("\n    ").append(separator).append("\n");

        for (int i = 0; i < n; i++) {
            output.append(String.format("%2d | ", i));
            for (int j = 0; j < n; j++) {
                output.append(String.format("%3d ", adjacencyMatrix[i][j]));
            }
            output.append("\n");
        }

        output.append("\n  Connections:\n");
        boolean hasConnections = false;
        if ("TRANSPORTATION".equals(type)) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (adjacencyMatrix[i][j] > 0) {
                        output.append(String.format(" District %d --> District %d (Weight: %d)\n",
                                i, j, adjacencyMatrix[i][j]));
                        hasConnections = true;
                    }
                }
            }
        } else {
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) { // Only print each connection once
                    if (adjacencyMatrix[i][j] > 0) {
                        output.append(String.format("    District %d <--> District %d (Weight: %d)\n",
                                i, j, adjacencyMatrix[i][j]));
                        hasConnections = true;
                    }
                }
            }
        }

        if (!hasConnections) {
            output.append("    No connections\n");
        }

        return output.toString();
    }
}