public class Eggs extends Food {
    private final int number;
    private final String name;

    public Eggs(String name, int number) {
        this.number = number;
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != Eggs.class) return false;
        return ((Eggs) obj).number == this.number;
    }

    @Override
    public int calculateCalories() {
        int baseValue = 90;
        return baseValue * this.number;
    }

    @Override
    public String toString() {
        return "Eggs " + name + " (" + this.number + ")";
    }
}
