public class Milk extends Food {
    private double fat;
    private String name;

    public Milk( String name, double fat) {
        this.name = name;
        this.fat = fat;
    }

    public double getFat() {
        return this.fat;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (o.getClass() != Milk.class) return false;
        return ((Milk) o).fat == this.fat;
    }

    @Override
    public String toString() {
        return "Milk " + name + " (" + this.fat + "%)";
    }

    @Override
    protected int calculateCalories() {
        return (int) (32 + 9 * this.fat);
    }
}
