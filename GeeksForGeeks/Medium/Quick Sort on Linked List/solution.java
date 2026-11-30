class Solution {
    public static Node quickSort(Node head) {
        if (head == null || head.next == null) {
            return head;
        }

        Node tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }

        return quickSort(head, tail);
    }

    private static Node quickSort(Node head, Node tail) {
        if (head == null || head == tail) {
            return head;
        }

        int pivot = tail.data;
        Node lessDummy = new Node(0);
        Node equalDummy = new Node(0);
        Node greaterDummy = new Node(0);

        Node lessTail = lessDummy;
        Node equalTail = equalDummy;
        Node greaterTail = greaterDummy;

        Node current = head;
        while (current != null) {
            Node next = current.next;
            current.next = null;

            if (current.data < pivot) {
                lessTail.next = current;
                lessTail = current;
            } else if (current.data > pivot) {
                greaterTail.next = current;
                greaterTail = current;
            } else {
                equalTail.next = current;
                equalTail = current;
            }

            current = next;
        }

        Node lessHead = lessDummy.next;
        Node greaterHead = greaterDummy.next;

        if (lessHead != null) {
            lessHead = quickSort(lessHead, lessTail);
        }
        if (greaterHead != null) {
            greaterHead = quickSort(greaterHead, greaterTail);
        }

        Node resultHead;
        Node resultTail;

        if (lessHead != null) {
            resultHead = lessHead;
            resultTail = lessHead;
            while (resultTail.next != null) {
                resultTail = resultTail.next;
            }
            resultTail.next = equalDummy.next;
        } else {
            resultHead = equalDummy.next;
        }

        resultTail = equalTail;
        resultTail.next = greaterHead;

        return resultHead;
    }
}
