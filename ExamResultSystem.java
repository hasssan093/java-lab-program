import java.util.*;

/*
 * Program 8: Online Examination Result System using Enumerations and Autoboxing
 */
enum Grade {
    O("Outstanding", 90), A_PLUS("Excellent", 80), A("Very Good", 70),
    B("Good", 60), C("Average", 50), P("Pass", 40), F("Fail", 0);

    private final String remark;
    private final int minMarks;

    Grade(String remark, int minMarks) { this.remark = remark; this.minMarks = minMarks; }

    public String getRemark() { return remark; }
    public int getMinMarks() { return minMarks; }

    public static Grade fromMarks(int marks) {
        for (Grade g : values()) if (marks >= g.minMarks) return g;
        return F;
    }
}

class StudentResult {
    private final String name;
    private final List<Integer> marks = new ArrayList<>();   // autoboxing: int -> Integer

    public StudentResult(String name, int... subjectMarks) {
        this.name = name;
        for (int m : subjectMarks) marks.add(m);              // autoboxing
    }

    public void display() {
        int total = 0;                                        // auto-unboxing below
        for (Integer m : marks) total += m;
        double avg = (double) total / marks.size();
        Grade g = Grade.fromMarks((int) Math.round(avg));
        System.out.printf("%-12s Marks: %-22s Total: %3d  Avg: %6.2f  Grade: %-7s (%s)  Result: %s%n",
                name, marks, total, avg, g, g.getRemark(), g == Grade.F ? "FAIL" : "PASS");
    }

    public double average() {
        Integer sum = 0;
        for (Integer m : marks) sum += m;                     // unboxing + boxing
        return sum / (double) marks.size();
    }

    public String getName() { return name; }
}

public class ExamResultSystem {
    public static void main(String[] args) {
        List<StudentResult> results = new ArrayList<>();
        results.add(new StudentResult("Hamdan", 92, 88, 95, 90, 85));
        results.add(new StudentResult("Chirag", 78, 82, 74, 69, 80));
        results.add(new StudentResult("Ravikiran", 55, 61, 48, 52, 58));
        results.add(new StudentResult("Anil", 30, 42, 25, 38, 35));

        System.out.println("===== ONLINE EXAMINATION RESULTS =====");
        for (StudentResult r : results) r.display();

        System.out.println("\n===== GRADE SCALE (Enum) =====");
        for (Grade g : Grade.values())
            System.out.println(g + " -> " + g.getRemark() + " (>= " + g.getMinMarks() + ")");

        // Enum with switch
        Grade g = Grade.fromMarks(85);
        switch (g) {
            case O: System.out.println("\nTop performer!"); break;
            case A_PLUS: System.out.println("\n85 marks falls in A+ grade."); break;
            default: System.out.println("\nKeep going.");
        }

        // Autoboxing demo
        System.out.println("\n===== AUTOBOXING / UNBOXING =====");
        Integer boxed = 75;           // autoboxing
        int primitive = boxed;        // auto-unboxing
        Double d = 82.5;
        System.out.println("Boxed Integer: " + boxed + ", primitive int: " + primitive + ", Double: " + d);
        System.out.println("Topper: " + results.stream()
                .max(Comparator.comparingDouble(StudentResult::average)).get().getName());
    }
}
