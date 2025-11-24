package task1;

/**
 * Базовий інтерфейс для всіх елементів гри
 */
public interface GameElement extends Cloneable {
    /**
     * Створює копію об'єкта
     * @param deep true для глибокого клонування, false для поверхневого
     * @return клон об'єкта
     */
    GameElement clone(boolean deep);

    /**
     * Виводить інформацію про елемент
     * @param indent відступ для ієрархії
     */
    void display(String indent);

    /**
     * Отримує назву елемента
     */
    String getName();
}