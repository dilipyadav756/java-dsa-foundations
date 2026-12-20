class Node {
    int data;
    Node next;
    Node (int d ){
        this .data = d;
        this.next = null;
    }
    static Node  transverse(Node head){
      Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
return  temp;

    }
//    static Node print(node head ){
//
//    }
}

public class Traversal {
    public static void main (String [] args) {
        Node temp = new Node(8);
        temp.next = new Node(1);
        temp.next.next = new Node(2);
        temp.next.next.next = new Node(3);
        temp.next.next.next.next = new Node(4);
        temp.next.next.next.next.next = new Node(5);
        temp.next.next.next.next.next.next = new Node(6);
        temp.next.next.next.next.next.next.next = new Node(7);
        temp.next.next.next.next.next.next.next.next = new Node(8);
        Node .transverse(temp);
    }

}
