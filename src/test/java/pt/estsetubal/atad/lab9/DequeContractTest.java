package pt.estsetubal.atad.lab9;

import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Contract tests for Deque. Each implementation only has to provide
 * {@link #newDeque()}.
 *
 * <p>These tests are the executable specification: do not change them.</p>
 */
abstract class DequeContractTest {

    protected abstract Deque<Integer> newDeque();

    @Test
    void newDequeIsEmpty() {
        Deque<Integer> deque = newDeque();

        assertTrue(deque.isEmpty());
        assertEquals(0, deque.size());
        assertEquals("[]", deque.toString());
    }

    @Test
    void addLastAppendsToTheRear() {
        Deque<Integer> deque = newDeque();

        deque.addLast(1);
        deque.addLast(2);
        deque.addLast(3);

        assertFalse(deque.isEmpty());
        assertEquals(3, deque.size());
        assertEquals(1, deque.peekFirst().intValue());
        assertEquals(3, deque.peekLast().intValue());
        assertEquals(1, deque.removeFirst().intValue());
        assertEquals(2, deque.removeFirst().intValue());
        assertEquals(3, deque.removeFirst().intValue());
        assertTrue(deque.isEmpty());
    }

    @Test
    void addFirstPrependsToTheFront() {
        Deque<Integer> deque = newDeque();

        deque.addFirst(1);
        deque.addFirst(2);
        deque.addFirst(3);

        assertEquals(3, deque.size());
        assertEquals("[3, 2, 1]", deque.toString());
        assertEquals(3, deque.peekFirst().intValue());
        assertEquals(1, deque.peekLast().intValue());
    }

    @Test
    void additionsAtBothEndsKeepLogicalOrder() {
        Deque<Integer> deque = newDeque();

        deque.addLast(2);
        deque.addFirst(1);
        deque.addLast(3);

        assertEquals(3, deque.size());
        assertEquals("[1, 2, 3]", deque.toString());
    }

    @Test
    void removeFirstReturnsTheFrontElement() {
        Deque<Integer> deque = newDeque();
        deque.addLast(1);
        deque.addLast(2);
        deque.addLast(3);

        assertEquals(1, deque.removeFirst().intValue());
        assertEquals(2, deque.size());
        assertEquals(2, deque.removeFirst().intValue());
        assertEquals(3, deque.removeFirst().intValue());
        assertTrue(deque.isEmpty());
    }

    @Test
    void removeLastReturnsTheRearElement() {
        Deque<Integer> deque = newDeque();
        deque.addLast(1);
        deque.addLast(2);
        deque.addLast(3);

        assertEquals(3, deque.removeLast().intValue());
        assertEquals(2, deque.size());
        assertEquals(2, deque.removeLast().intValue());
        assertEquals(1, deque.removeLast().intValue());
        assertTrue(deque.isEmpty());
    }

    @Test
    void removalsAtBothEndsKeepLogicalOrder() {
        Deque<Integer> deque = newDeque();
        deque.addLast(1);
        deque.addLast(2);
        deque.addLast(3);
        deque.addLast(4);

        assertEquals(1, deque.removeFirst().intValue());
        assertEquals(4, deque.removeLast().intValue());
        assertEquals(2, deque.removeFirst().intValue());
        assertEquals(3, deque.removeLast().intValue());

        assertTrue(deque.isEmpty());
        assertEquals("[]", deque.toString());
    }

    @Test
    void peekDoesNotRemoveElements() {
        Deque<Integer> deque = newDeque();
        deque.addLast(1);
        deque.addLast(2);

        assertEquals(1, deque.peekFirst().intValue());
        assertEquals(2, deque.peekLast().intValue());
        assertEquals(2, deque.size());

        assertEquals(1, deque.removeFirst().intValue());
        assertEquals(2, deque.removeLast().intValue());
        assertTrue(deque.isEmpty());
    }

    @Test
    void addingNullThrows() {
        Deque<Integer> deque = newDeque();

        assertThrows(IllegalArgumentException.class, () -> deque.addFirst(null));
        assertThrows(IllegalArgumentException.class, () -> deque.addLast(null));

        assertTrue(deque.isEmpty());
    }

    @Test
    void removingFromEmptyDequeThrows() {
        Deque<Integer> deque = newDeque();

        assertThrows(NoSuchElementException.class, () -> deque.removeFirst());
        assertThrows(NoSuchElementException.class, () -> deque.removeLast());

        deque.addLast(1);
        deque.removeFirst();

        assertThrows(NoSuchElementException.class, () -> deque.removeLast());
    }

    @Test
    void peekingAnEmptyDequeThrows() {
        Deque<Integer> deque = newDeque();

        assertThrows(NoSuchElementException.class, () -> deque.peekFirst());
        assertThrows(NoSuchElementException.class, () -> deque.peekLast());
    }

    @Test
    void handlesManyElements() {
        Deque<Integer> deque = newDeque();
        int numberOfElements = 10_000;

        for (int i = 1; i <= numberOfElements; i++) {
            deque.addLast(i);
        }

        assertEquals(numberOfElements, deque.size());
        for (int i = 1; i <= numberOfElements; i++) {
            assertEquals(i, deque.removeFirst().intValue());
        }

        assertTrue(deque.isEmpty());
    }

    @Test
    void wrapsAroundWithoutGrowing() {
        Deque<Integer> deque = newDeque();

        // Fills 90 of the 100 initial slots, leaves front at index 60 and
        // then fills the remaining 70 slots, crossing the end of the array.
        for (int i = 1; i <= 90; i++) {
            deque.addLast(i);
        }
        for (int i = 0; i < 60; i++) {
            assertEquals(i + 1, deque.removeFirst().intValue());
        }
        for (int i = 1000; i < 1070; i++) {
            deque.addLast(i);
        }

        assertEquals(100, deque.size());
        for (int i = 61; i <= 90; i++) {
            assertEquals(i, deque.removeFirst().intValue());
        }
        for (int i = 1000; i < 1070; i++) {
            assertEquals(i, deque.removeFirst().intValue());
        }

        assertTrue(deque.isEmpty());
    }

    @Test
    void growsKeepingLogicalOrderWhenWrapped() {
        Deque<Integer> deque = newDeque();

        // Moves front to index 40 before forcing several growths.
        for (int i = 1; i <= 50; i++) {
            deque.addLast(i);
        }
        for (int i = 0; i < 40; i++) {
            assertEquals(i + 1, deque.removeFirst().intValue());
        }
        for (int i = 51; i <= 10_000; i++) {
            deque.addLast(i);
        }

        assertEquals(9_960, deque.size());
        for (int i = 41; i <= 10_000; i++) {
            assertEquals(i, deque.removeFirst().intValue());
        }

        assertTrue(deque.isEmpty());
    }

    @Test
    void clearRemovesAllElements() {
        Deque<Integer> deque = newDeque();
        for (int i = 1; i <= 10; i++) {
            deque.addFirst(i);
            deque.addLast(-i);
        }

        deque.clear();

        assertTrue(deque.isEmpty());
        assertEquals(0, deque.size());
        assertEquals("[]", deque.toString());
    }

    @Test
    void clearOnEmptyDequeIsNoOp() {
        Deque<Integer> deque = newDeque();

        deque.clear();

        assertTrue(deque.isEmpty());
        assertEquals(0, deque.size());
    }

    @Test
    void dequeIsReusableAfterClear() {
        Deque<Integer> deque = newDeque();
        for (int i = 1; i <= 250; i++) {
            deque.addLast(i);
        }

        deque.clear();

        deque.addLast(2);
        deque.addFirst(1);
        deque.addLast(3);

        assertEquals(3, deque.size());
        assertEquals("[1, 2, 3]", deque.toString());
    }

    @Test
    void matchesArrayDequeForRandomOperations() {
        Deque<Integer> deque = newDeque();
        java.util.ArrayDeque<Integer> model = new java.util.ArrayDeque<>();
        Random random = new Random(42);
        int nextValue = 1;

        for (int step = 0; step < 5_000; step++) {
            int operation = model.isEmpty() ? random.nextInt(2) : random.nextInt(6);

            switch (operation) {
                case 0 -> {
                    deque.addLast(nextValue);
                    model.addLast(nextValue);
                    nextValue++;
                }
                case 1 -> {
                    deque.addFirst(nextValue);
                    model.addFirst(nextValue);
                    nextValue++;
                }
                case 2 -> assertEquals(model.removeFirst(), deque.removeFirst());
                case 3 -> assertEquals(model.removeLast(), deque.removeLast());
                case 4 -> assertEquals(model.peekFirst(), deque.peekFirst());
                default -> assertEquals(model.peekLast(), deque.peekLast());
            }

            assertEquals(model.size(), deque.size());
            assertEquals(model.isEmpty(), deque.isEmpty());
        }

        while (!model.isEmpty()) {
            assertEquals(model.removeFirst(), deque.removeFirst());
        }

        assertTrue(deque.isEmpty());
    }

    @Test
    void toStringUsesCanonicalRepresentation() {
        Deque<Integer> deque = newDeque();

        assertEquals("[]", deque.toString());

        deque.addLast(1);
        deque.addLast(2);
        deque.addLast(3);
        assertEquals("[1, 2, 3]", deque.toString());

        deque.removeFirst();
        assertEquals("[2, 3]", deque.toString());

        deque.addFirst(1);
        assertEquals("[1, 2, 3]", deque.toString());

        deque.clear();
        assertEquals("[]", deque.toString());
    }

    @Test
    void toStringAfterWrapAround() {
        Deque<Integer> deque = newDeque();
        for (int i = 1; i <= 100; i++) {
            deque.addLast(i);
        }
        for (int i = 0; i < 99; i++) {
            deque.removeFirst();
        }

        deque.addLast(101);
        deque.addLast(102);

        assertEquals("[100, 101, 102]", deque.toString());
    }
}
