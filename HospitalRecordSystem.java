import java.util.*;

/*
 * Program 9: Hospital Patient Record System using Generics
 */
// Generic class: T is the type of the patient ID (Integer, String, ...)
class Patient<T> {
    private final T id;
    private final String name;
    private final int age;
    private final String disease;

    public Patient(T id, String name, int age, String disease) {
        this.id = id; this.name = name; this.age = age; this.disease = disease;
    }

    public T getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDisease() { return disease; }

    @Override
    public String toString() {
        return String.format("ID: %-8s Name: %-12s Age: %-3d Disease: %s", id, name, age, disease);
    }
}

class InPatient<T> extends Patient<T> {
    private final int roomNo;
    public InPatient(T id, String name, int age, String disease, int roomNo) {
        super(id, name, age, disease);
        this.roomNo = roomNo;
    }
    @Override
    public String toString() { return super.toString() + "  Room: " + roomNo; }
}

// Generic repository with bounded type parameter
class RecordRepository<K, P extends Patient<K>> {
    private final Map<K, P> records = new LinkedHashMap<>();

    public void add(P patient) { records.put(patient.getId(), patient); }

    public P get(K id) { return records.get(id); }

    public boolean remove(K id) { return records.remove(id) != null; }

    public Collection<P> getAll() { return records.values(); }

    public int size() { return records.size(); }
}

public class HospitalRecordSystem {
    // Generic method
    static <T> void printAll(Collection<? extends Patient<T>> patients) {
        for (Patient<T> p : patients) System.out.println(p);
    }

    // Generic method with bounded type
    static <T extends Comparable<T>> T maxOf(List<T> list) {
        T max = list.get(0);
        for (T t : list) if (t.compareTo(max) > 0) max = t;
        return max;
    }

    public static void main(String[] args) {
        // Integer IDs
        RecordRepository<Integer, Patient<Integer>> repo1 = new RecordRepository<>();
        repo1.add(new Patient<>(1001, "Hamdan", 21, "Fever"));
        repo1.add(new InPatient<>(1002, "Chirag", 34, "Fracture", 204));
        repo1.add(new Patient<>(1003, "Ravikiran", 45, "Diabetes"));

        System.out.println("===== PATIENTS (Integer ID) =====");
        printAll(repo1.getAll());

        // String IDs using the same generic classes
        RecordRepository<String, Patient<String>> repo2 = new RecordRepository<>();
        repo2.add(new Patient<>("P-A01", "Anil", 60, "Hypertension"));
        repo2.add(new InPatient<>("P-A02", "Sunita", 29, "Appendicitis", 110));

        System.out.println("\n===== PATIENTS (String ID) =====");
        printAll(repo2.getAll());

        System.out.println("\nSearch ID 1002 : " + repo1.get(1002));
        System.out.println("Remove 1001    : " + repo1.remove(1001));
        System.out.println("Total records now in repo1: " + repo1.size());

        List<Integer> ages = new ArrayList<>();
        for (Patient<Integer> p : repo1.getAll()) ages.add(p.getAge());
        System.out.println("Oldest patient age (generic method): " + maxOf(ages));
    }
}
