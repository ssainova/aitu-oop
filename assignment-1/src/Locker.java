public class Locker {
    private final int number;
    private final int size;
    private Student owner;

    public Locker (int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("Error: a locker number must be bigger than 0");
        }

        if (size < 1 || size > 100){
            throw new IllegalArgumentException("Error: a locker size must be 1-100");
        }

        this.number = number;
        this.size = size;
    }

    public boolean isFree(){
        return owner == null;
    }

    public int getNumber(){
        return number;
    }

    public int getSize(){
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    @Override
    public String toString(){
        if (isFree()) {
            return "Locker " + number + " (" + size + " l): free";
        }
        return "Locker " + number + " (" + size + " l): " + owner.getName() + ", bag " + owner.getBagSize() + " l";
    }

    public void put(Student student){
        if (student == null){
            throw new IllegalArgumentException("Error: student cannot be null");
        }
        if (!isFree()){
            throw new IllegalArgumentException("Error: locker " + number + " is already occupied");
        }
        if (student.getBagSize() > size){
            throw new IllegalArgumentException("Error: bag is too big for locker " + number);
        }
        this.owner = student;
    }

    public Student take(){
        if (isFree()){
            throw new IllegalArgumentException("Error: locker " + number + " is already free");
        }
        Student previousOwner = this.owner;
        this.owner = null;
        return previousOwner;
    }

    public int getEmptySpace(){
        if (isFree()){
            return size;
        }
        return size - owner.getBagSize();
    }
}
