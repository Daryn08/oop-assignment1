public class Gym {
    private GymMember[] members;
    private int count;

    public Gym(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        members = new GymMember[capacity];
        count = 0;
    }

    public int getCount() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == members.length;
    }

    public boolean add(GymMember member) {
        if (member == null) {
            throw new IllegalArgumentException("Member must not be null");
        }
        if (isFull()) {
            return false;
        }
        if (findById(member.getId()) != null) {
            return false;
        }
        members[count] = member;
        count++;
        return true;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (members[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    members[j] = members[j + 1];
                }
                members[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    public GymMember findById(int id) {
        for (int i = 0; i < count; i++) {
            if (members[i].getId() == id) {
                return members[i];
            }
        }
        return null;
    }

    public double averageAge() {
        if (isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum = sum + members[i].getAge();
        }
        return sum / count;
    }

    public int countActive() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (members[i].isActive()) {
                result++;
            }
        }
        return result;
    }

    public void printActive() {
        if (countActive() == 0) {
            System.out.println("No active members");
            return;
        }
        for (int i = 0; i < count; i++) {
            if (members[i].isActive()) {
                System.out.println(members[i]);
            }
        }
    }

    public void printAll() {
        if (isEmpty()) {
            System.out.println("Gym is empty");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(members[i]);
        }
    }
}
