package pt.estsetubal.atad.lab9;

import java.util.NoSuchElementException;

/**
 * Circular array-based {@link Deque} implementation.
 *
 * <p>The representation keeps the elements in logical order inside the array:
 * the first element is at index {@code front} and the element at logical
 * position {@code i} is at index {@code (front + i) % elements.length}. The
 * number of elements is {@code size}.</p>
 *
 * <p>Representation invariant: {@code 0 <= size <= elements.length},
 * {@code 0 <= front < elements.length}, and exactly the {@code size} elements
 * starting at {@code front} are non-{@code null}.</p>
 *
 * <p>The {@code toString()}, {@code ensureCapacity()} and {@code shrink()}
 * methods are already implemented: read them and compare with the index formula
 * above. The resize helpers copy the elements in logical order and reset
 * {@code front} to 0 (<em>unwrap</em>).</p>
 *
 * @param <E> the type of elements stored in the deque
 */
public class DequeCircularArray<E> implements Deque<E> {

    private static final int INITIAL_CAPACITY = 100;

    private E[] elements;
    private int front;
    private int size;

    @SuppressWarnings("unchecked")
    public DequeCircularArray() {
        elements = (E[]) new Object[INITIAL_CAPACITY];
        front = 0;
        size = 0;
    }

    /**
     * Inserts an element at the front of the deque.
     *
     * <p>Cost: O(1) amortized.</p>
     *
     * @param element the element to insert
     * @throws IllegalArgumentException if {@code element} is {@code null}
     */
    @Override
    public void addFirst(E element) {
        throw new UnsupportedOperationException("TODO: implement addFirst");
    }

    /**
     * Inserts an element at the rear of the deque.
     *
     * <p>Cost: O(1) amortized.</p>
     *
     * @param element the element to insert
     * @throws IllegalArgumentException if {@code element} is {@code null}
     */
    @Override
    public void addLast(E element) {
        throw new UnsupportedOperationException("TODO: implement addLast");
    }

    /**
     * Removes and returns the element at the front of the deque.
     *
     * <p>Cost: O(1).</p>
     *
     * @return the element at the front of the deque
     * @throws NoSuchElementException if the deque is empty
     */
    @Override
    public E removeFirst() {
        throw new UnsupportedOperationException("TODO: implement removeFirst");
    }

    /**
     * Removes and returns the element at the rear of the deque.
     *
     * <p>Cost: O(1).</p>
     *
     * @return the element at the rear of the deque
     * @throws NoSuchElementException if the deque is empty
     */
    @Override
    public E removeLast() {
        throw new UnsupportedOperationException("TODO: implement removeLast");
    }

    /**
     * Returns the element at the front of the deque, without removing it.
     *
     * <p>Cost: O(1).</p>
     *
     * @return the element at the front of the deque
     * @throws NoSuchElementException if the deque is empty
     */
    @Override
    public E peekFirst() {
        throw new UnsupportedOperationException("TODO: implement peekFirst");
    }

    /**
     * Returns the element at the rear of the deque, without removing it.
     *
     * <p>Cost: O(1).</p>
     *
     * @return the element at the rear of the deque
     * @throws NoSuchElementException if the deque is empty
     */
    @Override
    public E peekLast() {
        throw new UnsupportedOperationException("TODO: implement peekLast");
    }

    /**
     * Returns the number of elements in the deque.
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
     * Checks whether the deque is empty.
     *
     * <p>Cost: O(1).</p>
     *
     * @return true if the deque is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("TODO: implement isEmpty");
    }

    /**
     * Removes all elements from the deque.
     *
     * <p>Cost: O(n).</p>
     */
    @Override
    public void clear() {
        throw new UnsupportedOperationException("TODO: implement clear");
    }

    /**
     * Grows the array when it is full: doubles the capacity, copies the
     * {@code size} elements <b>in logical order</b> (starting at {@code front})
     * to the beginning of the new array, and resets {@code front} to 0.
     *
     * <p>Call it <b>before</b> writing a new element, in {@code addFirst} and
     * {@code addLast}.</p>
     */
    @SuppressWarnings("unchecked")
    private void ensureCapacity() {
        if (size == elements.length) {
            E[] newElements = (E[]) new Object[elements.length * 2];
            for (int i = 0; i < size; i++) {
                newElements[i] = elements[(front + i) % elements.length];
            }
            elements = newElements;
            front = 0;
        }
    }

    /**
     * Shrinks the array when occupancy drops to 25% or less, down to half the
     * capacity and never below {@link #INITIAL_CAPACITY}. The elements stay in
     * logical order and {@code front} is reset to 0.
     *
     * <p>Call it <b>after</b> removing an element ({@code removeFirst},
     * {@code removeLast}) and at the end of {@code clear()}.</p>
     */
    @SuppressWarnings("unchecked")
    private void shrink() {
        if (elements.length > INITIAL_CAPACITY && size <= elements.length / 4) {
            int newCapacity = Math.max(INITIAL_CAPACITY, elements.length / 2);
            E[] newElements = (E[]) new Object[newCapacity];
            for (int i = 0; i < size; i++) {
                newElements[i] = elements[(front + i) % elements.length];
            }
            elements = newElements;
            front = 0;
        }
    }

    /**
     * Returns the canonical representation described by {@link Deque}: elements
     * from front to rear, for example {@code [1, 2, 3]}; an empty deque is
     * represented as {@code []}.
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            result.append(elements[(front + i) % elements.length]);
            if (i < size - 1) {
                result.append(", ");
            }
        }
        return result.append("]").toString();
    }
}
