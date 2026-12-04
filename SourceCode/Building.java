import java.util.ArrayList;

public class Building {

    String name;
    String abbreviation;

    public Building(String name, String abbreviation) {

        this.name = name;
        this.abbreviation = abbreviation;
    }

    // list of all buildings and locations on campus

    public static ArrayList<Building> getBuildings() {

        ArrayList<Building> buildings = new ArrayList<>();

        buildings.add(new Building("Asian American Activities Center", "AA"));
        buildings.add(new Building("Art and Design Center", "AC"));
        buildings.add(new Building("Art Gallery", "AG"));
        buildings.add(new Building("Addie Klotz Student Health Center", "AK"));
        buildings.add(new Building("Arbor Grill", "AR"));
        buildings.add(new Building("Autodesk Technology Engagement Center", "ATEC"));

        buildings.add(new Building("Bookstein Hall", "BB"));
        buildings.add(new Building("Abbott and Linda Brown Western Center for Adaptive Aquatic Therapy", "BC"));
        buildings.add(new Building("Bayramian Hall", "BH"));
        buildings.add(new Building("Black House", "BL"));
        buildings.add(new Building("Donald Bianchi Planetarium", "BP"));

        buildings.add(new Building("Children's Center", "CC"));
        buildings.add(new Building("Chicano House", "CH"));
        buildings.add(new Building("Central Plant", "CP"));
        buildings.add(new Building("Community Policing Substation", "CPS"));
        buildings.add(new Building("Chaparral Hall", "CR"));
        buildings.add(new Building("Citrus Hall", "CS"));
        buildings.add(new Building("Campus Store Complex", "CSC"));
        buildings.add(new Building("Cypress Hall", "CY"));

        buildings.add(new Building("Education Administration", "EA"));
        buildings.add(new Building("Education Building", "ED"));
        buildings.add(new Building("Eucalyptus Hall", "EH"));
        buildings.add(new Building("Extended University Commons", "EU"));

        buildings.add(new Building("Fitness Center / Nautilus", "FT"));
        buildings.add(new Building("Greenhouse", "GR"));
        buildings.add(new Building("Grand Salon", "GS"));

        buildings.add(new Building("Intercollegiate Athletics Office", "IA"));
        buildings.add(new Building("C.R. Johnson Auditorium", "JA"));
        buildings.add(new Building("Jeanne Chisholm Hall / NCOD", "JC"));
        buildings.add(new Building("Jacaranda Hall", "JD"));
        buildings.add(new Building("Jogging Path", "JP"));
        buildings.add(new Building("Jerome Richfield Hall", "JR"));

        buildings.add(new Building("Kurland Lecture Hall", "LA"));
        buildings.add(new Building("Laurel Hall", "LH"));
        buildings.add(new Building("Lilac Hall", "LL"));
        buildings.add(new Building("Live Oak Hall", "LO"));
        buildings.add(new Building("Child and Family Studies Lab School", "LS"));

        buildings.add(new Building("Magnolia Hall", "MG"));
        buildings.add(new Building("Monterey Hall", "MH"));
        buildings.add(new Building("Matador Hall", "MT"));
        buildings.add(new Building("Manzanita Hall", "MZ"));

        buildings.add(new Building("Charles H. Noski Auditorium", "NA"));
        buildings.add(new Building("Nordhoff Hall", "NH"));

        buildings.add(new Building("Orchard Conference Center", "OC"));
        buildings.add(new Building("Oasis Wellness Center", "OWC"));
        buildings.add(new Building("Plaza del Sol Performance Hall", "PDS"));
        buildings.add(new Building("Physical Plant Management", "PPM"));
        buildings.add(new Building("Police Services", "PS"));

        buildings.add(new Building("Recital Hall", "RH"));
        buildings.add(new Building("Sustainability Center", "SB"));
        buildings.add(new Building("Sierra Center", "SC"));
        buildings.add(new Building("Sagebrush Hall", "SG"));
        buildings.add(new Building("Sierra Hall", "SH"));
        buildings.add(new Building("Santa Susana Hall", "SN"));
        buildings.add(new Building("Sequoia Hall", "SQ"));
        buildings.add(new Building("Student Recreation Center", "SRC"));
        buildings.add(new Building("Sierra Tower", "ST"));

        buildings.add(new Building("Experimental Theatre", "TH"));
        buildings.add(new Building("The Soraya", "TS"));
        buildings.add(new Building("University Library", "UL"));
        buildings.add(new Building("University Park Apartments", "UP"));
        buildings.add(new Building("University Student Union", "USU"));
        buildings.add(new Building("University Village Apartments", "UV"));
        buildings.add(new Building("Valera Hall", "VH"));
        buildings.add(new Building("Women's Research and Resource Center", "WC"));

        // parking lots

        buildings.add(new Building("Parking Area B1", "B1"));
        buildings.add(new Building("Parking Area B2", "B2"));
        buildings.add(new Building("Parking Area B3", "B3"));
        buildings.add(new Building("Parking Area B4", "B4"));
        buildings.add(new Building("Parking Area B5", "B5"));
        buildings.add(new Building("Parking Area B6", "B6"));

        buildings.add(new Building("Parking Area D1", "D1"));
        buildings.add(new Building("Parking Area D6", "D6"));

        buildings.add(new Building("Parking Area E5", "E5"));
        buildings.add(new Building("Parking Area E6", "E6"));
        buildings.add(new Building("Parking Area E9", "E9"));

        buildings.add(new Building("Parking Area F10", "F10"));
        buildings.add(new Building("Parking Area F2", "F2"));
        buildings.add(new Building("Parking Area F3", "F3"));
        buildings.add(new Building("Parking Area F4", "F4"));
        buildings.add(new Building("Parking Area F5", "F5"));
        buildings.add(new Building("Parking Area F7", "F7"));
        buildings.add(new Building("Parking Area F8", "F8"));
        buildings.add(new Building("Parking Area F9", "F9"));

        buildings.add(new Building("Parking Area G1", "G1"));
        buildings.add(new Building("Parking Area G3", "G3"));
        buildings.add(new Building("Parking Area G4", "G4"));
        buildings.add(new Building("Parking Area G6", "G6"));
        buildings.add(new Building("Parking Area G7", "G7"));
        buildings.add(new Building("Parking Area G8", "G8"));
        buildings.add(new Building("Parking Area G9", "G9"));
        buildings.add(new Building("Parking Area G10", "G10"));
        buildings.add(new Building("Parking Area G11", "G11"));

        // buildings and locations that I am not sure I identified correctly

        buildings.add(new Building("East Conference Center", "ECC"));
        buildings.add(new Building("Goodman Hall", "GH"));
        buildings.add(new Building("Northridge Recreational Center Complex", "NRC"));
        buildings.add(new Building("USU SOL Center", "SOL"));
        buildings.add(new Building("USU Southwest Addition", "SWA"));
        buildings.add(new Building("Valera Nest Basic Needs Suite", "VN"));

        return buildings;
    }
}
    
