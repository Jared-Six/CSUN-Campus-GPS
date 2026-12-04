
public class CampusGraph{

   //Edge class defines our edges and distances
   public static class Edge{
      private final String destination;
      private final int distance_ft;
      
      public Edge(String destination, int distance_ft) {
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
      return buildingNames.getOrDefault(buildingID, buildingID);
   }
   
   
// adds a location(node) if its not already in the map(graph)
   public void addLocation(String location){
      adjacencyList.putIfAbsent(location, new ArrayList<>());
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


public static void CampusBuildings(str arg[] ){

   
  CampusGraph graph = new CampusGraph();
   
  addBuilding("AA", "Asian American Activities Center");
  addBuilding("AC", "Art and Design Center");
  addBuilding("AG", "Art Gallery");
  addBuilding("AK", "Addie Klotz Student Health Center");
  addBuilding("AR", "Arbor Grill");
  addBuilding("ATEC", "Autodesk Technology Engagement Center");
  addBuilding("BB", "Bookstein Hall");
  addBuilding("BC", "Abbott and Linda Brown Western Center for Adaptive Aquatic Therapy");
  addBuilding("BH", "Bayramian Hall");
  addBuilding("BL", "Black House");
  addBuilding("BP", "Donald Bianchi Planetarium");
  addBuilding("CC", "Children's Center");
  addBuilding("CH", "Chicano House");
  addBuilding("CP", "Central Plant");
  addBuilding("CPS", "Community Policing Substation");
  addBuilding("CR", "Chaparral Hall");
  addBuilding("CS", "Citrus Hall");
  addBuilding("CSC", "Campus Store Complex");
  addBuilding("CY", "Cypress Hall");
  addBuilding("EA", "Education Administration");
  addBuilding("ED", "Education Building");
  addBuilding("EH", "Eucalyptus Hall");
  addBuilding("EU", "Extended University Commons");
  addBuilding("FT", "Fitness Center / Nautilus");
  addBuilding("GH", "Goodman Hall");
  addBuilding("GR", "Greenhouse");
  addBuilding("GS", "Grand Salon");
  addBuilding("IA", "Intercollegiate Athletics Office");
  addBuilding("JA", "C.R. Johnson Auditorium");
  addBuilding("JC", "Jeanne Chisholm Hall / NCOD");
  addBuilding("JD", "Jacaranda Hall");
  addBuilding("JP", "Jogging Path");
  addBuilding("JR", "Jerome Richfield Hall");
  addBuilding("LA", "Kurland Lecture Hall");
  addBuilding("LH", "Laurel Hall");
  addBuilding("LL", "Lilac Hall");
  addBuilding("LO", "Live Oak Hall");
  addBuilding("LS", "Child and Family Studies Lab School");
  addBuilding("MG", "Magnolia Hall");
  addBuilding("MH", "Monterey Hall");
  addBuilding("MT", "Matador Hall");
  addBuilding("MZ", "Manzanita Hall");
  addBuilding("NA", "Charles H. Noski Auditorium");
  addBuilding("NH", "Nordhoff Hall");
  addBuilding("NRC", "Northridge Recreational Center Complex");
  addBuilding("OC", "Orchard Conference Center");
  addBuilding("OWC", "Oasis Wellness Center");
  addBuilding("PDS", "Plaza del Sol Performance Hall");
  addBuilding("PPM", "Physical Plant Management");
  addBuilding("PS", "Police Services");
  addBuilding("RH", "Recital Hall");
  addBuilding("SB", "Sustainability Center");
  addBuilding("SC", "Sierra Center");
  addBuilding("SG", "Sagebrush Hall");
  addBuilding("SH", "Sierra Hall");
  addBuilding("SN", "Santa Susana Hall");
  addBuilding("SQ", "Sequoia Hall");
  addBuilding("SRC", "Student Recreation Center");
  addBuilding("ST", "Sierra Tower");
  addBuilding("SWA", "USU Southwest Addition");
  addBuilding("TH", "Experimental Theatre");
  addBuilding("TS", "The Soraya");
  addBuilding("UL", "University Library");
  addBuilding("UP", "University Park Apartments");
  addBuilding("USU", "University Student Union");
  addBuilding("UV", "University Village Apartments");
  addBuilding("VH", "Valera Hall");
  addBuilding("VN", "Valera Nest Basic Needs Suite");
  addBuilding("WC", "Women's Research and Resource Center");
  
  // Parking Areas
  addBuilding("B1", "Parking Area B1");
  addBuilding("B2", "Parking Area B2");
  addBuilding("B3", "Parking Area B3");
  addBuilding("B4", "Parking Area B4");
  addBuilding("B5", "Parking Area B5");
  addBuilding("B6", "Parking Area B6");
  addBuilding("D1", "Parking Area D1");
  addBuilding("D6", "Parking Area D6");
  addBuilding("E5", "Parking Area E5");
  addBuilding("E6", "Parking Area E6");
  addBuilding("E9", "Parking Area E9");
  addBuilding("F10", "Parking Area F10");
  addBuilding("F2", "Parking Area F2");
  addBuilding("F3", "Parking Area F3");
  addBuilding("F4", "Parking Area F4");
  addBuilding("F5", "Parking Area F5");
  addBuilding("F7", "Parking Area F7");
  addBuilding("F8", "Parking Area F8");
  addBuilding("F9", "Parking Area F9");
  addBuilding("G1", "Parking Area G1");
  addBuilding("G3", "Parking Area G3");
  addBuilding("G4", "Parking Area G4");
  addBuilding("G6", "Parking Area G6");
  addBuilding("G7", "Parking Area G7");
  addBuilding("G8", "Parking Area G8");
  addBuilding("G9", "Parking Area G9");
  addBuilding("G10", "Parking Area G10");
  addBuilding("G11", "Parking Area G11");
  
  graph.addTwoWayRoute("AK","CR", 349 );
  graph.addTwoWayRoute("AK","GR", 528 );
  graph.addTwoWayRoute("AK","JC", 337 );
  graph.addTwoWayRoute("AK","F2", 480 );
  graph.addTwoWayRoute("AK","F3", 528 );
  graph.addTwoWayRoute("AK","G3", 1056 );
  
  graph.addTwoWayRoute("AA","BL", 136 );
  graph.addTwoWayRoute("AA","CC", 322 );
  graph.addTwoWayRoute("AA","LS", 517 );
  graph.addTwoWayRoute("AA","WC", 136 );
  graph.addTwoWayRoute("AA","B6", 1056 );
  
  graph.addTwoWayRoute("AC","AG", 198 );
  graph.addTwoWayRoute("AC","CP", 390 );
  graph.addTwoWayRoute("AC","PPM", 600 );
  graph.addTwoWayRoute("AC","D6", 528 );
  
  graph.addTwoWayRoute("AG","CH", 250 );
  graph.addTwoWayRoute("AG","CP", 528 );
  graph.addTwoWayRoute("AG","LH", 432 );
  graph.addTwoWayRoute("AG","LL", 260 );
  graph.addTwoWayRoute("AG","SG", 413 );
  graph.addTwoWayRoute("AG","D6", 528 );
  graph.addTwoWayRoute("AG","E6", 528 );
  
  graph.addTwoWayRoute("AR","BB", 123 );
  graph.addTwoWayRoute("AR","BH", 450 );
  graph.addTwoWayRoute("AR","ED", 528 );
  graph.addTwoWayRoute("AR","JA", 379 );
  graph.addTwoWayRoute("AR","JD", 528 );
  graph.addTwoWayRoute("AR","LL", 528 );
  graph.addTwoWayRoute("AR","UL", 528 );
  graph.addTwoWayRoute("AR","E5", 528 );
  
  graph.addTwoWayRoute("ATEC","BC", 528 );
  graph.addTwoWayRoute("ATEC","JD", 160 );
  graph.addTwoWayRoute("ATEC","RH", 500 );
  graph.addTwoWayRoute("ATEC","SB", 528 );
  graph.addTwoWayRoute("ATEC","SG", 528 );
  graph.addTwoWayRoute("ATEC","SQ", 450 );
  graph.addTwoWayRoute("ATEC","SOL", 528 );
  graph.addTwoWayRoute("ATEC","E5", 335 );
  graph.addTwoWayRoute("ATEC","F4", 528 );
  
  graph.addTwoWayRoute("BB","CH", 415 );
  graph.addTwoWayRoute("BB","CP", 528 );
  graph.addTwoWayRoute("BB","EA", 130 );
  graph.addTwoWayRoute("BB","ED", 100 );
  graph.addTwoWayRoute("BB","JA", 300 );
  graph.addTwoWayRoute("BB","LL", 528 );
  graph.addTwoWayRoute("BB","NA", 506 );
  graph.addTwoWayRoute("BB","B5", 528 );
  graph.addTwoWayRoute("BB","B6", 528 );
  
  graph.addTwoWayRoute("BC","JP", 528 );
  graph.addTwoWayRoute("BC","MT", 528 );
  graph.addTwoWayRoute("BC","RH", 300 );
  graph.addTwoWayRoute("BC","SG", 528 );
  graph.addTwoWayRoute("BC","E5", 1056 );
  graph.addTwoWayRoute("BC","E6", 528 );
  graph.addTwoWayRoute("BC","F5", 528 );
  
  graph.addTwoWayRoute("BH","ED", 400 );
  graph.addTwoWayRoute("BH","EU", 330 );
  graph.addTwoWayRoute("BH","JR", 508 );
  graph.addTwoWayRoute("BH","SC", 528 );
  graph.addTwoWayRoute("BH","ST", 528 );
  graph.addTwoWayRoute("BH","UL", 528 );
  graph.addTwoWayRoute("BH","VH", 528 );
  
  graph.addTwoWayRoute("BL","CC", 262 );
  graph.addTwoWayRoute("BL","LS", 457 );
  graph.addTwoWayRoute("BL","WC", 136 );
  
  graph.addTwoWayRoute("BP","CS", 90 );
  graph.addTwoWayRoute("BP","EH", 462 );
  graph.addTwoWayRoute("BP","MG", 56 );
  graph.addTwoWayRoute("BP","SH", 528 );
  graph.addTwoWayRoute("BP","ST", 528 );
  graph.addTwoWayRoute("BP","UL", 494 );
  
  graph.addTwoWayRoute("CC","LS", 528 );
  graph.addTwoWayRoute("CC","B5", 1056 );
  graph.addTwoWayRoute("CC","B6", 528 );
  
  graph.addTwoWayRoute("CH","CP", 528 );
  graph.addTwoWayRoute("CH","LL", 207 );
  
  graph.addTwoWayRoute("CP","NA", 1056 );
  graph.addTwoWayRoute("CP","PPM", 528 );
  graph.addTwoWayRoute("CP","B5", 1056 );
  graph.addTwoWayRoute("CP","B6", 528 );
  
  graph.addTwoWayRoute("CPS","F7", 450 );
  graph.addTwoWayRoute("CPS","F8", 528 );

}
  
