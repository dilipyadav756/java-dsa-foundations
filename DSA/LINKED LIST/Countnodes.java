import java.util.Scanner;

class Nodes {
    int data;
    Nodes next;

    Nodes(int d) {
        this.data = d;
        this.next = null;
    }

    static int COuntnodes(Nodes head) {
        int count = 0;
        Nodes temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        return count;
    }
}

public class Countnodes {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Nodes head = new Nodes(sc.nextInt());
        Nodes temp = head;

        for (int i = 1; i < n; i++) {
            temp.next = new Nodes(sc.nextInt());
            temp = temp.next;
        }

        System.out.println(Nodes.COuntnodes(head));

        sc.close();
    }
}