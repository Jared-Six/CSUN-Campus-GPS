import java.util.Scanner;
import java.util.ArrayList;

public class Main {
//-------------------------------------------------------------------------------------------
    public static void main(String[] args) {
        
        // retrieves the list of buildings and locations on campus from Building.java
        ArrayList<Building> buildings = Building.getBuildings();

        // this is where user is able to select starting and destination locations
        Scanner scanner = new Scanner(System.in);

        System.out.println("CSUN CAMPUS NAVIGATOR");

        // for selecting starting building
        Building startingBuilding = searchForBuilding(
            scanner,
            buildings,
            "Enter your starting location: "
        );

        if (startingBuilding == null) {
            scanner.close();
            return;
        }

        // for selecting destination building

        Building destinationBuilding = searchForBuilding(
            scanner,
            buildings,
            "Enter your destination location: "
        );

        if (destinationBuilding == null) {
            scanner.close();
            return;
        }

        // display for selected starting and desination locations
        System.out.println(" ");
        System.out.println("Current Selected Route: ");

        System.out.println("Starting point: " + startingBuilding.name);
        System.out.println("Starting abbreviation: " + startingBuilding.abbreviation);

        System.out.println();

        System.out.println("Destination: " + destinationBuilding.name);
        System.out.println("Destination abbreviation: " + destinationBuilding.abbreviation);

            //Builds the graph for dijkstra and retrieves the shortest path based on the algorithms computation
    CampusGraph campus = CampusGraph.buildCampusMap();
    DijkstraAlgorithm.PathResult result = DijkstrasAlgorithm.shortestPath(campus, startingBuilding.abbreviation, destinationBuilding.abbreviation);

        System.out.println();

        if(result.getPath().isEmpty()){
            System.out.println("No route found between those two locations.");
        } else {
            System.out.println("Shortest route: ");
            for(int i = 0; i < result.getPath().size(); i++){
                String id = result.getPath().get(i);
                String name = campus.getBuildingName(id);

                System.out.printf("%d. %s (%s)%n", i +  1, name, id);
            }
            System.out.printf("%nTotal distance: %.0f ft%n", result.getDistance());
        }
        scanner.close();
    }
    //-----------------------------End of Main---------------------------------------------------------------------------


     // for searching and selecting a location from the list

    public static Building searchForBuilding(
            Scanner scanner,
            ArrayList<Building> buildings,
            String prompt) {

                // added while loop for option 4, as it keeps method running until user selects a valid building or exits the program

                while (true) {

        System.out.print("\n" + prompt);

        String search = scanner.nextLine().trim().toUpperCase();

        if (search.isEmpty()) {
            System.out.println("Please enter a search term.");
            continue;
        }

        // searching and ranking results

        ArrayList<Building> results = new ArrayList<>(buildings);

        results.sort((b1, b2) -> {

            double score1 = getBuildingScore(search, b1);
            double score2 = getBuildingScore(search, b2);

            return Double.compare(score2, score1);
        });


        // displays the top 3 results to user

        System.out.println("\nTop search results:");

        int numberOfResults = Math.min(3, results.size());

        for (int i = 0; i < numberOfResults; i++) {

            Building building = results.get(i);

            double score = getBuildingScore(search, building);

            System.out.printf(
                "%d. %s (%s) - %.2f%% similarity%n",
                i + 1,
                building.name,
                building.abbreviation,
                score
            );
        }


        // allows user to select a building from the top 3 list

        System.out.println("\n4. Try Again");

        System.out.print(
            "\nSelect a building (1-" + numberOfResults + ") or 4 to try again: ");

        try {

            int selection = Integer.parseInt(scanner.nextLine());

            if (selection >= 1 && selection <= numberOfResults) {

                Building selectedBuilding = results.get(selection - 1);

                System.out.println("\nBuilding selected!");
                System.out.println("Building: " + selectedBuilding.name);
                System.out.println("Abbreviation: " + selectedBuilding.abbreviation);

                return selectedBuilding;

            }

            // if user wants to search again

            else if (selection == 4) {
                continue;
            }

            // invalid selection if user enters a number outside of the range of 1-4
            
            else {

                System.out.println("Invalid selection. Please choose 1-4.");
                continue;
            }

        } catch (NumberFormatException e) {

            System.out.println("Please enter a valid number.");
            continue;
        }
    }
}


    // calculates the similiarity score

    public static double getBuildingScore(String search, Building building) {

        double nameScore = LCSAlgorithm.similarity(
            search,
            building.name.toUpperCase()
        );

        double abbreviationScore = LCSAlgorithm.similarity(
            search,
            building.abbreviation.toUpperCase()
        );

        // returns whichever comparison has the higher score

        return Math.max(nameScore, abbreviationScore);
    }
}
