package pr6.collections;

import java.util.Objects;

public class MyArrayList<T> {
    private Object[] data = new Object[2];
    private int size;

    public int size() { return size; }
    public void add(T value) { add(size, value); }
    public void add(int index, T value) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException("Индекс: " + index);
        if (size == data.length) {
            Object[] larger = new Object[data.length * 2];
            System.arraycopy(data, 0, larger, 0, size);
            data = larger;
        }
        System.arraycopy(data, index, data, index + 1, size - index);
        data[index] = value;
        size++;
    }
    @SuppressWarnings("unchecked")
    public T get(int index) {
        checkIndex(index);
        return (T) data[index];
    }
    public T set(int index, T value) {
        T old = get(index);
        data[index] = value;
        return old;
    }
    public T remove(int index) {
        T old = get(index);
        System.arraycopy(data, index + 1, data, index, size - index - 1);
        data[--size] = null;
        return old;
    }
    public boolean remove(Object value) {
        for (int i = 0; i < size; i++) {
            if (Objects.equals(data[i], value)) { remove(i); return true; }
        }
        return false;
    }
    public boolean contains(Object value) {
        for (int i = 0; i < size; i++) if (Objects.equals(data[i], value)) return true;
        return false;
    }
    public Object[] toArray() {
        Object[] result = new Object[size];
        System.arraycopy(data, 0, result, 0, size);
        return result;
    }
    private void checkIndex(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException("Индекс: " + index);
    }
}
