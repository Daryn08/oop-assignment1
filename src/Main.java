public class Main {
    public static void main(String[] args) {
        Gym gym = new Gym(3);
        System.out.println("Is gym empty: " + gym.isEmpty());
        gym.printAll();

        GymMember aliya = new GymMember("Aliya", 20, 12000, 3);
        GymMember arman = new GymMember("Arman", 30, 15000, 0);
        GymMember dana = new GymMember("Dana", 25);

        System.out.println("Add Aliya: " + gym.add(aliya));
        System.out.println("Add Aliya again: " + gym.add(aliya));
        System.out.println("Add Arman: " + gym.add(arman));
        System.out.println("Add Dana: " + gym.add(dana));
        System.out.println("Is gym full: " + gym.isFull());
        System.out.println("Add to full gym: " + gym.add(new GymMember("Timur", 40)));

        System.out.println("\nAll members:");
        gym.printAll();

        System.out.println("\nGetters:");
        System.out.println("ID: " + aliya.getId());
        System.out.println("Name: " + aliya.getName());
        System.out.println("Age: " + aliya.getAge());
        System.out.println("Monthly fee: " + aliya.getMonthlyFee());
        System.out.println("Months left: " + aliya.getMonthsLeft());
        System.out.println("Frozen: " + aliya.isFrozen());

        System.out.println("\nSetters:");
        dana.setName("Dana S.");
        dana.setAge(28);
        dana.setMonthlyFee(11000);
        System.out.println(dana);

        System.out.println("\nMember methods:");
        System.out.println("Is Arman active: " + arman.isActive());
        arman.extend(2);
        System.out.println("Is Arman active after extend: " + arman.isActive());
        System.out.println("Freeze Dana: " + dana.freeze());
        System.out.println("Freeze Dana again: " + dana.freeze());
        System.out.println("Freeze Aliya: " + aliya.freeze());
        System.out.println("Unfreeze Aliya: " + aliya.unfreeze());
        aliya.applyDiscount(10);
        System.out.println("Aliya's fee after 10% discount: " + aliya.getMonthlyFee());

        System.out.println("\nGym methods:");
        System.out.println("Find by ID 2: " + gym.findById(2));
        System.out.println("Find by ID 99: " + gym.findById(99));
        System.out.println("Average age: " + gym.averageAge());
        System.out.println("Active count: " + gym.countActive());
        System.out.println("Active members:");
        gym.printActive();
        System.out.println("Remove ID 1: " + gym.removeById(1));
        System.out.println("Remove ID 99: " + gym.removeById(99));
        System.out.println("Members left: " + gym.getCount());
        gym.printAll();

        System.out.println("\nValidation:");
        try {
            new GymMember("Child", 5);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        System.out.println("Program continues");
    }
}
