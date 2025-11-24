package task2;

/**
 * Демонстрація роботи впорядкованого списку та ітератора
 */
public class Demo2 {
    public static void main(String[] args) {
        System.out.println("=== Створення впорядкованого списку ===\n");

        IntegerList list = new OrderedIntegerList();

        // Додаємо числа у довільному порядку
        System.out.println("Додаємо елементи: 50, 20, 80, 10, 40, 70, 30");
        list.add(50);
        list.add(20);
        list.add(80);
        list.add(10);
        list.add(40);
        list.add(70);
        list.add(30);

        System.out.println("Розмір списку: " + list.size());

        // Створюємо ітератор та виводимо елементи
        System.out.println("\n=== Обхід списку за допомогою ітератора ===\n");
        Iterator iterator = list.createIterator();

        System.out.print("Елементи у впорядкованому вигляді: ");
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println();

        // Додаємо ще кілька елементів
        System.out.println("\n=== Додавання нових елементів ===\n");
        System.out.println("Додаємо: 5, 60, 90");
        list.add(5);
        list.add(60);
        list.add(90);

        // Знову виводимо всі елементи
        System.out.println("\n=== Обхід оновленого списку ===\n");
        iterator = list.createIterator();

        System.out.print("Оновлений список: ");
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println();

        // Видаляємо елемент
        System.out.println("\n=== Видалення елемента ===\n");
        System.out.println("Видаляємо елемент 40");
        list.remove(40);

        iterator = list.createIterator();
        System.out.print("Список після видалення: ");
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println();

        // Перевірка доступу за індексом
        System.out.println("\n=== Доступ за індексом ===\n");
        System.out.println("Елемент з індексом 0: " + list.get(0));
        System.out.println("Елемент з індексом 4: " + list.get(4));
        System.out.println("Елемент з індексом " + (list.size() - 1) + ": " + list.get(list.size() - 1));
    }
}