public class LinkedList {
    private Node head;

    public LinkedList() {
        head = null;
    }

    public boolean insert(int data) {
        Node newNode = new Node(data);
        if(newNode == null) {
            return false;
        }

        //Check if the list is empty, if the list is empty then the newnode will become the first node
        if(head == null) {
            head = newNode;
            return true;
        }


        //Locate the last node
        //Create a copy of head i.e. last. Do not use head to locate the last node
        Node last = head;
        while(last.getNext() != null) {
            last = last.getNext();
        }

        //Link newNode to the last node
        last.setNext(newNode);

        return true;
    }

    public void display() {
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.getData() + " ");
            temp = temp.getNext();
        }
        System.out.println();
    }

    public boolean insertFirst(int data) {

        Node newNode = new Node(data);
        if(newNode == null) {
            return false;
        }

        newNode.setNext(head);
        head = newNode;

        return true;
    }

    //Write a function to display the linked list in reverse order
    public void displayRev() {
        //Write code here
    }

    //Write a recursive function to display the linked list in reverse order
    public void displayReverse() {
    }

    //insert data at position
    public boolean insert(int data, int position) {
        //Write code here
        return true;
    }
}
