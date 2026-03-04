package datastruct;

import junit.framework.TestCase;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertThrows;

public class MyUnsortedListTest extends TestCase {
    // SIZE RELATED
    public void testIsEmpty() {
        // create lists of various sizes
        final UnsortedList<Integer> emptyList = MyUnsortedList.of();
        final UnsortedList<Integer> list = MyUnsortedList.of(1, 2, 3);

        assertTrue(emptyList.isEmpty());
        assertFalse(list.isEmpty());
    }

    public void testSize() {
        // create lists of various sizes
        final UnsortedList<Integer> emptyList = MyUnsortedList.of();
        final UnsortedList<Integer> list = MyUnsortedList.of(1, 2, 3);

        // asset initial sizes, updated sizes are tested in their own cases
        assertEquals(0, emptyList.size());
        assertEquals(3, list.size());
    }

    public void testSizeAfterElemsAdded() {
        // create an empty list
        final UnsortedList<Integer> list = MyUnsortedList.of();

        // test append
        for (int i = 0; i < 10; i++){
            list.append(i);
            assertEquals(i + 1, list.size());
        }

        // test prepend
        for (int i = 10; i < 20; i++) {
            list.prepend(i);
            assertEquals(i + 1, list.size());
        }
    }

    public void testSizeAfterElemsRemoved() {
        // create a full list
        final List<Integer> ints = IntStream.range(0, 20).boxed().toList();
        final UnsortedList<Integer> list = MyUnsortedList.of(ints);

        // test append
        for (int i = 20; i > 10; i--) {
            list.pop();
            assertEquals(i - 1, list.size());
        }

        // test prepend
        for (int i = 10; i > 0; i--) {
            list.popLast();
            assertEquals(i - 1, list.size());
        }
    }


    // ELEMENT MODIFICAITON RELATED
    public void testPrepend() {
        // create multiple lists
        final UnsortedList<Integer> list = MyUnsortedList.of();
        final UnsortedList<Integer> expectedList = MyUnsortedList.of(3);
        final UnsortedList<Integer> expectedList1 = MyUnsortedList.of(2, 3);
        final UnsortedList<Integer> expectedList2 = MyUnsortedList.of(1, 2, 3);

        // test
        list.prepend(3);
        assertEquals(expectedList, list);
        assertEquals(1, list.size());

        list.prepend(2);
        assertEquals(expectedList1, list);
        assertEquals(2, list.size());

        list.prepend(1);
        assertEquals(expectedList2, list);
        assertEquals(3, list.size());
    }

    public void testAppend() {
        // create multiple lists
        final UnsortedList<Integer> list = MyUnsortedList.of();
        final UnsortedList<Integer> expectedList = MyUnsortedList.of(1);
        final UnsortedList<Integer> expectedList1 = MyUnsortedList.of(1, 2);
        final UnsortedList<Integer> expectedList2 = MyUnsortedList.of(1, 2, 3);

        // test
        list.append(1);
        assertEquals(expectedList, list);
        assertEquals(1, list.size());

        list.append(2);
        assertEquals(expectedList1, list);
        assertEquals(2, list.size());

        list.append(3);
        assertEquals(expectedList2, list);
        assertEquals(3, list.size());
    }

    public void testInsert() {
        // create two lists
        final UnsortedList<Integer> list = MyUnsortedList.of();
        final UnsortedList<Integer> expected = MyUnsortedList.of(0, 0, 2, 1, 4, 2, 6, 3, 8, 4, 10, 5, 12, 6, 14, 7, 16, 8, 18, 9, 20);

        // can't insert at invalid positions
        assertThrows(IndexOutOfBoundsException.class, () -> list.insert(0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.insert(0, 1));

        // insert some elements in an ordered fashion
        for (int i = 0; i < 10; i++) {
            list.insert(i, i);
            assertEquals(i + 1, list.size());
        }

        // some in between other elements
        IntStream.iterate(0, (i) -> i + 2).limit(11).forEachOrdered(i -> {
            list.insert(i, i);
        });

        // assert that the size are correct
        assertEquals(expected, list);

    }

    public void testPop() {
        // create the base list
        final UnsortedList<Integer> list = MyUnsortedList.of(1, 2, 3);

        // test
        int popped = list.pop();
        assertEquals(1, popped);
        assertEquals(2, list.size());

        popped = list.pop();
        assertEquals(2, popped);
        assertEquals(1, list.size());

        popped = list.pop();
        assertEquals(3, popped);
        assertEquals(0, list.size());

        // pop when the list is empty throws an error
        assertThrows(EmptyListException.class, list::pop);
    }

    public void testPopLast() {
        final UnsortedList<Integer> list = MyUnsortedList.of(1, 2, 3);

        // test
        int popped = list.popLast();
        assertEquals(3, popped);
        assertEquals(2, list.size());

        popped = list.popLast();
        assertEquals(2, popped);
        assertEquals(1, list.size());

        popped = list.popLast();
        assertEquals(1, popped);
        assertEquals(0, list.size());

        // popLast when the list is empty throws an error
        assertThrows(EmptyListException.class, list::popLast);
    }

    public void testRemove() {
        // create two lists
        final UnsortedList<Integer> list = MyUnsortedList.of(1, 2, 3);

        // test the throws
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(Integer.MAX_VALUE));

        // test the removal
        int removed = list.remove(1);
        assertEquals(2, removed);
        assertEquals(2, list.size());

        removed = list.remove(1);
        assertEquals(3, removed);
        assertEquals(1, list.size());

        removed = list.remove(0);
        assertEquals(1, removed);
        assertEquals(0, list.size());
    }

    // VALUE RELATED
    public void testTestEquals() {
        // create multiple lists
        final UnsortedList<Integer> emptyList = MyUnsortedList.of();
        final UnsortedList<Integer> emptyList1 = MyUnsortedList.of();
        final UnsortedList<Integer> list = MyUnsortedList.of(1);
        final UnsortedList<Integer> list1 = MyUnsortedList.of(1, 2);
        final UnsortedList<Integer> list2 = MyUnsortedList.of(1, 2);
        final UnsortedList<Integer> list3 = MyUnsortedList.of(3, 4);
        final UnsortedList<Integer> nullList = MyUnsortedList.of(0, null);

        // test the equalities
        assertEquals(emptyList, emptyList1);
        assertNotEquals(emptyList, list);
        assertNotEquals(list, list1);
        assertEquals(list1, list2);
        assertNotEquals(list1, list3);
        assertFalse(list.equals("list"));

        // these tests different lines
        assertNotEquals(nullList, list1);   // tests another line
    }

    public void testTestToString() {
        // define the expected outputes
        final String expectedEmpty = "MyUnsortedList { size = 0, [] }";
        final String expectedList = "MyUnsortedList { size = 1, [1] }";
        final String expectedList1 = "MyUnsortedList { size = 3, [1, 2, 3] }";

        // create multiple lists
        final UnsortedList<Integer> emptyList = MyUnsortedList.of();
        final UnsortedList<Integer> list = MyUnsortedList.of(1);
        final UnsortedList<Integer> list1 = MyUnsortedList.of(1, 2, 3);

        // test
        assertEquals(expectedEmpty, emptyList.toString());
        assertEquals(expectedList, list.toString());
        assertEquals(expectedList1, list1.toString());

    }
}