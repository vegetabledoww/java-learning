class Cat_06 extends Animal_06 {
    public Cat_06(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: meow");
    }
}
