package task2;

import java.util.ArrayList;
import java.util.List;

/**
 * Впорядкований список цілих чисел
 */
public class OrderedIntegerList implements IntegerList {
    private List<Integer> elements;

    public OrderedIntegerList() {
        this.elements = new ArrayList<>();
    }

    @Override
    public void add(int value) {
        // Бінарний пошук позиції для вставки
        int position = findInsertPosition(value);
        elements.add(position, value);
    }

    private int findInsertPosition(int value) {
        int left = 0;
        int right = elements.size();

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (elements.get(mid) < value) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }

    @Override
    public boolean remove(int value) {
        return elements.remove(Integer.valueOf(value));
    }

    @Override
    public int get(int index) {
        if (index < 0 || index >= elements.size()) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
        return elements.get(index);
    }

    @Override
    public int size() {
        return elements.size();
    }

    @Override
    public Iterator createIterator() {
        return new OrderedIterator(this);
    }

    List<Integer> getElements() {
        return elements;
    }
}