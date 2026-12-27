public class GymMemberTest {
    public static void main(String[] args) {
        // normal cases
        GymMember m = new GymMember("Aliya", 20, 10000, 3);
        check("age is saved", m.getAge() == 20);
        m.extend(2);
        check("3 months + 2 months is 5", m.getMonthsLeft() == 5);
        m.applyDiscount(10);
        check("10% discount gives 9000", m.getMonthlyFee() == 9000);
        m.freeze();
        check("frozen member is not active", !m.isActive());
        GymMember next = new GymMember("Dana", 25);
        check("next ID is bigger by 1", next.getId() == m.getId() + 1);

        // boundary cases
        check("age 14 is accepted", new GymMember("Young", 14).getAge() == 14);
        check("0 months is not active", !new GymMember("Arman", 30, 10000, 0).isActive());
        Gym gym = new Gym(1);
        check("average age of empty gym is 0", gym.averageAge() == 0);
        check("remove from empty gym is false", !gym.removeById(1));
        gym.add(m);
        check("add to full gym is false", !gym.add(next));

        // invalid cases
        try {
            new GymMember("Child", 13);
            check("age 13 is rejected", false);
        } catch (IllegalArgumentException e) {
            check("age 13 is rejected", true);
        }
        try {
            new GymMember("", 20);
            check("empty name is rejected", false);
        } catch (IllegalArgumentException e) {
            check("empty name is rejected", true);
        }
        try {
            m.extend(0);
            check("extend by 0 months is rejected", false);
        } catch (IllegalArgumentException e) {
            check("extend by 0 months is rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}
