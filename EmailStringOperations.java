import java.util.Scanner;

/*
 * Program 6: Accept a Student's Email Address and Perform Various String Operations
 */
public class EmailStringOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student email address: ");
        String email = sc.nextLine().trim();

        System.out.println("\n===== STRING OPERATIONS =====");
        System.out.println("Original email        : " + email);
        System.out.println("Length                : " + email.length());
        System.out.println("Upper case            : " + email.toUpperCase());
        System.out.println("Lower case            : " + email.toLowerCase());

        int at = email.indexOf('@');
        int dot = email.lastIndexOf('.');
        boolean valid = at > 0 && dot > at + 1 && dot < email.length() - 1
                && email.indexOf('@') == email.lastIndexOf('@') && !email.contains(" ");
        System.out.println("Valid format          : " + (valid ? "Yes" : "No"));

        if (valid) {
            String username = email.substring(0, at);
            String domain = email.substring(at + 1);
            String extension = email.substring(dot + 1);
            System.out.println("Username              : " + username);
            System.out.println("Domain                : " + domain);
            System.out.println("Extension (TLD)       : " + extension);
            System.out.println("Character at index 0  : " + email.charAt(0));
            System.out.println("Index of '@'          : " + at);
            System.out.println("Starts with 'student' : " + email.startsWith("student"));
            System.out.println("Ends with '.edu'/.in  : " + (email.endsWith(".edu") || email.endsWith(".in")));
            System.out.println("Contains 'bms'        : " + email.toLowerCase().contains("bms"));
            System.out.println("Replace '.' with '_'  : " + email.replace('.', '_'));
            System.out.println("Reversed username     : " + new StringBuilder(username).reverse());
            String[] parts = domain.split("\\.");
            System.out.println("Domain parts          : " + String.join(" | ", parts));
            System.out.println("Masked email          : " + username.charAt(0)
                    + "*".repeat(Math.max(0, username.length() - 2))
                    + username.charAt(username.length() - 1) + "@" + domain);

            int digits = 0, letters = 0;
            for (char c : username.toCharArray()) {
                if (Character.isDigit(c)) digits++;
                else if (Character.isLetter(c)) letters++;
            }
            System.out.println("Letters / Digits in username: " + letters + " / " + digits);
            System.out.println("Equals (ignore case) 'TEST@TEST.COM': " + email.equalsIgnoreCase("TEST@TEST.COM"));
        } else {
            System.out.println("Please enter a valid email like name@college.edu");
        }
        sc.close();
    }
}
