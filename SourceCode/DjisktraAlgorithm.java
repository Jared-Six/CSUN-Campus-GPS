import java.util.*;
//------------------------------------------------------------------------------
public class DijkstraAlgorithm{
  //--------------------------------------------------------------------   
     public static class PathResult {

    private final List<String> path;
    private final double distance;

    public PathResult(List<String> path, double distance) {
        this.path = path;
        this.distance = distance;
    }

    public List<String> getPath() {
        return path;
    }
    public double getDistance() {
        return distance;
       }
   }
 //---------------------------------------------------------------------------      
   public static PathResult shortestPath(CampusGraph graph, String start, String destination){
   // Stores shortest known distances
    Map<String, Double> distance = new HashMap<>();

    // Stores the previous building in the shortest path
    Map<String, String> previous = new HashMap<>();


    // Processes the building with the smallest distance first
    PriorityQueue<Map.Entry<String, Double>> queue = new PriorityQueue<>(Comparator.comparingDouble(Map.Entry::getValue));

    // Initialize all buildings to infinity
    Set<String> allLocations = graph.getAllLocations();

    for (String building : allLocations) {
        distance.put(building, Double.POSITIVE_INFINITY);
    }

    // Validate starting and destination buildings

    if (!allLocations.contains(start) || !allLocations.contains(destination)) {
        throw new IllegalArgumentException("Unknown building ID");

    }

    // Starting building has distance zero

    distance.put(start, 0.0);
    queue.add(new AbstractMap.SimpleEntry<>(start, 0.0));


//-----------------------------------------------------------------------------------

                               // Main Dijkstra loop
    while (!queue.isEmpty()) {
    
        // Get building with smallest known distance
        Map.Entry<String, Double> current = queue.poll();
        String currentBuilding = current.getKey();
        double currentDistance = current.getValue();

        if (currentDistance > distance.get(currentBuilding)) {
            continue;
        }
        if (currentBuilding.equals(destination)) {
            break;
        }
        // Examine neighboring buildings
        for (CampusGraph.Edge edge : graph.getAdjacentNodes(currentBuilding)) {
            String neighbor = edge.getDestination();
            double newDistance = currentDistance + edge.getDistance();

            // Check whether we found a shorter route
            if (newDistance < distance.get(neighbor)) {
                distance.put(neighbor, newDistance);
                
                // Remember where we came from
                previous.put(neighbor, currentBuilding);

                // Add updated distance to priority queue
                queue.add(new AbstractMap.SimpleEntry<>(neighbor, newDistance));
            }
        }
    }
                           //End of Main Dijkstra loop
                           
//------------------------------------------------------------------------------------

                            // No route exists
    if (distance.get(destination) == Double.POSITIVE_INFINITY) {
        return new PathResult(Collections.emptyList(), Double.POSITIVE_INFINITY);

    }

                      // Reconstruct shortest path
    List<String> path = new ArrayList<>();
    String current = destination;
    
    
    while (current != null) {
        path.add(current);
        if (current.equals(start)) {
            break;

        }
        current = previous.get(current);

    }

    Collections.reverse(path);
    
    if (!path.get(0).equals(start)) {
    return new PathResult(Collections.emptyList(), Double.POSITIVE_INFINITY);
    }

    return new PathResult(path, distance.get(destination));
   }
}
