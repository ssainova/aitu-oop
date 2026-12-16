public class TestRunner {
    public static void main(String[] args) {
        System.out.printf("%-3s | %-30s | %-35s | %-35s | %-6s%n",
                "#", "Input", "Expected", "Actual", "Result");
        System.out.println("-".repeat(118));

        LockerRoom room = new LockerRoom(6);
        int[] sizes = {10, 20, 20, 30, 50, 80};
        for (int s : sizes) {
            room.addLocker(s);
        }

        // Test 1: Normal - put Aliya 15
        Locker l1 = room.put(new Student("Aliya", 15));
        printRow(1, "put Aliya 15", "Aliya -> locker 2 (20 l)",
                "Aliya -> locker " + l1.getNumber() + " (" + l1.getSize() + " l)");

        // Test 2: Edge - exact fit (20 l into 20 l)
        Locker l2 = room.put(new Student("Dana", 20));
        printRow(2, "put Dana 20", "locker 3 (20 l), empty 0 l",
                "locker " + l2.getNumber() + " (" + l2.getSize() + " l), empty " + l2.getEmptySpace() + " l");

        // Test 3: Normal - take Aliya
        Locker l3 = room.take("Aliya");
        printRow(3, "take Aliya", "Aliya took the bag from locker 2",
                "Aliya took the bag from locker " + l3.getNumber());

        // Test 4: Edge - tie-breaker (two free 20 l lockers -> picks smaller number #2)
        room.take("Dana");
        Locker l4 = room.put(new Student("Aidos", 15));
        printRow(4, "put Aidos 15 (two 20 l free)", "Aidos -> locker 2 (20 l)",
                "Aidos -> locker " + l4.getNumber() + " (" + l4.getSize() + " l)");

        // Test 5: Normal - where Aidos
        Locker l5 = room.findLockerByStudent("Aidos");
        printRow(5, "where Aidos", "Aidos: locker 2",
                "Aidos: locker " + l5.getNumber());

        // Test 6: Edge - min (1 l) and max (100 l) sizes
        LockerRoom edgeRoom = new LockerRoom(2);
        edgeRoom.addLocker(1);
        edgeRoom.addLocker(100);
        Locker minL = edgeRoom.put(new Student("MinUser", 1));
        Locker maxL = edgeRoom.put(new Student("MaxUser", 100));
        printRow(6, "1 l and 100 l lockers/bags", "1 l -> #1, 100 l -> #2",
                minL.getSize() + " l -> #" + minL.getNumber() + ", " + maxL.getSize() + " l -> #" + maxL.getNumber());

        // Test 7: Wrong input - bag size > 100
        String actual7 = "No error";
        try {
            room.put(new Student("Erlan", 120));
        } catch (IllegalArgumentException e) {
            actual7 = e.getMessage();
        }
        printRow(7, "put Erlan 120", "Error: a bag must have 1-100 l", actual7);

        // Test 8: Wrong input - locker size 0
        String actual8 = "No error";
        try {
            LockerRoom badRoom = new LockerRoom(1);
            badRoom.addLocker(0);
        } catch (IllegalArgumentException e) {
            actual8 = e.getMessage();
        }
        printRow(8, "addLocker(0)", "Error: a locker size must be 1-100", actual8);

        // Test 9: Wrong input - student already has a locker
        String actual9 = "No error";
        try {
            room.put(new Student("Aidos", 10));
        } catch (IllegalArgumentException e) {
            actual9 = e.getMessage();
        }
        printRow(9, "put Aidos 10 (duplicate)", "Error: Aidos already has a locker", actual9);

        // Test 10: Wrong input - take for student with no locker
        String actual10 = "No error";
        try {
            room.take("Bob");
        } catch (IllegalArgumentException e) {
            actual10 = e.getMessage();
        }
        printRow(10, "take Bob", "Error: Bob has no locker", actual10);
    }

    private static void printRow(int num, String input, String expected, String actual) {
        String result = expected.equals(actual) ? "PASS" : "FAIL";
        System.out.printf("%-3d | %-30s | %-35s | %-35s | %-6s%n",
                num, input, expected, actual, result);
    }
}
