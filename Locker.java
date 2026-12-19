public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("a locker number must be 1 or more");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
    }

    public boolean isFree() {
        return owner == null;
    }

    public void put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("a student must not be null");
        }
        if (owner != null) {
            throw new IllegalArgumentException("locker " + number + " is not free");
        }
        if (student.getBagSize() > size) {
            throw new IllegalArgumentException("the bag does not fit in locker " + number);
        }
        owner = student;
    }

    public void take() {
        owner = null;
    }

    public int getEmptySpace() {
        if (owner == null) {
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

    public String getStatusLine() {
        if (owner == null) {
            return "Locker " + number + " (" + size + " l): free";
        }
        return "Locker " + number + " (" + size + " l): " + owner.getName()
                + ", bag " + owner.getBagSize() + " l";
    }

    public String getReportLine() {
        if (owner == null) {
            return "Locker " + number + " (" + size + " l): free";
        }
        return "Locker " + number + " (" + size + " l): " + owner.getName()
                + ", bag " + owner.getBagSize() + " l, empty " + getEmptySpace() + " l";
    }
}
