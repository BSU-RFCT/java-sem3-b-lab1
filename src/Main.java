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

public static void printBreakfast(Food[] breakfast, boolean countCalories) {
    for (Food item : breakfast) {
        if (countCalories)
            System.out.println(item + " | calories: " + item.calculateCalories());
        else
            System.out.println(item);
    }
}

void main(String[] args) {
    boolean countCalories = false;
    boolean needSort = false;
    int sortVariant = 0;

    for (int i = 0; i < args.length; i++) {
        if (args[i].equals("-count")) {
            countCalories = true;
        } else if (args[i].equals("-sort")) {
            needSort = true;
            if (i + 1 < args.length) {
                try {
                    sortVariant = Integer.parseInt(args[i + 1]);
                    i++;
                } catch (NumberFormatException e) {
                    System.out.println("Неверный формат сортировки.");
                    sortVariant = 1;
                }
            }
        }
    }

    Food[] breakfast = {
            new Milk("Бурёнушка", 11.5),
            new Eggs("Савушкин продугт", 5),
            new Milk("Бычок", 11.5),
            new Eggs("Деревенские", 5),
            new Milk("Сельское", 11.5),
            new Eggs("Вкусные", 5),
    };

    Food find = new Milk("Тестовое молоко 1", 11.5);

    if (needSort) {
        FoodComparator comparator = new FoodComparator(sortVariant);
        Arrays.sort(breakfast, comparator);
    }

    CounterResult result = countBreakfast(breakfast, find, countCalories);

    System.out.println("Milk count: " + result.count());
    if (countCalories)
        System.out.println("Milk calories: " + result.calories());
    printBreakfast(breakfast, countCalories);
}
