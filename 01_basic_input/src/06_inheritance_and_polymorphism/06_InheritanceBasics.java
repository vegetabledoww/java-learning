import java.util.ArrayList;
import java.util.Scanner;

class InheritanceBasics_06 {
    public static Animal_06 createAnimal(String type, String name) {
        if (type.equals("dog")) {
            return new Dog_06(name);
        }
        return new Cat_06(name);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Animal_06> animals = new ArrayList<>();

        System.out.println("Enter animal count (1 to 1000):");
        int count = scanner.nextInt();
        System.out.println("Enter animal type (dog or cat) and name:");
        for (int index = 0; index < count; index++) {
            String type = scanner.next();
            String name = scanner.next();
            animals.add(createAnimal(type, name));
        }

        System.out.println("sounds:");
        for (Animal_06 animal : animals) {
            animal.makeSound();
        }
        scanner.close();
    }
}
