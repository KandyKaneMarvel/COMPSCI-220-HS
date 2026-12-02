package DataStructures;

import java.util.Iterator;

public class CircularDeque<T extends Comparable<T>> extends CircularQueue<T> {
    public CircularDeque() {
        super();
    }

    public void enqueueFront(T element) {
        if (size == capacity) {
            super.resize(size*2);
        }
        front = (front - 1 + capacity) % capacity;
        queue[front] = element;
        size++;
    }

    public void enqueueRear(T element) {
        super.enqueue(element);
    }

    public T dequeueFront() {
        return super.dequeue();
    }

    public T dequeueRear() {
        rear = (rear - 1 + capacity) % capacity;
        T element = queue[rear];
        size--;
        if (size == capacity / 4) {
            resize(capacity / 2);
        }
        return element;
    }

    public T peekFront() {
        return super.peek();
    }

    public T peekRear() {
        return queue[rear];
    }

    public Iterator<T> iterator() {
        return new Iterator<>() {
            public boolean hasNext() {
                return peek() != null;
            }

            public T next() {
                return dequeue();
            }
        };
    }
}
