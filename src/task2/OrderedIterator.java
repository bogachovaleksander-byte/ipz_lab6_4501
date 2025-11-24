package task2;

import java.util.NoSuchElementException;

/**
 * Ітератор для послідовного обходу впорядкованого списку
 */
public class OrderedIterator implements Iterator {
    private OrderedIntegerList list;
    private int currentIndex;

    public OrderedIterator(OrderedIntegerList list) {
        this.list = list;
        this.currentIndex = 0;
    }

    @Override
    public boolean hasNext() {
        return currentIndex < list.size();
    }

    @Override
    public int next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more elements");
        }
        return list.get(currentIndex++);
    }
}