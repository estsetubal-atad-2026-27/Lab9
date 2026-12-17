package pt.estsetubal.atad.lab9;

/**
 * Array-based {@link List} implementation.
 *
 * <p>The representation is an array plus a counter. The helper methods
 * {@link #ensureCapacity()} and {@link #shrink()} are already implemented: call
 * them from the operations, at the right moment. The shifting of elements is
 * written inside each operation (this laboratory does not use a separate
 * layer of primitives).</p>
 *
 * <p>Costs to document in each operation (see the slides): accessing an index
 * is O(1); inserting or removing at index {@code i} is O(n), except at the end
 * of the list, where it is O(1) (amortized O(1) when the array has to grow).</p>
 *
 * @param <E> the type of elements stored in the list
 */
public class ListArray<E> implements List<E> {

    private static final int INITIAL_CAPACITY = 100;

    private E[] elements;
    private int size;

    @SuppressWarnings("unchecked")
    public ListArray() {
        elements = (E[]) new Object[INITIAL_CAPACITY];
        size = 0;
    }

    /**
     * Appends an element at the end of the list.
     *
     * <p>Cost: O(1) amortized.</p>
     *
     * @param element the element to append
     * @throws IllegalArgumentException if {@code element} is {@code null}
     */
    @Override
    public void add(E element) {
        throw new UnsupportedOperationException("TODO: implement add(E)");
    }

    /**
     * Inserts an element at the given index, shifting to the right the elements
     * from {@code index} to {@code size - 1}.
     *
     * <p>Cost: O(n); O(1) when {@code index == size}.</p>
     *
     * @param index   the position at which to insert the element, from 0 to
     *                {@link #size()} inclusive
     * @param element the element to insert
     * @throws IndexOutOfBoundsException if {@code index < 0 || index > size()}
     * @throws IllegalArgumentException  if {@code element} is {@code null}
     */
    @Override
    public void add(int index, E element) {
        throw new UnsupportedOperationException("TODO: implement add(int, E)");
    }

    /**
     * Returns the element at the given index.
     *
     * <p>Cost: O(1).</p>
     *
     * @param index the position of the element, from 0 to {@code size() - 1}
     * @return the element at the given index
     * @throws IndexOutOfBoundsException if {@code index < 0 || index >= size()}
     */
    @Override
    public E get(int index) {
        throw new UnsupportedOperationException("TODO: implement get");
    }

    /**
     * Replaces the element at the given index.
     *
     * <p>Cost: O(1).</p>
     *
     * @param index   the position of the element to replace
     * @param element the new element
     * @return the element previously stored at the given index
     * @throws IndexOutOfBoundsException if {@code index < 0 || index >= size()}
     * @throws IllegalArgumentException  if {@code element} is {@code null}
     */
    @Override
    public E set(int index, E element) {
        throw new UnsupportedOperationException("TODO: implement set");
    }

    /**
     * Removes and returns the element at the given index, shifting to the left
     * the elements after it.
     *
     * <p>Cost: O(n); O(1) when {@code index == size - 1}.</p>
     *
     * @param index the position of the element to remove
     * @return the removed element
     * @throws IndexOutOfBoundsException if {@code index < 0 || index >= size()}
     */
    @Override
    public E remove(int index) {
        throw new UnsupportedOperationException("TODO: implement remove");
    }

    /**
     * Returns the number of elements in the list.
     *
     * <p>Cost: O(1).</p>
     *
     * @return the number of elements
     */
    @Override
    public int size() {
        throw new UnsupportedOperationException("TODO: implement size");
    }

    /**
     * Checks whether the list is empty.
     *
     * <p>Cost: O(1).</p>
     *
     * @return true if the list is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("TODO: implement isEmpty");
    }

    /**
     * Removes all elements from the list.
     *
     * <p>Cost: O(n).</p>
     */
    @Override
    public void clear() {
        throw new UnsupportedOperationException("TODO: implement clear");
    }

    /**
     * Grows the array when it is full: doubles the capacity and copies the
     * {@code size} valid elements, in logical order.
     *
     * <p>Call it <b>before</b> writing a new element, in {@code add(E)} and
     * {@code add(int, E)}.</p>
     */
    @SuppressWarnings("unchecked")
    private void ensureCapacity() {
        if (size == elements.length) {
            E[] newElements = (E[]) new Object[elements.length * 2];
            for (int i = 0; i < size; i++) {
                newElements[i] = elements[i];
            }
            elements = newElements;
        }
    }

    /**
     * Shrinks the array when occupancy drops to 25% or less, down to half the
     * capacity and never below {@link #INITIAL_CAPACITY}.
     *
     * <p>Call it <b>after</b> removing an element ({@code remove(int)}) and at
     * the end of {@code clear()}.</p>
     */
    @SuppressWarnings("unchecked")
    private void shrink() {
        if (elements.length > INITIAL_CAPACITY && size <= elements.length / 4) {
            int newCapacity = Math.max(INITIAL_CAPACITY, elements.length / 2);
            E[] newElements = (E[]) new Object[newCapacity];
            for (int i = 0; i < size; i++) {
                newElements[i] = elements[i];
            }
            elements = newElements;
        }
    }

    /**
     * Returns the canonical representation described by {@link List}: elements
     * from first to last, for example {@code [1, 2, 3]}; an empty list is
     * represented as {@code []}.
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            result.append(elements[i]);
            if (i < size - 1) {
                result.append(", ");
            }
        }
        return result.append("]").toString();
    }
}
