class Voter {
    private int age;

    void setAge(int age) {
        if (age > 0) {
            this.age = age;
        }
    }

    boolean isEligible() {
        return age >= 18;
    }

    public static void main(String[] args) {
        Voter v = new Voter();
        v.setAge(20);
        System.out.println(v.isEligible());
    }
}
