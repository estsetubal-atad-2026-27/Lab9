package pt.estsetubal.atad.lab9;

import java.util.NoSuchElementException;

/**
 * A double-ended queue: elements can be inserted and removed at both ends.
 *
 * <p>The deque has a <em>front</em> and a <em>rear</em> (the back). Insertions
 * and removals at either end follow the order in which they happen: the deque
 * does not reorder elements. Duplicate elements are allowed.</p>
 *
 * <p>Implementations of this contract do not accept {@code null} elements.
 * The contract does not expose capacity or internal storage.</p>
 *
 * <p><b>String representation:</b> implementations must display the deque
 * from front to rear, for example {@code [1, 2, 3]}. The leftmost element is
 * the front, which is the next element returned by {@link #removeFirst()}, and
 * the rightmost element is the rear. Elements are separated by {@code ", "};
 * an empty deque is represented as {@code []}. This canonical representation
 * is part of the contract; it is intended for visualization and debugging, not
 * for serialization or parsing.</p>
 *
 * <p>This contract is used in the laboratory; it is not part of the library
 * used by the other blocks.</p>
 *
 * @param <E> the type of elements stored in the deque
 */
public interface Deque<E> {

    /**
     * Inserts an element at the front of the deque.
     *
     * @param element the element to insert
     * @throws IllegalArgumentException if {@code element} is {@code null}
     */
    void addFirst(E element);

    /**
     * Inserts an element at the rear of the deque.
     *
     * @param element the element to insert
     * @throws IllegalArgumentException if {@code element} is {@code null}
     */
    void addLast(E element);

    /**
     * Removes and returns the element at the front of the deque.
     *
     * @return the element at the front of the deque
     * @throws NoSuchElementException if the deque is empty
     */
    E removeFirst();

    /**
     * Removes and returns the element at the rear of the deque.
     *
     * @return the element at the rear of the deque
     * @throws NoSuchElementException if the deque is empty
     */
    E removeLast();

    /**
     * Returns the element at the front of the deque, without removing it.
     *
     * @return the element at the front of the deque
     * @throws NoSuchElementException if the deque is empty
     */
    E peekFirst();

    /**
     * Returns the element at the rear of the deque, without removing it.
     *
     * @return the element at the rear of the deque
     * @throws NoSuchElementException if the deque is empty
     */
    E peekLast();

    /**
     * Returns the number of elements in the deque.
     *
     * @return the number of elements
     */
    int size();

    /**
     * Checks whether the deque is empty.
     *
     * @return true if the deque is empty, false otherwise
     */
    boolean isEmpty();

    /**
     * Removes all elements from the deque.
     * After this call, {@link #isEmpty()} returns {@code true}.
     */
    void clear();
}
