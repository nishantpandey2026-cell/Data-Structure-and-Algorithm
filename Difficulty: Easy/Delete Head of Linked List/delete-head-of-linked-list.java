/* Structure of Linked List Node
class Node
{
    int data;
    Node next;

    Node(int data)
    {
        this.data = data;
        this.next = next;
    }
} */

class Solution {
    public Node deleteHead(Node head) {
        // code here
        Node temp=head;
        if(head.next==null){
            return null;
        }
        temp=temp.next;
        return temp;
    }
}