public class Milk extends Food {
    private final double fat;
    private final String name;

    public Milk( String name, double fat) {
        this.name = name;
        this.fat = fat;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || o.getClass() != Milk.class) return false;
        return ((Milk) o).fat == this.fat;
    }

    @Override
    public String toString() {
        return "Milk " + name + " (" + this.fat + "%)";
    }

    @Override
    public int calculateCalories() {
        return (int) (32 + 9 * this.fat);
    }
}
