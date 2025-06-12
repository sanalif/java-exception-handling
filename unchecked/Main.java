package unchecked;

public class Main {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3};
        try {
            // Attempt to access an index that is out of bounds
            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            // Handle the unchecked exception
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }

        try {
            // Attempt to divide by zero
            int result = 10 / 5;
            System.out.println("Hasil: " + result);
        } catch (Exception e) {
            // Handle the unchecked exception
            System.out.println("Tidak bisa membagi dengan nol: " + e.getMessage());
        }
    }
}