package task2;

/**
 * Інтерфейс ітератора для обходу колекції
 */
public interface Iterator {
    /**
     * Перевіряє наявність наступного елемента
     */
    boolean hasNext();

    /**
     * Повертає наступний елемент
     */
    int next();
}