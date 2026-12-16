import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        Locker[] lockers = new Locker[n];

        try {
            for (int i = 0; i < n; i++){
                int size = scanner.nextInt();
                lockers[i] = new Locker(i+1, size);
            }
            for (int i = 0; i < n; i++) {
                System.out.println(lockers[i]);
            }
        } catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}