import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.Collections;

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
//----------------------------------------------------------------------------------
   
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
      addPath(Building_A, Building_B, distance_ft);
      addPath(Building_B, Building_A, distance_ft);
   }
   
   private void addPath(String from, String to, int distance_ft){
      addLocation(from);
      addLocation(to);
      
      adjacencyList.get(from).add(new Edge(to, distance_ft));
   }
   
   public List<Edge> getAdjacentNodes(String location) {
      return Collections.unmodifiableSet( adjacencyList.keySet());
   }


public static CampusGraph buildCampusMap(){

   
  CampusGraph graph = new CampusGraph();
   
  graph.addBuilding("AA", "Asian American Activities Center");
  graph.addBuilding("AC", "Art and Design Center");
  graph.addBuilding("AG", "Art Gallery");
  graph.addBuilding("AK", "Addie Klotz Student Health Center");
  graph.addBuilding("AR", "Arbor Grill");
  graph.addBuilding("ATEC", "Autodesk Technology Engagement Center");
  graph.addBuilding("BB", "Bookstein Hall");
  graph.addBuilding("BC", "Abbott and Linda Brown Western Center for Adaptive Aquatic Therapy");
  graph.addBuilding("BH", "Bayramian Hall");
  graph.addBuilding("BL", "Black House");
  graph.addBuilding("BP", "Donald Bianchi Planetarium");
  graph.addBuilding("CC", "Children's Center");
  graph.addBuilding("CH", "Chicano House");
  graph.addBuilding("CP", "Central Plant");
  graph.addBuilding("CPS", "Community Policing Substation");
  graph.addBuilding("CR", "Chaparral Hall");
  graph.addBuilding("CS", "Citrus Hall");
  graph.addBuilding("CSC", "Campus Store Complex");
  graph.addBuilding("CY", "Cypress Hall");
  graph.addBuilding("EA", "Education Administration");
  graph.addBuilding("ED", "Education Building");
  graph.addBuilding("EH", "Eucalyptus Hall");
  graph.addBuilding("EU", "Extended University Commons");
  graph.addBuilding("FT", "Fitness Center / Nautilus");
  graph.addBuilding("GH", "Goodman Hall");
  graph.addBuilding("GR", "Greenhouse");
  graph.addBuilding("GS", "Grand Salon");
  graph.addBuilding("IA", "Intercollegiate Athletics Office");
  graph.addBuilding("JA", "C.R. Johnson Auditorium");
  graph.addBuilding("JC", "Jeanne Chisholm Hall / NCOD");
  graph.addBuilding("JD", "Jacaranda Hall");
  graph.addBuilding("JP", "Jogging Path");
  graph.addBuilding("JR", "Jerome Richfield Hall");
  graph.addBuilding("LA", "Kurland Lecture Hall");
  graph.addBuilding("LH", "Laurel Hall");
  graph.addBuilding("LL", "Lilac Hall");
  graph.addBuilding("LO", "Live Oak Hall");
  graph.addBuilding("LS", "Child and Family Studies Lab School");
  graph.addBuilding("MG", "Magnolia Hall");
  graph.addBuilding("MH", "Monterey Hall");
  graph.addBuilding("MT", "Matador Hall");
  graph.addBuilding("MZ", "Manzanita Hall");
  graph.addBuilding("NA", "Charles H. Noski Auditorium");
  graph.addBuilding("NH", "Nordhoff Hall");
  graph.addBuilding("NRC", "Northridge Recreational Center Complex");
  graph.addBuilding("OC", "Orchard Conference Center");
  graph.addBuilding("OWC", "Oasis Wellness Center");
  graph.addBuilding("PDS", "Plaza del Sol Performance Hall"); //
  graph.addBuilding("PPM", "Physical Plant Management");
  graph.addBuilding("PS", "Police Services");
  graph.addBuilding("RH", "Recital Hall");
  graph.addBuilding("SB", "Sustainability Center");
  graph.addBuilding("SC", "Sierra Center");
  graph.addBuilding("SG", "Sagebrush Hall");
  graph.addBuilding("SH", "Sierra Hall");
  graph.addBuilding("SN", "Santa Susana Hall");
  graph.addBuilding("SQ", "Sequoia Hall");
  graph.addBuilding("SRC", "Student Recreation Center");
  graph.addBuilding("ST", "Sierra Tower");
  graph.addBuilding("SWA", "USU Southwest Addition");
  graph.addBuilding("TH", "Experimental Theatre");
  graph.addBuilding("TS", "The Soraya");
  graph.addBuilding("UL", "University Library");
  graph.addBuilding("UP", "University Park Apartments");
  graph.addBuilding("USU", "University Student Union");
  graph.addBuilding("UV", "University Village Apartments");
  graph.addBuilding("VH", "Valera Hall");
  graph.addBuilding("VN", "Valera Nest Basic Needs Suite");
  graph.addBuilding("WC", "Women's Research and Resource Center");
  
  // Parking Areas
  graph.addBuilding("B1", "Parking Area B1");
  graph.addBuilding("B2", "Parking Area B2");
  graph.addBuilding("B3", "Parking Area B3");
  graph.addBuilding("B4", "Parking Area B4");
  graph.addBuilding("B5", "Parking Area B5");
  graph.addBuilding("B6", "Parking Area B6");
  graph.addBuilding("D1", "Parking Area D1");
  graph.addBuilding("D6", "Parking Area D6");
  graph.addBuilding("E5", "Parking Area E5");
  graph.addBuilding("E6", "Parking Area E6");
  graph.addBuilding("E9", "Parking Area E9");
  graph.addBuilding("F10", "Parking Area F10");
  graph.addBuilding("F2", "Parking Area F2");
  graph.addBuilding("F3", "Parking Area F3");
  graph.addBuilding("F4", "Parking Area F4");
  graph.addBuilding("F5", "Parking Area F5");
  graph.addBuilding("F7", "Parking Area F7");
  graph.addBuilding("F8", "Parking Area F8");
  graph.addBuilding("F9", "Parking Area F9");
  graph.addBuilding("G1", "Parking Area G1");
  graph.addBuilding("G3", "Parking Area G3");
  graph.addBuilding("G4", "Parking Area G4");
  graph.addBuilding("G6", "Parking Area G6");
  graph.addBuilding("G7", "Parking Area G7");
  graph.addBuilding("G8", "Parking Area G8");
  graph.addBuilding("G9", "Parking Area G9");
  graph.addBuilding("G10", "Parking Area G10");
  graph.addBuilding("G11", "Parking Area G11");
  graph.addBuilding("ECC", "East Conference Center");
  graph.addBuilding("SOL", "USU SOL Center");
  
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
  graph.addTwoWayRoute("ATEC","PDS", 528 );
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

  graph.addTwoWayRoute("ATEC","SOL", 528 );

  graph.addTwoWayRoute("CPS","G6", 1584 );
  graph.addTwoWayRoute("CPS","G7", 215 );

  graph.addTwoWayRoute("CR","CS", 528 );
  graph.addTwoWayRoute("CR","CSC", 528 );
  graph.addTwoWayRoute("CR","EH", 528 );
  graph.addTwoWayRoute("CR","GS", 528 );
  graph.addTwoWayRoute("CR","JC", 434 );
  graph.addTwoWayRoute("CR","LO", 450 );
  graph.addTwoWayRoute("CR","F2", 528 );

  graph.addTwoWayRoute("CS","EH", 528 );
  graph.addTwoWayRoute("CS","GS", 528 );
  graph.addTwoWayRoute("CS","MG", 45 );
  graph.addTwoWayRoute("CS","SWA", 431 );

  graph.addTwoWayRoute("CSC","LO", 528 );
  graph.addTwoWayRoute("CSC","OC", 258 );
  graph.addTwoWayRoute("CSC","SN", 427 );
  graph.addTwoWayRoute("CSC","F2", 528 );

  graph.addTwoWayRoute("CY","LA", 528 );
  graph.addTwoWayRoute("CY","MZ", 1056 );
  graph.addTwoWayRoute("CY","NH", 528 );
  graph.addTwoWayRoute("CY","SN", 528 );
  graph.addTwoWayRoute("CY","TS", 528 );
  graph.addTwoWayRoute("CY","D1", 430 );

  graph.addTwoWayRoute("EA","ED", 528 );
  graph.addTwoWayRoute("EA","NA", 287 );
  graph.addTwoWayRoute("EA","B5", 393 );

  graph.addTwoWayRoute("ECC","SRC", 171 );
  graph.addTwoWayRoute("ECC","USU", 134 );

  graph.addTwoWayRoute("ED","EU", 528 );

  graph.addTwoWayRoute("EH","GS", 528 );
  graph.addTwoWayRoute("EH","LO", 76 );
  graph.addTwoWayRoute("EH","SH", 528 );
  graph.addTwoWayRoute("EH","SN", 524 );
  graph.addTwoWayRoute("EH","ST", 528 );

  graph.addTwoWayRoute("EU","VH", 528 );
  graph.addTwoWayRoute("EU","B4", 528 );
  graph.addTwoWayRoute("EU","B5", 1056 );

  graph.addTwoWayRoute("FT","JP", 276 );
  graph.addTwoWayRoute("FT","MT", 419 );
  graph.addTwoWayRoute("FT","E6", 319 );

  graph.addTwoWayRoute("GH","MZ", 317 );
  graph.addTwoWayRoute("GH","NH", 528 );
  graph.addTwoWayRoute("GH","SH", 528 );
  graph.addTwoWayRoute("GH","B1", 1056 );
  graph.addTwoWayRoute("GH","B2", 1056 );
  graph.addTwoWayRoute("GH","B3", 287 );

  graph.addTwoWayRoute("GR","GS", 528 );
  graph.addTwoWayRoute("GR","F3", 116 );
  graph.addTwoWayRoute("GR","G3", 1056 );

  graph.addTwoWayRoute("GS","SWA", 150 );
  graph.addTwoWayRoute("GS","VN", 112 );
  graph.addTwoWayRoute("GS","F3", 528 );

  graph.addTwoWayRoute("IA","RH", 247 );
  graph.addTwoWayRoute("IA","SB", 528 );
  graph.addTwoWayRoute("IA","F4", 528 );
  graph.addTwoWayRoute("IA","F5", 98 );

  graph.addTwoWayRoute("JA","JD", 189 );
  graph.addTwoWayRoute("JA","LH", 399 );
  graph.addTwoWayRoute("JA","LL", 528 );
  graph.addTwoWayRoute("JA","SQ", 430 );
  graph.addTwoWayRoute("JA","E5", 528 );

  graph.addTwoWayRoute("JC","MH", 1056 );
  graph.addTwoWayRoute("JC","F2", 392 );
  graph.addTwoWayRoute("JC","G3", 528 );

  graph.addTwoWayRoute("JD","SQ", 460 );
  graph.addTwoWayRoute("JD","E5", 528 );

  graph.addTwoWayRoute("JP","MT", 528 );
  graph.addTwoWayRoute("JP","SG", 528 );
  graph.addTwoWayRoute("JP","E5", 528 );

  graph.addTwoWayRoute("JR","SC", 418 );
  graph.addTwoWayRoute("JR","SH", 409 );
  graph.addTwoWayRoute("JR","ST", 353 );
  graph.addTwoWayRoute("JR","UL", 528 );

  graph.addTwoWayRoute("LA","OC", 307 );
  graph.addTwoWayRoute("LA","SN", 528 );
  graph.addTwoWayRoute("LA","TH", 425 );
  graph.addTwoWayRoute("LA","TS", 80 );
  graph.addTwoWayRoute("LA","D1", 1056 );

  graph.addTwoWayRoute("LH","LL", 306 );
  graph.addTwoWayRoute("LH","SG", 222 );
  graph.addTwoWayRoute("LH","D6", 528 );
  graph.addTwoWayRoute("LH","E5", 305 );
  graph.addTwoWayRoute("LH","E6", 522 );

  graph.addTwoWayRoute("LL","D6", 528 );
  graph.addTwoWayRoute("LL","E6", 528 );

  graph.addTwoWayRoute("LO","SN", 528 );
  graph.addTwoWayRoute("LO","ST", 528 );

  graph.addTwoWayRoute("LS","WC", 526 );
  graph.addTwoWayRoute("LS","B6", 516 );

  graph.addTwoWayRoute("MG","SQ", 528 );
  graph.addTwoWayRoute("MG","SOL", 528 );
  graph.addTwoWayRoute("MG","SWA", 466 );
  graph.addTwoWayRoute("MG","UL", 528 );

  graph.addTwoWayRoute("MH","TH", 1584 );
  graph.addTwoWayRoute("MH","G1", 349 );
  graph.addTwoWayRoute("MH","G3", 434 );

  graph.addTwoWayRoute("MT","SG", 528 );
  graph.addTwoWayRoute("MT","E6", 355 );

  graph.addTwoWayRoute("MZ","NH", 1056 );
  graph.addTwoWayRoute("MZ","SH", 528 );
  graph.addTwoWayRoute("MZ","SN", 417 );
  graph.addTwoWayRoute("MZ","ST", 528 );

  graph.addTwoWayRoute("NA","B5", 509 );
  graph.addTwoWayRoute("NA","B6", 528 );

  graph.addTwoWayRoute("NH","B1", 528 );
  graph.addTwoWayRoute("NH","B2", 528 );
  graph.addTwoWayRoute("NH","D1", 313 );

  graph.addTwoWayRoute("NRC","PDS", 528 );
  graph.addTwoWayRoute("NRC","SOL", 428 );
  graph.addTwoWayRoute("NRC","SWA", 294 );
  graph.addTwoWayRoute("NRC","USU", 187 );
  graph.addTwoWayRoute("NRC","VN", 178 );
  graph.addTwoWayRoute("NRC","F4", 528 );

  graph.addTwoWayRoute("OC","SN", 528 );
  graph.addTwoWayRoute("OC","TH", 490 );
  graph.addTwoWayRoute("OC","F2", 528 );

  graph.addTwoWayRoute("OWC","SRC", 199 );
  graph.addTwoWayRoute("OWC","USU", 106 );
  graph.addTwoWayRoute("OWC","F3", 1056 );
  graph.addTwoWayRoute("OWC","G3", 528 );

  graph.addTwoWayRoute("PDS","SB", 503 );
  graph.addTwoWayRoute("PDS","SOL", 301 );
  graph.addTwoWayRoute("PDS","USU", 528 );
  graph.addTwoWayRoute("PDS","F4", 206 );

  graph.addTwoWayRoute("PPM","B6", 528 );

  graph.addTwoWayRoute("PS","VH", 535 );
  graph.addTwoWayRoute("PS","B3", 528 );
  graph.addTwoWayRoute("PS","B4", 528 );

  graph.addTwoWayRoute("RH","SB", 528 );
  graph.addTwoWayRoute("RH","F4", 528 );

  graph.addTwoWayRoute("SB","F4", 44 );

  graph.addTwoWayRoute("SC","SH", 528 );
  graph.addTwoWayRoute("SC","VH", 508 );
  graph.addTwoWayRoute("SC","B3", 474 );
  graph.addTwoWayRoute("SC","B4", 528 );

  graph.addTwoWayRoute("SG","D6", 528 );
  graph.addTwoWayRoute("SG","E5", 527 );
  graph.addTwoWayRoute("SG","E6", 504 );

  graph.addTwoWayRoute("SH","SN", 528 );
  graph.addTwoWayRoute("SH","ST", 267 );
  graph.addTwoWayRoute("SH","B3", 472 );

  graph.addTwoWayRoute("SN","ST", 528 );

  graph.addTwoWayRoute("SQ","SOL", 270 );
  graph.addTwoWayRoute("SQ","UL", 528 );

  graph.addTwoWayRoute("SOL","SWA", 420 );
  graph.addTwoWayRoute("SOL","VN", 348 );
  graph.addTwoWayRoute("SOL","F4", 444 );

  graph.addTwoWayRoute("SRC","USU", 306 );
  graph.addTwoWayRoute("SRC","F4", 528 );
  graph.addTwoWayRoute("SRC","G3", 528 );

  graph.addTwoWayRoute("ST","UL", 528 );

  graph.addTwoWayRoute("SWA","VN", 71 );

  graph.addTwoWayRoute("TH","TS", 504 );

  graph.addTwoWayRoute("TS","D1", 528 );

  graph.addTwoWayRoute("UP","F8", 1056 );
  graph.addTwoWayRoute("UP","F9", 320 );
  graph.addTwoWayRoute("UP","G8", 1056 );
  graph.addTwoWayRoute("UP","G9", 528 );

  graph.addTwoWayRoute("USU","VN", 305 );
  graph.addTwoWayRoute("USU","F4", 528 );

  graph.addTwoWayRoute("UV","F10", 1056 );
  graph.addTwoWayRoute("UV","G10", 528 );
  graph.addTwoWayRoute("UV","G11", 528 );

  graph.addTwoWayRoute("VH","B3", 528 );
  graph.addTwoWayRoute("VH","B4", 285 );

  graph.addTwoWayRoute("B1","B2", 528 );
  graph.addTwoWayRoute("B1","D1", 1056 );

  graph.addTwoWayRoute("B2","B3", 1056 );

  graph.addTwoWayRoute("B5","B6", 528 );

  graph.addTwoWayRoute("D6","E6", 528 );

  graph.addTwoWayRoute("E9","F8", 1056 );
  graph.addTwoWayRoute("E9","F9", 450 );
  graph.addTwoWayRoute("E9","F10", 1056 );

  graph.addTwoWayRoute("F3","G3", 528 );

  graph.addTwoWayRoute("F4","F5", 528 );
  graph.addTwoWayRoute("F4","G4", 528 );

  graph.addTwoWayRoute("F5","G4", 528 );
  graph.addTwoWayRoute("F5","G6", 528 );

  graph.addTwoWayRoute("F7","F8", 903 );
  graph.addTwoWayRoute("F7","G6", 1584 );

  graph.addTwoWayRoute("F8","G7", 1056 );
  graph.addTwoWayRoute("F8","G8", 1056 );

  graph.addTwoWayRoute("F9","F10", 1056 );
  graph.addTwoWayRoute("F9","G8", 1056 );
  graph.addTwoWayRoute("F9","G9", 1056 );
  graph.addTwoWayRoute("F9","G10", 1584 );

  graph.addTwoWayRoute("F10","G10", 1584 );

   return graph;

   }
}
  
