package SingleLinkedList;
/*Concept
Head → pointer to the first node in the list.

Insertion at head means:

Create a new node.

Point its next to the current head.

Update head to this new node.

👉 The new node becomes the first element.*/

//insertion at head: create → link → update head.

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    Node head;

    // Insert at head
    public void insertAtHead(int data) {
        Node newNode = new Node(data);
        newNode.next = head; // Step 2: link new node to old head
        head = newNode;      // Step 3: update head
    }

    

    // Delete head
    public void deleteHead() {
        if (head == null) {
            System.out.println("List is empty, nothing to delete.");
            return;
        }
        head = head.next; // move head forward
    }
    // Find length of linked list
    public int getLength() {
        int count = 0;
        Node temp = head;
        while (temp != null) {
            count++;          // count each node
            temp = temp.next; // move to next node
        }
        return count;
    }
 // Search for a value
    public boolean search(int key) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == key) {
                return true; // found
            }
            temp = temp.next;
        }
        return false; // not found
    }
 // Display list
    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.insertAtHead(30);
        list.insertAtHead(20);
        list.insertAtHead(10);
        System.out.println("Before deletion:");
        list.display(); // Output: 10 -> 20 -> 30 -> null
        list.deleteHead();

        System.out.println("After deletion:");
        list.display(); // 20 -> 30 -> null
    }
}

/*Dry Run (Narration Style)
Insert 10, then 20, then 30 at head:

Start: empty list → head = null.

Insert 30: new node → head points to 30.

Insert 20: new node → 20.next = 30, head = 20.

Insert 10: new node → 10.next = 20, head = 10.

👉 Final list = 10 → 20 → 30 → null.*/