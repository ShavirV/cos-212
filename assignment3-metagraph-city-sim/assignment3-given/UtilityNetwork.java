public class UtilityNetwork {
    private String type;
    private int[][] adjacencyMatrix;

    public UtilityNetwork(String type, int numDistricts) {

    }

    public void addConnection(int from, int to, int weight) {

    }

    public void addTransportConnection(int from, int to, int weight) {

    }

    public int getWeight(int from, int to) {
    }

    public boolean hasConnection(int from, int to) {
    }

    public String getType() {
    }

    public int[][] getAdjacencyMatrix() {
    }

    public int getNumDistricts() {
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