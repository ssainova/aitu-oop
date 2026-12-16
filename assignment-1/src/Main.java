import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n;
        try {
            n = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: invalid number of lockers");
            return;
        }

        LockerRoom room;
        try{
            room = new LockerRoom(n);
            String[] sizes = scanner.nextLine().trim().split("\\s+");
            if (sizes.length != n){
                System.out.println("Error: expected " + n + " locker sizes");
                return;
            }
            for (int i = 0; i < n; i++){
                int size = Integer.parseInt(sizes[i]);
                room.addLocker(size);
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: locker size must be a number");
            return;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            if (line.equalsIgnoreCase("exit")){
                break;
            }

            String[] words = line.split("\\s+");
            String command = words[0];

            try {
                if (command.equalsIgnoreCase("put")){
                    if (words.length < 3) {
                        System.out.println("Error: usage: put <name> <bagSize>");
                        continue;
                    }
                    String name = words[1];
                    int bagSize = Integer.parseInt(words[2]);
                    Student student = new Student(name, bagSize);
                    Locker assigned = room.put(student);
                    System.out.println(name + " -> locker " + assigned.getNumber() + " (" + assigned.getSize() + " l)");
                } else if (command.equalsIgnoreCase("take")){
                    if (words.length < 2) {
                        System.out.println("Error: usage: take <name>");
                        continue;
                    }
                    String name = words[1];
                    Locker emptied = room.take(name);
                    System.out.println(name + " took the bag from locker " + emptied.getNumber());
                } else if (command.equalsIgnoreCase("status")){
                    room.printStatus();
                } else if (command.equalsIgnoreCase("where")) {
                    if (words.length < 2) {
                        System.out.println("Error: usage: where <name>");
                        continue;
                    }
                    String name = words[1];
                    Locker found = room.findLockerByStudent(name);
                    System.out.println(name + ": locker " + found.getNumber());

                } else if (command.equalsIgnoreCase("report")) {
                    room.printReport();
                } else {
                    System.out.println("Error: unknown command");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: bag size must be a number");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}