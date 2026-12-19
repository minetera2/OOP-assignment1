public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("the capacity must be 1 or more");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalArgumentException("the locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public Locker findByName(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    public Locker put(Student student) {
        if (findByName(student.getName()) != null) {
            throw new IllegalArgumentException(student.getName() + " already has a locker");
        }

        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (current.isFree() && current.getSize() >= student.getBagSize()) {
                if (best == null || current.getSize() < best.getSize()) {
                    best = current;
                }
            }
        }

        if (best == null) {
            throw new IllegalArgumentException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }

    public Locker take(String name) {
        Locker locker = findByName(name);
        if (locker == null) {
            throw new IllegalArgumentException(name + " has no locker");
        }
        locker.take();
        return locker;
    }

    public int getCount() {
        return count;
    }

    public String getStatus() {
        String result = "";
        for (int i = 0; i < count; i++) {
            result = result + lockers[i].getStatusLine();
            if (i < count - 1) {
                result = result + "\n";
            }
        }
        return result;
    }

    public String getReport() {
        String result = "";
        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyVolume = 0;

        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            result = result + locker.getReportLine() + "\n";
            if (locker.isFree()) {
                freeVolume = freeVolume + locker.getSize();
            } else {
                occupied++;
                occupiedVolume = occupiedVolume + locker.getSize();
                bagsVolume = bagsVolume + locker.getOwner().getBagSize();
                emptyVolume = emptyVolume + locker.getEmptySpace();
            }
        }

        result = result + "Occupied lockers: " + occupied + " of " + count + "\n";
        result = result + "Free volume: " + freeVolume + " l\n";
        result = result + "Occupied volume: " + occupiedVolume + " l (bags " + bagsVolume
                + " l, empty " + emptyVolume + " l)";
        return result;
    }
}
