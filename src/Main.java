import java.util.Arrays;

public static CounterResult countBreakfast(Food[] breakfast, Food find, boolean countCalories) {
    int count = 0;
    int calories = 0;

    for (Food item : breakfast) {
        if (item.equals(find)) {
            count++;
            if (countCalories) {
                calories += item.calculateCalories();
            }
        }
    }
    return new CounterResult(count, calories);
}

public static CounterResult printBreakfast(Food[] breakfast, boolean countCalories, boolean sort) {
    int count = 0;
    int calories = 0;
    for (Food item : breakfast) {
        count++;
        if (countCalories)
            calories += item.calculateCalories();
        IO.println(item.toString());
    }
    return new CounterResult(count, calories);
}

void main(String[] args) {
    boolean countCalories = false;
    boolean needSort = false;
    int sortVariant = 0;

    for (int i = 0; i < args.length; i++) {
        if (args[i].equals("-count"))
            countCalories = true;
        if (args[i].equals("-sort")) {
            needSort = true;

            if (i + 1 < args.length) {
                try {
                    sortVariant = Integer.parseInt(args[i + 1]);
                } catch (NumberFormatException e) {
                    System.out.println("Неверный формат сортировки.");
                    sortVariant = 1;
                }
            }
            break;
        }
    }

    Food[] breakfast = {
            new Milk("Тестовое молоко 1", 11.5),
            new Eggs("Тестовые яйца 1", 5),
            new Milk("Тестовое молоко 3", 11.5),
            new Eggs("Тестовые яйца 3", 5),
            new Milk("Тестовое молоко 2", 11.5),
            new Eggs("Тестовые яйца 2", 5),
    };

    Food find = new Milk("Тестовое молоко 1", 11.5);

    if (needSort) {
        FoodComparator comparator = new FoodComparator(sortVariant);
        Arrays.sort(breakfast, comparator);
    }

    CounterResult result = countBreakfast(breakfast, find, countCalories);

    IO.println("Milk count: " + result.count());
    if (countCalories)
        IO.println("Milk calories: " + result.calories());
    printBreakfast(breakfast, countCalories, true);
}
