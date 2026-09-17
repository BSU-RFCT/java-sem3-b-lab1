import java.util.Comparator;

public class FoodComparator implements Comparator<Food> {
    private final int variant;

    public FoodComparator(int variant) {
        this.variant = variant;
    }

    @Override
    public int compare(Food food1, Food food2) {
        return switch (variant) {
            case 1 -> food1.getName().compareTo(food2.getName());
            case 2 -> Integer.compare(food1.calculateCalories(), food2.calculateCalories());
            default -> 0;
        };
    }
}
