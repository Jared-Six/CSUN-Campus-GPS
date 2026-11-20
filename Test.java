
import java.util.Scanner;
import java.util.*;


public class csunnav 
{
public class CampusGraph{

   //Edge class defines our edges and distances
   public static class Edge{
      private final String destination;
      private final double distance_ft;
      
      public Edge(String destination, double distance_ft) {
           this.destination = destination;
           this.distance_ft = distance_ft;
      }
      
      public String getDestination() {
         return destination;
      }
      
      public int getDistance() {
         return distance_ft;
      }
         
   }//End of Edge class
 
 //Creates adjacency list that stores the list of paths from a predetermined location
 //Second map attaches Building IDs to its Name
   private final Map<String, List<Edge>> adjacencyList = new HashMap<>();
   private final Map<String, String> buildingNames = new HashMap<>();
   
   public void addBuilding(String buildingID, String buildingName){
      buildingNames.put(buildingID, buildingName);
      adjacencyList.putIfAbsent(buildingID, new ArrayList<>());
   }
   public String getBuildingName(String buildingID) {
      return buildingNames.getOrDefault(buildingID,buildingID);
   }
   
   
// adds a location(node) if its not already in the map(graph)
   public void addLocation(String location){
      adjacencyList.putIfAbsent(location.new ArrayList<>());
   }

   public void addTwoWayRoute(String Building_A, String Building_B, int distance_ft){
      addpath(Building_A, Building_B, distance_ft);
      addpath(Building_B, Building_A, distance_ft);
   }
   
   private void addpath(String from, String to, int distance_ft){
      addLocation(from);
      addLocation(to);
      
      adjacencyList.get(from).add(new Edge(to, distance_ft));
   }
   
   public List<Edge> getAdjacentNodes(String location) {
      return Collections.unmodifiableList( adjacencyList.getourDefault(location, Collections.emptyList()));
   }

    
    public static void main(String[] args) 
    {
        // making graph 
       // graph.addpath("A", "B", 4); 
        use CampusGraph graph = new CampusGraph();
        graph.addpath("","", ); // dont need AK to AA and AA to AK they are the same
        graph.addpath("","", ); 
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        graph.addpath("","", );
        
      Scanner scanner = new Scanner(System.in);
      System.out.println("""
        AK  Addie Klotz Student Health Center
        AA  Asian American Activities Center 
        AC  Art and Design Center
        AG  Art Gallery
        AR  Arbor Grill
        BC  The Abbott and Linda Brown Western Center for Adaptive Aquatic Therapy
        BH  Bayramian Hall
        BK  Matador Bookstore Complex
        BL  Black House
        BP  Donald Bianchi Planetarium
        CC  Children's Center
        CH  Chicano House
        CP  Central Plant
        CPS Community Policing Substation
        CR  Chaparral Hall
        CS  Citrus Hall
        CY  Cypress Hall
        EA  Education Administration
        ED  Education
        EH  Eucalyptus Hall
        EU  Extended University
        FC  Fuel Cell
        FT  Fitness Center/Nautilus
        GR  Greenhouse
        GS  Grand Salon
        IA  Intercollegiate Athletics Office
        JA  C.R. Johnson Auditorium
        JC  Jeanne Chisholm Hall/NCOD
        JD  Jacaranda Hall
        JH  Juniper Hall
        JP  Jogging Path
        JR  Jerome Richfield Hall
        LA  Kurland Lecture Hall
        LH  Laurel Hall. Alumni Relations
        LO  Live Oak Hall
        LS  Child and Family Studies Lab School
        MG  Magnolia Hall
        MH  Monterey Hall
        MT  Matador Hall
        MZ  Manzanita Hall
        NA  Charles H. Noski Auditorium
        NH  Nordhoff Hall
        OGB Orange Grove Bistro
        OV  Delmar T. Oviatt Library
        OWC  Oasis Wellness Center
        PH  Plaza del Sol Performance Hall
        PM  Physical Plant Mgmt./Corp. Yard
        PS  Police Services
        RE  Redwood Hall
        SC  Sierra Center
        SG  Sagebrush Hall
        SH  Sierra Hall
        SQ  Sequoia Hall
        SRC  Student Recreation Center
        ST  Sierra Tower
        TH  Experimental Theatre
        UN  University Hall
        UP  University Park Apartments
        USU  University Student Union
        UV  University Village Apartments
        VPAC Valley Performing Arts Center
        WC  Women's Center
        Where is your current location? (use abbreviation exp: WC)""");
      
        String curlocation  = scanner.nextLine();
        
        System.out.println("Where is your desired location?");
      
        String deslocation  = scanner.nextLine();

        
       scanner.close();


      
    }
}
