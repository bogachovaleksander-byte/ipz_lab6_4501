package task2;
/**
 * Інтерфейс для списку цілих чисел
 */
public interface IntegerList {
    /**
     * Додає елемент до списку
     */
    void add(int value);

    /**
     * Видаляє елемент зі списку
     */
    boolean remove(int value);

    /**
     * Отримує елемент за індексом
     */
    int get(int index);

    /**
     * Повертає розмір списку
     */
    int size();

    /**
     * Фабричний метод для створення ітератора
     */
    Iterator createIterator();
}