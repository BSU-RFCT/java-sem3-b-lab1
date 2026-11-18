public abstract class Food implements Nutritious {
    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    protected abstract String getName();

    @Override
    public abstract int calculateCalories();
}
