class Student_05 {
    private String name;
    private int age;
    private int score;

    public Student_05(String name, int age, int score) {
        this.name = name;
        this.age = age;
        this.score = score;
    }

    public void updateScore(int newScore) {
        score = newScore;
    }

    public boolean isPassed() {
        return score >= 60;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public void printInfo() {
        System.out.println(name + ": age = " + age
                + ", score = " + score
                + ", passed = " + isPassed());
    }
}
