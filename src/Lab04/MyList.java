package Lab04;

import java.util.Collection;

public interface MyList<E> {
    void add(E element);
    void add(int index, E element);
    void addAll(E[] elements);
    void addAll(int index, E[] elements);

    default void addAll(Collection<? extends E> elements) {
        for (E element : elements) {
            add(element);
        }
    }

    E get(int index);
    E remove(int index);
    void set(int index, E element);
    int indexOf(E element);
    int size();
    Object[] toArray();
}
