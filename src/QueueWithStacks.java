import java.util.Stack;

class QueueWithStacks<T> {
    Stack<T> in = new Stack<>(), out = new Stack<>();

    public void enqueue(T item) { in.push(item); }

    public T dequeue() {
        if (out.isEmpty()) while (!in.isEmpty()) out.push(in.pop());
        return out.pop();
    }

    public T peek() {
        if (out.isEmpty()) while (!in.isEmpty()) out.push(in.pop());
        return out.peek();
    }

    public static void main(String[] args) {
        QueueWithStacks<Integer> q = new QueueWithStacks<>();
        q.enqueue(1); q.enqueue(2); q.enqueue(3);
        System.out.println(q.dequeue()); // 1
        System.out.println(q.peek());    // 2
        System.out.println(q.dequeue()); // 2
    }
}