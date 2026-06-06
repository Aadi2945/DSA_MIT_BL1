public class LL1 {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node addAtHead(Node head, int value) {
        Node newNode = new Node(value);
        newNode.next = head;
        return newNode;
    }

    static Node addAtTail(Node head, int value) {
        Node newNode = new Node(value);
        if (head == null) {
            return newNode;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        return head;
    }

    static Node addAtPos(Node head, int value, int pos) {

        if (pos == 1) {
            return addAtHead(head, value);
        }
        Node newNode = new Node(value);
        Node temp = head;
        for (int i = 0; i < pos - 2 && temp != null; i++) {
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Invalid Position");
            return head;
        }
        newNode.next = temp.next;
        temp.next = newNode;
        return head;
    }

    static Node deleteAtHead(Node head) {
        if (head == null) {
            return null;
        }
        return head.next;
    }

    static Node deleteAtTail(Node head) {
        if (head == null || head.next == null) {
            return null;
        }
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
        return head;
    }

    static void display(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    static Node findMiddle(Node head) {
        if (head == null) {
            return null;
        }
        Node turtle = head;
        Node rabbit = head;
        while (rabbit.next.next != null && rabbit.next.next != null) {
            turtle = turtle.next;
            rabbit = rabbit.next.next;
        }
        return turtle;
    }

    static boolean detectCycle(Node head) {
        Node turtle = head;
        Node rabbit = head;

        while (turtle != null && turtle.next != null &&
                rabbit != null) {

            turtle = turtle.next.next; // fast
            rabbit = rabbit.next;      // slow

            if (turtle == rabbit) {
                return true;
            }
        }

        return false;
    }
// in loop
//    public static void main(String[] args) {
//        Node head1 = new Node(10);
//        head1.next = new Node(20);
//        head1.next.next = new Node(30);
//        head1.next.next.next = new Node(40);
//        head1.next.next.next.next = head1.next;
//        System.out.println(detectCycle(head1));

  // to print the starting node in the cycle
  static Node findCycleStart(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                slow = head;

                while (slow != fast) {
                    slow = slow.next;
                    fast = fast.next;
                }

                return slow;
            }
        }

        return null;
    }
    public static void main(String[] args) {
        Node head1 = new Node(10);
        head1.next = new Node(20);
        head1.next.next = new Node(30);
        head1.next.next.next = new Node(40);
        head1.next.next.next.next = head1.next;
        Node start = findCycleStart(head1);

        if (start != null) {
            System.out.println("Cycle starts at: " + start.data);
        } else {
            System.out.println("No cycle");
        }
    }

}
    // to print
//        Node head = null;
//        head = addAtHead(head, 20);
//        head = addAtHead(head, 10);
//        head = addAtTail(head, 30);
//        head = addAtTail(head, 40);
//        head = addAtTail(head, 50);
//
//        System.out.println("Original List:");
//        display(head);
//        head = addAtPos(head, 25, 3);
//
//        System.out.println("After Insertion at Position 3:");
//        display(head);
//        head = deleteAtHead(head);
//
//        System.out.println("After Delete Head:");
//        display(head);
//        head = deleteAtTail(head);
//
//        System.out.println("After Delete Tail:");
//        display(head);
//
//        System.out.println("find the middle");
//       display(head);
//
//        boolean result = detectCycle(head);
//        System.out.println("Cycle Present: " + result);
  //  }
//}
