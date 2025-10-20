import java.util.Scanner;

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan usia Anda: ");
        int age = sc.nextInt();

        try {
            if (age <= 0 || age >= 120) {
                throw new InvalidAgeException("Usia tidak valid! (harus 0 < usia < 120)");
            }
            System.out.println("Usia valid: " + age);
        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
