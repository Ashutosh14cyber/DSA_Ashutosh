package SingleLinkedList;

public class IntroToSingleLinkedList {

}
/*What is a Singly Linked List?
A singly linked list is a linear data structure where elements (called nodes) are connected using pointers.
Each node has two parts:

Data → stores the actual value.

Next → a reference (pointer) to the next node in the list.

👉 Unlike arrays, linked lists don’t store elements in contiguous memory. They are connected through links.*/

/*Structure of a Node
 * 
 * class Node {
    int data;      // value
    Node next;     // pointer to next node ..its a  memory address

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
*/
 /*In python :
  * 
  
  * class Node:
    def __init__(self, data): //constructor
        self.data = data   # value
        self.next = None   # pointer to next node
*/

/*How It Works::
 *Head → [data|next] → [data|next] → [data|next] → null
 Head points to the first node.

Each node points to the next.

The last node’s next is null (end of list).*/


 /*Basic Operations::
Insert at end

Create a new node.

Traverse to the last node.

Link last node’s next to new node.

Delete a node

Find the node before the one to delete.

Change its next to skip the deleted node.

Traverse/Display

Start from head.

Follow next pointers until null.*/

/*KEY POINTS::
 * Dynamic size (unlike arrays).
Efficient insertion/deletion (no shifting like arrays).

Slower access (need to traverse nodes one by one).*/