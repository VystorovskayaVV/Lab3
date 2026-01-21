public class Queue<T> {
    // Класс узла очереди
    private static class Node<T> {
        T data;
        Node<T> next;

        public Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    // Первый и последний элементы очереди
    private Node<T> front;
    private Node<T> back;

    // Добавление элемента в конец очереди
    public void enqueue(T element) {
        Node<T> newNode = new Node<>(element);
        if (back == null) {
            front = newNode;
        } else {
            back.next = newNode;
        }
        back = newNode;
    }

    // Удаление элемента из начала очереди
    public T dequeue() {
        if (front == null) {
            throw new IllegalStateException("Очередь пуста.");
        }
        T dequeuedItem = front.data;
        front = front.next;
        if (front == null) {
            back = null;
        }
        return dequeuedItem;
    }

    // Проверка пустоты очереди
    public boolean isEmpty() {
        return front == null;
    }

    // Преобразование очереди в строку
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        Node<T> current = front;
        while (current != null) {
            result.append(current.data).append(" ");
            current = current.next;
        }
        return result.toString().trim();
    }

    // Точка входа
    public static void main(String[] args) {
        Queue<Integer> queue = new Queue<>();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Очередь: " + queue); // Вывод: 10 20 30
        System.out.println("Вытащили элемент: " + queue.dequeue()); // Вывод: 10
        System.out.println("Очередь после вытаскивания: " + queue); // Вывод: 20 30
    }
}