class node {
    int data ;
    node next ;
    node (int n){
        this.data = n;
        this.next = null;
    }

}


public class createnode {
    public static void main (String[] args) {
        node head =new node (10);
        head.next =new node (20);
        head.next.next=new node (30);
        head.next.next.next=new node (40);
        head.next.next.next.next=new node (50);

        System.out.println(head.data);
        //transversal
        node temp = head ;
        while (temp != null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

}

