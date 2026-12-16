public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity){
        if (capacity < 1){
            throw new IllegalArgumentException("Error: capacity must be at least 1");
        }
        this.lockers = new Locker[capacity];
        this.count = 0;
    }

    public void addLocker(int size){
        if (count >= lockers.length){
            throw new IllegalArgumentException("Error: locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public Locker put(Student student){
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && student.getName().equals(lockers[i].getOwner().getName())){
                throw new IllegalArgumentException("Error: " + student.getName() + " already has a locker");
            }
        }
        Locker bestLocker = null;
        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree() && lockers[i].getSize() >= student.getBagSize()){
                if (bestLocker == null || lockers[i].getSize() < bestLocker.getSize()){
                    bestLocker = lockers[i];
                }
            }
        }
        if (bestLocker == null){
            throw new IllegalArgumentException("Error: no free locker for " + student.getName());
        }
        bestLocker.put(student);
        return bestLocker;
    }

    public Locker take(String name){
        Locker locker = findLockerByStudent(name); // swapped the earlier search mechanism to a method from task 3
        locker.take();
        return locker;
    }

    public void printStatus(){
        for (int i = 0; i < count; i++){
            System.out.println(lockers[i]);
        }
    }

    public Locker findLockerByStudent(String name){
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Error: student name cannot be empty");
        }
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && name.equals(lockers[i].getOwner().getName())) {
                return lockers[i];
            }
        }
        throw new IllegalArgumentException("Error: " + name + " has no locker");
    }

    public void printReport(){
        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyInOccupied = 0;

        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            if (l.isFree()) {
                System.out.println(l);
                freeVolume += l.getSize();
            } else {
                System.out.println(l + ", empty " + l.getEmptySpace() + " l");
                occupiedCount++;
                occupiedVolume += l.getSize();
                bagsVolume += l.getOwner().getBagSize();
                emptyInOccupied += l.getEmptySpace();
            }
        }

        System.out.println("Occupied lockers: " + occupiedCount + " of " + count);
        System.out.println("Free volume: " + freeVolume + " l");
        System.out.println("Occupied volume: " + occupiedVolume + " l (bags " + bagsVolume + " l, empty " + emptyInOccupied + " l)");
    }
}
