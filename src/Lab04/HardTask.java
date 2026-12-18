package Lab04;

import java.util.Arrays;
import java.util.List;

public class HardTask {
    public static void main(String[] args) throws InterruptedException {
        showList(new MyArrayList<>());
        showList(new MyLinkedList<>());
        showSet();
        showCache();
    }

    private static void showList(MyList<Number> list) {
        System.out.println(list.getClass().getSimpleName());
        list.add(20);
        list.add(0, 10);
        List<Integer> numbers = List.of(50, 60);
        list.addAll(numbers);
        list.addAll(2, new Number[]{30, 40});
        System.out.println("Після додавання: " + Arrays.toString(list.toArray()));
        System.out.println("Індекс числа 40: " + list.indexOf(40));
        list.set(1, 25.5);
        System.out.println("Нове значення за індексом 1: " + list.get(1));
        System.out.println("Видалено: " + list.remove(0));
        System.out.println("Розмір: " + list.size());
        System.out.println(Arrays.toString(list.toArray()));
    }

    private static void showSet() {
        MyLinkedHashSet<String> set = new MyLinkedHashSet<>();
        set.add("Львів");
        set.add("Київ");
        set.add("Одеса");
        set.add("Київ");
        System.out.println("\nMyLinkedHashSet: " + Arrays.toString(set.toArray()));
        set.remove("Київ");
        System.out.println("Після видалення: " + Arrays.toString(set.toArray()));
    }

    private static void showCache() throws InterruptedException {
        Cache<Integer, String> cache = new Cache<>(2, 1000);
        cache.put(1, "А");
        cache.put(2, "Б");
        cache.put(3, "В");
        System.out.println("\nЕлемент 1: " + cache.get(1));
        System.out.println("Елемент 3: " + cache.get(3));
        Thread.sleep(1100);
        System.out.println("Довжина Cache через 1100 мс: " + cache.size());
    }
}
