
public class MetaCity {
    private String name;
    private District[] districts;
    private UtilityNetwork[] utilityNetworks;
    boolean[] blockedDistricts;

    //the spec feels like its built upside down so im starting here
    public MetaCity(String name, int numDistricts) {
        this.name = name;
        this.districts = new District[numDistricts];
        //pre configure the utility network so adding can be easy
        utilityNetworks = new UtilityNetwork[3];
        //REQUIRED TO BE IN THIS ORDER 
        utilityNetworks[0] = new UtilityNetwork("POWER", numDistricts);
        utilityNetworks[1] = new UtilityNetwork("WATER", numDistricts);
        utilityNetworks[2] = new UtilityNetwork("TRANSPORTATION", numDistricts);

        //i dont know what this even is
        blockedDistricts = new boolean[numDistricts];
        for (int i = 0; i < numDistricts; i++) blockedDistricts[i] = false;
    }

    public void addDistrict(int index, String name) {
        //validate index
        if (index < 0 || index >=  districts.length){
            throw new IllegalArgumentException("Index out of bounds for districts array.");
        }
        //name
        if (name == null){
            throw new IllegalArgumentException("District name cannot be null or empty.");
        }
        //duplication
        if (districts[index] != null){
            throw new IllegalStateException("A district already exists at this index.");
        }

        //not sure about the index, if it should match the global id or what
        districts[index] = new District(index, name);
    }

    public void addUtilityConnection(String utilityType, int from, int to, int weight) {
        //adds one connection 
        switch (utilityType){
            case "POWER":
                utilityNetworks[0].addConnection(from, to, weight);
            break;
            case "WATER":
                utilityNetworks[1].addConnection(from, to, weight);
            break;
            case "TRANSPORTATION":
                utilityNetworks[2].addTransportConnection(from, to, weight);
            break;
            default: //do nothing?
        }
    }

    public String getName() {
        return name;
    }

    public District getDistrict(int index) {
        if (index < 0 || index > districts.length){
            return null;
        }
        return districts[index];
    }

    public District[] getDistricts() {
        return districts;
    }

    public UtilityNetwork getUtilityNetwork(String type) {
        switch (type){
            case "POWER":
                return utilityNetworks[0];
            case "WATER":
                return utilityNetworks[1];
            case "TRANSPORTATION":
                return utilityNetworks[2];
            default: //invalid
                return null;
        }
    }

    public String dfsTransportWithBlocks(int startDistrict, boolean[] blockedDistricts) {
        //DFS on the transportation network, skipping blocked districts
        StringBuilder added = new StringBuilder();

        boolean[] visited = new boolean[districts.length];
        // //apparently bockedDistricts can be null
        // if (blockedDistricts != null){
        //     //use blockedDistricts copy as init 
        //     System.arraycopy(blockedDistricts, 0, visited, 0, blockedDistricts.length);
        // } else {
        //     for (int i = 0; i < visited.length; i++) visited[i] = false;
        // }
//looks like this is causing blocked districts to be visited 
        // //check if anything is unvisited
        // for (int i = 0; i < visited.length; i++){
        //     if (!visited[i]){
        //         dfsHelper(i, visited, added);
        //     }
        // } 
        dfsHelper(startDistrict, visited, blockedDistricts, added);
        return added.toString();
    }

    //yoink from prac 9
    private void dfsHelper(int vertex, boolean[] visited, boolean[] blocked, StringBuilder added){
        // visited[vertex] = true;
        // String Dname = districts[vertex].getName();
        // added.append("Visiting: ").append(Dname).append("\n"); //newline is important apparently

        // //recursively call on all non visited indices
        // for (int i = 0; i < visited.length; i++){
        //     //not sure about this cond, the first part
        //     if (utilityNetworks[2].hasConnection(vertex, i) && !visited[i]){
        //         dfsHelper(i, visited, added);
        //     }
        // }

        //skip blocked or already visited
        if (visited[vertex] || (blocked != null && blocked[vertex])){
            return;
        }

        visited[vertex] = true;
        String Dname = districts[vertex].getName();
        added.append("Visiting: ").append(Dname).append("\n"); //newline is important apparently

        //recursively call on all non visited indices
        for (int i = 0; i < districts.length; i++){
            //not sure about this cond, the first part
            if (utilityNetworks[2].hasConnection(vertex, i)){
                dfsHelper(i, visited, blocked, added);
            }
        }


    } 

    public int[] dijkstraTransport(int startDistrict) {
        int n = utilityNetworks[2].getNumDistricts();
        int[] distances = new int[n];
        boolean[] visited = new boolean[n];

        //init values
        for (int i = 0; i < n; i++){
            distances[i] = Integer.MAX_VALUE;
            visited[i] = false;
        }
        //len from start to start = 0
        distances[startDistrict] = 0;

        //find the next unvisited node with the smallest distance
        for (int i = 0; i < n-1; i++){
            int minDist = Integer.MAX_VALUE;
            int minIndex = -1;

            for (int j = 0; j < n; j++){
                if (!visited[j] && distances[j] < minDist){
                    minDist = distances[j];
                    minIndex = j;
                }
            }

            //stop if all other nodes are inaccessible
            if (minIndex == -1) break;

            //since we found a path
            visited[minIndex] = true;

            //update distances for adjacent nodes
            for (int j = 0; j < n; j++){
                if (!visited[j] && utilityNetworks[2].getAdjacencyMatrix()[minIndex][j] > 0){ //what a weird looking line
                    int newDist = distances[minIndex] + utilityNetworks[2].getAdjacencyMatrix()[minIndex][j];
                    if (newDist < distances[j]){
                        //found new best
                        distances[j] = newDist;
                    }
                }
            }
        }
        return distances;
    }

    
//DO NOT ALTER THIS METHOD AS IT WILL NEGATIVELY IMPACT YOUR MARKS
    public static String printDistances(MetaCity city, int startDistrict) {
        int[] distances = city.dijkstraTransport(startDistrict); // Use dijkstraTransport inherently
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < distances.length; i++) {
            String districtName = city.getDistrict(i).getName();
            if (distances[i] == Integer.MAX_VALUE) {
                result.append(String.format("%-20s: Unreachable\n", districtName));
            } else {
                result.append(String.format("%-20s: %d minutes\n", districtName, distances[i]));
            }
        }
        return result.toString();
    }

    //DO NOT ALTER THIS METHOD AS IT WILL NEGATIVELY IMPACT YOUR MARKS
    public String printCity() {
        StringBuilder result = new StringBuilder();
        result.append("---- METACITY: ").append(name).append(" ----\n");
        result.append("Districts:\n");

        for (int i = 0; i < districts.length; i++) {
            if (districts[i] != null) {
                result.append("  ").append(i).append(": ").append(districts[i].getName()).append("\n");
            }
        }

        // Append each utility network
        for (UtilityNetwork network : utilityNetworks) {
            result.append("\n").append(network.getType()).append(" Network:\n");
            result.append(network.printNetwork());
        }

        return result.toString();
    }
}