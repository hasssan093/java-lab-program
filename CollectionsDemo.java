import java.util.*;

/*
 * Program 10: Bus Route Management and College Placement Registration Systems
 *             using LinkedList, ArrayList, HashMap and Iterator
 */
class BusRouteManager {
    // LinkedList: stops can be inserted/removed anywhere efficiently
    private final LinkedList<String> stops = new LinkedList<>();

    public void addStop(String stop) { stops.add(stop); }
    public void addStopAt(int index, String stop) { stops.add(index, stop); }
    public void addAtStart(String stop) { stops.addFirst(stop); }
    public boolean removeStop(String stop) { return stops.remove(stop); }

    public void displayRoute() {
        System.out.print("Route: ");
        Iterator<String> it = stops.iterator();
        while (it.hasNext()) {
            System.out.print(it.next());
            if (it.hasNext()) System.out.print(" -> ");
        }
        System.out.println();
    }

    public void displayReverse() {
        System.out.print("Return Route: ");
        Iterator<String> it = stops.descendingIterator();
        while (it.hasNext()) {
            System.out.print(it.next());
            if (it.hasNext()) System.out.print(" -> ");
        }
        System.out.println();
    }

    public int totalStops() { return stops.size(); }
}

class PlacementStudent {
    private final String usn;
    private final String name;
    private final double cgpa;

    public PlacementStudent(String usn, String name, double cgpa) {
        this.usn = usn; this.name = name; this.cgpa = cgpa;
    }
    public String getUsn() { return usn; }
    public String getName() { return name; }
    public double getCgpa() { return cgpa; }

    @Override
    public String toString() { return usn + " | " + name + " | CGPA " + cgpa; }
}

class PlacementRegistration {
    // ArrayList: ordered list of all registrations
    private final ArrayList<PlacementStudent> registered = new ArrayList<>();
    // HashMap: company -> list of applicants
    private final HashMap<String, ArrayList<PlacementStudent>> companyApplications = new HashMap<>();

    public void register(PlacementStudent s) { registered.add(s); }

    public void apply(String company, PlacementStudent s) {
        companyApplications.computeIfAbsent(company, k -> new ArrayList<>()).add(s);
    }

    public void displayRegistered() {
        System.out.println("Registered students:");
        for (PlacementStudent s : registered) System.out.println("  " + s);
    }

    // Remove ineligible students safely using Iterator
    public void removeBelowCgpa(double minCgpa) {
        Iterator<PlacementStudent> it = registered.iterator();
        while (it.hasNext()) {
            PlacementStudent s = it.next();
            if (s.getCgpa() < minCgpa) {
                System.out.println("  Removed (CGPA < " + minCgpa + "): " + s.getName());
                it.remove();
            }
        }
    }

    public void displayApplications() {
        for (Map.Entry<String, ArrayList<PlacementStudent>> e : companyApplications.entrySet()) {
            System.out.println(e.getKey() + " (" + e.getValue().size() + " applicants)");
            for (PlacementStudent s : e.getValue()) System.out.println("   - " + s.getName());
        }
    }
}

public class CollectionsDemo {
    public static void main(String[] args) {
        System.out.println("===== BUS ROUTE MANAGEMENT (LinkedList) =====");
        BusRouteManager route = new BusRouteManager();
        route.addStop("BMSCE");
        route.addStop("Basavanagudi");
        route.addStop("Jayanagar");
        route.addStop("Majestic");
        route.displayRoute();
        route.addStopAt(2, "Lalbagh");
        route.addAtStart("Depot");
        System.out.println("After adding Lalbagh and Depot:");
        route.displayRoute();
        route.removeStop("Jayanagar");
        System.out.println("After removing Jayanagar:");
        route.displayRoute();
        route.displayReverse();
        System.out.println("Total stops: " + route.totalStops());

        System.out.println("\n===== COLLEGE PLACEMENT REGISTRATION (ArrayList, HashMap, Iterator) =====");
        PlacementRegistration reg = new PlacementRegistration();
        PlacementStudent s1 = new PlacementStudent("1BM23CV001", "Hamdan", 8.6);
        PlacementStudent s2 = new PlacementStudent("1BM23CS045", "Chirag", 9.2);
        PlacementStudent s3 = new PlacementStudent("1BM23IS030", "Ravikiran", 6.1);
        reg.register(s1); reg.register(s2); reg.register(s3);
        reg.displayRegistered();

        System.out.println("\nApplying eligibility filter (min CGPA 7.0):");
        reg.removeBelowCgpa(7.0);
        reg.displayRegistered();

        reg.apply("Infosys", s1);
        reg.apply("Infosys", s2);
        reg.apply("TCS", s2);
        System.out.println("\nCompany-wise applications:");
        reg.displayApplications();
    }
}
