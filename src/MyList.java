import java.util.Collection;

/**
 * A simplified List interface extending the Collection interface.
 * Provides index-based operations similar to java.util.List.
 *
 * @param <E> the type of elements stored in this list
 */
public interface MyList<E> extends Collection<E> {

    /**
     * Inserts the specified element at the specified position.
     * Elements at and after the position are shifted to the right.
     */
    void add(int index, E e);

    /**
     * Returns the element at the specified position.
     */
    E getElement(int index);

    /**
     * Returns the index of the first occurrence of the specified element.
     * Returns -1 if the element is not found.
     */
    int getIndexOf(Object e);

    /**
     * Returns the index of the last occurrence of the specified element.
     * Returns -1 if the element is not found.
     */
    int getIndexOfLast(E e);

    /**
     * Removes the element at the specified position.
     * Elements after the removed element are shifted to the left.
     * Returns the removed element.
     */
    E removeElement(int index);

    /**
     * Replaces the element at the specified position with the given element.
     * Returns the element previously at that position.
     */
    E setElement(int index, E e);

    /**
     * Appends the specified element to the end of this list.
     */
    @Override
    default boolean add(E e) {
        add(size(), e);
        return true;
    }

    /**
     * Returns true if this list contains no elements.
     */
    @Override
    default boolean isEmpty() {
        return size() == 0;
    }

    /**
     * Removes the first occurrence of the specified element.
     * Returns true if an element was removed.
     */
    @Override
    default boolean remove(Object e) {
        int index = getIndexOf(e);
        if (index >= 0) {
            removeElement(index);
            return true;
        }
        return false;
    }

    /**
     * Returns true if this list contains all elements of the specified collection.
     */
    @Override
    default boolean containsAll(Collection<?> c) {
        for (Object element : c) {
            if (!contains(element)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Adds all elements from the specified collection to this list.
     * Returns true if this list was modified.
     */
    @Override
    default boolean addAll(Collection<? extends E> c) {
        boolean modified = false;
        for (E element : c) {
            add(element);
            modified = true;
        }
        return modified;
    }

    /**
     * Removes all elements from this list that are also contained
     * in the specified collection.
     * Returns true if this list was modified.
     */
    @Override
    default boolean removeAll(Collection<?> c) {
        boolean modified = false;

        for (Object element : c) {
            while (remove(element)) {
                modified = true;
            }
        }

        return modified;
    }

    /**
     * Retains only the elements in this list that are also contained
     * in the specified collection.
     * Returns true if this list was modified.
     */
    @Override
    default boolean retainAll(Collection<?> c) {
        boolean modified = false;

        // Iterate backwards to avoid index shifting issues
        for (int i = size() - 1; i >= 0; i--) {
            if (!c.contains(getElement(i))) {
                removeElement(i);
                modified = true;
            }
        }

        return modified;
    }

    /**
     * Returns an array containing all elements in this list.
     */
    @Override
    default Object[] toArray() {
        Object[] array = new Object[size()];

        for (int i = 0; i < size(); i++) {
            array[i] = getElement(i);
        }

        return array;
    }

    /**
     * Returns an array containing all elements in this list.
     * If the specified array is too small, a new array of the same type is created.
     */
    @Override
    @SuppressWarnings("unchecked")
    default <T> T[] toArray(T[] a) {
        if (a.length < size()) {
            a = (T[]) java.lang.reflect.Array.newInstance(
                    a.getClass().getComponentType(), size());
        }

        for (int i = 0; i < size(); i++) {
            a[i] = (T) getElement(i);
        }

        if (a.length > size()) {
            a[size()] = null;
        }

        return a;
    }
}