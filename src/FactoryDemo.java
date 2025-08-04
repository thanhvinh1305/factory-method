package src;

public class FactoryDemo {
    public static void main(String[] args) {
        AnimalFactory animalFactory = new AnimalFactory();
        Animal animal1 = animalFactory.getAnimal("feline");
        Animal animal2 = animalFactory.getAnimal("canine");
        System.out.println("animal2 sound:" + animal2.makeSound());
        System.out.println("animal1 sound:" + animal1.makeSound());
    }
}
