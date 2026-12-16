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
        for (int i = 0; i < count; i++) {
            if (name != null && !lockers[i].isFree() && name.equals(lockers[i].getOwner().getName())){
                lockers[i].take();
                return lockers[i];
            }
        }
        throw new IllegalArgumentException("Error: " + name + " has no locker");
    }

    public void printStatus(){
        for (int i = 0; i < count; i++){
            System.out.println(lockers[i]);
        }
    }

    public
}
