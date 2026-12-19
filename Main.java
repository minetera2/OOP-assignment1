import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextLine()) {
            return;
        }
        int n;
        try {
            n = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: the number of lockers must be a number");
            return;
        }
        if (n < 1) {
            System.out.println("Error: the number of lockers must be 1 or more");
            return;
        }

        LockerRoom room = new LockerRoom(n);
        String[] sizes = new String[0];
        if (scanner.hasNextLine()) {
            sizes = scanner.nextLine().trim().split("\\s+");
        }
        for (int i = 0; i < sizes.length && i < n; i++) {
            try {
                room.addLocker(Integer.parseInt(sizes[i]));
            } catch (NumberFormatException e) {
                System.out.println("Error: a locker size must be a number");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println(room.getStatus());

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.equals("")) {
                continue;
            }
            String[] words = line.split("\\s+");

            if (words[0].equals("put") && words.length == 3) {
                try {
                    int size = Integer.parseInt(words[2]);
                    putStudent(room, words[1], size);
                } catch (NumberFormatException e) {
                    System.out.println("Error: a bag size must be a number");
                }
            } else if (words[0].equals("take") && words.length == 2) {
                takeStudent(room, words[1]);
            } else if (words[0].equals("where") && words.length == 2) {
                Locker locker = room.findByName(words[1]);
                if (locker == null) {
                    System.out.println("Error: " + words[1] + " has no locker");
                } else {
                    System.out.println(words[1] + ": locker " + locker.getNumber());
                }
            } else if (words[0].equals("status") && words.length == 1) {
                System.out.println(room.getStatus());
            } else if (words[0].equals("report") && words.length == 1) {
                System.out.println(room.getReport());
            } else if (words[0].equals("barcode") && words.length == 2) {
                runBarcode(words[1]);
            } else {
                System.out.println("Error: unknown command");
            }
        }
    }

    private static void putStudent(LockerRoom room, String name, int size) {
        try {
            Student student = new Student(name, size);
            Locker locker = room.put(student);
            System.out.println(name + " -> locker " + locker.getNumber()
                    + " (" + locker.getSize() + " l)");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void takeStudent(LockerRoom room, String name) {
        try {
            Locker locker = room.take(name);
            System.out.println(name + " took the bag from locker " + locker.getNumber());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void runBarcode(String barcode) {
        if (barcode.length() != 6) {
            System.out.println("Error: the barcode must have 6 digits");
            return;
        }
        int[] bags = new int[6];
        for (int i = 0; i < 6; i++) {
            char c = barcode.charAt(i);
            if (c < '0' || c > '9') {
                System.out.println("Error: the barcode must have only digits");
                return;
            }
            int d = c - '0';
            bags[i] = (d + 1) * 5;
        }

        int[] lockerSizes = {10, 20, 20, 30, 50, 80};
        LockerRoom room = new LockerRoom(6);
        for (int i = 0; i < 6; i++) {
            room.addLocker(lockerSizes[i]);
        }

        for (int i = 0; i < 6; i++) {
            putStudent(room, "S" + (i + 1), bags[i]);
        }
        takeStudent(room, "S2");
        takeStudent(room, "S5");
        putStudent(room, "S7", 40);
        putStudent(room, "S8", 15);
        System.out.println(room.getReport());
    }
}
