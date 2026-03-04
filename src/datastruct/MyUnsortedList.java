package datastruct;

import java.util.Arrays;
import java.util.Objects;

public class MyUnsortedList<E> implements UnsortedList<E> {

    private static class Link<E> {
        final E element;
        Link<E> next;
        Link<E> prev;

        private Link(E element) {
            this.element = element;
        }
    }

    private Link<E> head;
    private Link<E> tail;
    private int size;

    private MyUnsortedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    @SafeVarargs
    public static <E> MyUnsortedList<E> of(E... elements) {
        return of(Arrays.asList(elements));
    }

    public static <E> MyUnsortedList<E> of(Iterable<E> elements) {
        MyUnsortedList<E> list = new MyUnsortedList<>();
        for (E element : elements) {
            list.append(element);
        }
        return list;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void prepend(E element) {
        Link<E> newHead = new Link<>(element);
        if (isEmpty()) {
            head = tail = newHead;
        } else {
            newHead.next = head;
            head.prev = newHead;
            head = newHead;
        }
        size++;
    }

    @Override
    public void append(E element) {
        Link<E> newTail = new Link<>(element);
        if (isEmpty()) {
            head = tail = newTail;
        } else {
            newTail.prev = tail;
            tail.next = newTail;
            tail = newTail;
        }
        size++;
    }

    @Override
    public void insert(E elem, int pos) throws IndexOutOfBoundsException {
        if (pos < 0 || pos > size) throw new IndexOutOfBoundsException();

        if (pos == 0) {
            prepend(elem);
        } else if (pos == size) {
            append(elem);
        } else {
            Link<E> current = getNodeAt(pos);
            Link<E> newNode = new Link<>(elem);
            
            newNode.prev = current.prev;
            newNode.next = current;
            current.prev.next = newNode;
            current.prev = newNode;
            size++;
        }
    }

    @Override
    public E pop() {
        if (isEmpty()) throw new EmptyListException();
        
        E element = head.element;
        head = head.next;
        size--;

        if (head != null) {
            head.prev = null;
        } else {
            tail = null;
        }
        return element;
    }

    @Override
    public E popLast() {
        if (isEmpty()) throw new EmptyListException();

        E element = tail.element;
        tail = tail.prev;
        size--;

        if (tail != null) {
            tail.next = null;
        } else {
            head = null;
        }
        return element;
    }

    @Override
    public E remove(int pos) throws IndexOutOfBoundsException {
        if (pos < 0 || pos >= size) throw new IndexOutOfBoundsException();
        if (pos == 0) return pop();
        if (pos == size - 1) return popLast();

        Link<E> current = getNodeAt(pos);
        current.prev.next = current.next;
        current.next.prev = current.prev;
        size--;

        return current.element;
    }

    /**
     * Helper to navigate from the closest end of the list.
     */
    private Link<E> getNodeAt(int pos) {
        Link<E> current;
        if (pos < size / 2) {
            current = head;
            for (int i = 0; i < pos; i++) current = current.next;
        } else {
            current = tail;
            for (int i = size - 1; i > pos; i--) current = current.prev;
        }
        return current;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof MyUnsortedList)) return false;

        MyUnsortedList<?> that = (MyUnsortedList<?>) obj;
        if (this.size != that.size) return false;

        Link<E> thisLink = this.head;
        Link<?> thatLink = that.head;

        while (thisLink != null) {
            // Using Objects.equals to safely handle null elements
            if (!Objects.equals(thisLink.element, thatLink.element)) {
                return false;
            }
            thisLink = thisLink.next;
            thatLink = thatLink.next;
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("MyUnsortedList { size = ");
        builder.append(size).append(", [");

        Link<E> current = head;
        while (current != null) {
            builder.append(current.element);
            current = current.next;
            if (current != null) {
                builder.append(", ");
            }
        }
        return builder.append("] }").toString();
    }
}