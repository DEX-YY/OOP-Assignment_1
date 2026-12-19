public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("the number of lockers must be 1 or more");
        }
        lockers = new Locker[capacity];
        count = 0;
    }
    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalArgumentException("the locker room is full");
        }
        lockers[count] = new Locker(count + 1, size); // may throw, then count is not changed
        count++;
    }
    public Locker put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("a student must not be null");
        }
        if (findLockerOf(student.getName()) != null) {
            throw new IllegalArgumentException(student.getName() + " already has a locker");
        }
        Locker best = findBestLocker(student);
        if (best == null) {
            throw new IllegalArgumentException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }
    public Locker take(String name) {
        Locker locker = findLockerOf(name);
        if (locker == null) {
            throw new IllegalArgumentException(name + " has no locker");
        }
        locker.take();
        return locker;
    }
    public Locker findLockerOf(String name) {
        for (int i = 0; i < count; i++) {
            Student owner = lockers[i].getOwner();
            if (owner != null && owner.getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }
    public Locker locate(String name) {
        Locker locker = findLockerOf(name);
        if (locker == null) {
            throw new IllegalArgumentException(name + " has no locker");
        }
        return locker;
    }
    private Locker findBestLocker(Student student) {
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (locker.canHold(student) && (best == null || locker.getSize() < best.getSize())) {
                best = locker;
            }
        }
        return best;
    }
    public int getCount() {
        return count;
    }
    public int countOccupied() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                result++;
            }
        }
        return result;
    }
    public int getFreeVolume() {
        int sum = 0;
        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree()) {
                sum += lockers[i].getSize();
            }
        }
        return sum;
    }
    public int getOccupiedVolume() {
        int sum = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                sum += lockers[i].getSize();
            }
        }
        return sum;
    }
    public int getBagsVolume() {
        int sum = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                sum += lockers[i].getOwner().getBagSize();
            }
        }
        return sum;
    }
    public int getEmptyVolume() {
        return getOccupiedVolume() - getBagsVolume();
    }

    public String[] getStatusLines() {
        String[] lines = new String[count];
        for (int i = 0; i < count; i++) {
            lines[i] = lockers[i].toStatusLine();
        }
        return lines;
    }
    public String[] getReportLines() {
        String[] lines = new String[count + 3];
        for (int i = 0; i < count; i++) {
            lines[i] = lockers[i].toReportLine();
        }
        lines[count] = "Occupied lockers: " + countOccupied() + " of " + count;
        lines[count + 1] = "Free volume: " + getFreeVolume() + " l";
        lines[count + 2] = "Occupied volume: " + getOccupiedVolume() + " l (bags "
                + getBagsVolume() + " l, empty " + getEmptyVolume() + " l)";
        return lines;
    }
}
