package task1;

/**
 * Демонстрація роботи з ігровим простором
 */
public class Demo1 {
    public static void main(String[] args) {
        System.out.println("=== Створення ігрового простору ===\n");

        // Створюємо рівень
        GameContainer level = new GameContainer("Level 1");

        // Створюємо кімнату 1
        GameContainer room1 = new GameContainer("Room 1");
        room1.addElement(new GameObject("Sword", "weapon", 100));
        room1.addElement(new GameObject("Health Potion", "item", 50));

        // Створюємо кімнату 2
        GameContainer room2 = new GameContainer("Room 2");
        room2.addElement(new GameObject("Gold Coin", "treasure", 10));
        room2.addElement(new GameObject("Enemy", "character", 150));

        // Додаємо кімнати до рівня
        level.addElement(room1);
        level.addElement(room2);

        System.out.println("Оригінальна структура:");
        level.display("");

        // Поверхневе клонування
        System.out.println("\n=== Поверхневе клонування ===\n");
        GameContainer shallowClone = (GameContainer) level.clone(false);

        System.out.println("Змінюємо значення об'єкта в оригіналі:");
        GameObject sword = (GameObject) ((GameContainer) level.getChildren().get(0))
                .getChildren().get(0);
        sword.setValue(200);

        System.out.println("\nОригінал після зміни:");
        level.display("");

        System.out.println("\nПоверхнева копія (зміни відображаються!):");
        shallowClone.display("");

        // Відновлюємо значення
        sword.setValue(100);

        // Глибоке клонування
        System.out.println("\n=== Глибоке клонування ===\n");
        GameContainer deepClone = (GameContainer) level.clone(true);

        System.out.println("Змінюємо значення об'єкта в оригіналі:");
        sword.setValue(300);

        System.out.println("\nОригінал після зміни:");
        level.display("");

        System.out.println("\nГлибока копія (зміни НЕ відображаються!):");
        deepClone.display("");

        // Додаткова демонстрація
        System.out.println("\n=== Додавання нового елемента в оригінал ===\n");
        ((GameContainer) level.getChildren().get(0)).addElement(
                new GameObject("Shield", "armor", 80));

        System.out.println("Оригінал:");
        level.display("");

        System.out.println("\nПоверхнева копія (новий елемент з'явився!):");
        shallowClone.display("");

        System.out.println("\nГлибока копія (нового елемента немає!):");
        deepClone.display("");
    }
}