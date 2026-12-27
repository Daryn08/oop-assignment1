public class GymMember {
    private static final int MIN_AGE = 14;
    private static final int MAX_AGE = 100;
    private static int nextId = 1;

    private final int id;
    private String name;
    private int age;
    private double monthlyFee;
    private int monthsLeft;
    private boolean frozen;

    public GymMember(String name, int age, double monthlyFee, int monthsLeft) {
        setName(name);
        setAge(age);
        setMonthlyFee(monthlyFee);
        setMonthsLeft(monthsLeft);
        this.frozen = false;
        this.id = nextId++;
    }

    public GymMember(String name, int age) {
        this(name, age, 10000, 1);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    public int getMonthsLeft() {
        return monthsLeft;
    }

    public boolean isFrozen() {
        return frozen;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be empty");
        }
        this.name = name;
    }

    public void setAge(int age) {
        if (age < MIN_AGE || age > MAX_AGE) {
            throw new IllegalArgumentException("Age must be from 14 to 100");
        }
        this.age = age;
    }

    public void setMonthlyFee(double monthlyFee) {
        if (monthlyFee <= 0) {
            throw new IllegalArgumentException("Monthly fee must be positive");
        }
        this.monthlyFee = monthlyFee;
    }

    private void setMonthsLeft(int monthsLeft) {
        if (monthsLeft < 0) {
            throw new IllegalArgumentException("Months must not be negative");
        }
        this.monthsLeft = monthsLeft;
    }

    public boolean isActive() {
        return monthsLeft > 0 && !frozen;
    }

    public void extend(int months) {
        if (months <= 0) {
            throw new IllegalArgumentException("Months must be positive");
        }
        monthsLeft = monthsLeft + months;
    }

    public boolean freeze() {
        if (!isActive()) {
            return false;
        }
        frozen = true;
        return true;
    }

    public boolean unfreeze() {
        if (!frozen) {
            return false;
        }
        frozen = false;
        return true;
    }

    public void applyDiscount(double percent) {
        if (percent <= 0 || percent >= 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        }
        monthlyFee = monthlyFee - monthlyFee * percent / 100;
    }

    @Override
    public String toString() {
        return "Member #" + id + ": " + name + ", age=" + age + ", fee=" + monthlyFee
                + ", months=" + monthsLeft + ", frozen=" + frozen;
    }
}
