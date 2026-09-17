public class Eggs extends Food {
    private int number;
    private String name;

    public Eggs(String name, int number) {
        this.number = number;
        this.name = name;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj.getClass() != Eggs.class) return false;
        return ((Eggs) obj).number == this.number;
    }

    @Override
    protected int calculateCalories() {
        int baseValue = 160;
        return baseValue * this.number;
    }

    @Override
    public String toString() {
        return "Eggs " + name + " (" + this.number + ")";
    }
}
