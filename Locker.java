public class Locker {
    public static final int MIN_SIZE = 1;
    public static final int MAX_SIZE = 100;
    private int number;
    private int size;
    private Student owner;
    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("a locker number must be 1 or more");
        }
        if (size < MIN_SIZE || size > MAX_SIZE) {
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
        this.owner = null;
    }
    public boolean isFree() {
        return owner == null;
    }
    public boolean canHold(Student student) {
        return isFree() && student.getBagSize() <= size;
    }

    public void put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("a student must not be null");
        }
        if (!isFree()) {
            throw new IllegalArgumentException("locker " + number + " is already occupied");
        }
        if (student.getBagSize() > size) {
            throw new IllegalArgumentException("the bag does not fit into locker " + number);
        }
        owner = student;
    }
    public Student take() {
        if (isFree()) {
            throw new IllegalArgumentException("locker " + number + " is already free");
        }
        Student student = owner;
        owner = null;
        return student;
    }
    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }
    public String toStatusLine() {
        String line = "Locker " + number + " (" + size + " l): ";
        if (isFree()) {
            return line + "free";
        }
        return line + owner.getName() + ", bag " + owner.getBagSize() + " l";
    }
    public String toReportLine() {
        if (isFree()) {
            return toStatusLine();
        }
        return toStatusLine() + ", empty " + getEmptySpace() + " l";
    }
}
