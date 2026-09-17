public abstract class Food {
    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    protected abstract String getName();

    protected abstract int calculateCalories();
}
