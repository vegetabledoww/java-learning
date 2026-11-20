class Dog_06 extends Animal_06 {
    public Dog_06(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: woof");
    }
}
