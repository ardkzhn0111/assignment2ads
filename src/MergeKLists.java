import java.util.PriorityQueue;
class MergeKLists {
    static class Node {
        int val;
        Node next;
        Node(int val) { this.val = val; }
    }

    public static Node merge(Node[] lists) {
        PriorityQueue<Node> heap = new PriorityQueue<>((a, b) -> a.val - b.val);
        for (Node head : lists) if (head != null) heap.offer(head);

        Node dummy = new Node(0), tail = dummy;
        while (!heap.isEmpty()) {
            tail.next = heap.poll();
            tail = tail.next;
            if (tail.next != null) heap.offer(tail.next);
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        Node l1 = new Node(1); l1.next = new Node(4); l1.next.next = new Node(7);
        Node l2 = new Node(2); l2.next = new Node(5); l2.next.next = new Node(8);
        Node l3 = new Node(3); l3.next = new Node(6); l3.next.next = new Node(9);

        Node result = merge(new Node[]{l1, l2, l3});
        while (result != null) {
            System.out.print(result.val + " "); // 1 2 3 4 5 6 7 8 9
            result = result.next;
        }
    }
}