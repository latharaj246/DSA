package linkedList;

public class LinkedList {
    private Node head;
    private Node tail;
    private int length;

    public class Node {
        public int value;
        public Node next;

        Node(int value) {
            this.value = value;
        }
    }

    LinkedList(int value) {
        Node newNode = new Node(value);
        head = newNode;
        tail = newNode;
        length = 1;
    }

    public void printlist() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.value);
            temp = temp.next;
        }
    }

    public void getHead() {
        System.out.println("Head: " + head.value);
    }

    public void getTail() {
        System.out.println("Tail: " + tail.value);
    }

    public void getLength() {
        System.out.println("Length: " + length);
    }

    public void append(int value) {
        Node newNode = new Node(value);
        if (length == 0) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        length++;
    }

    public Node removeLast() {

        if (length == 0) return null;
        Node temp = head;
        Node pre = head;

        while (temp.next != null) {
            pre = temp;
            temp = temp.next;
        }
        tail = pre;
        tail.next = null;
        length--;
        if (length == 0) {
            head = null;
            tail = null;
        }
        return temp;
    }

    public void prepend(int value) {
        Node newnode = new Node(value);
        if (length == 0) {
            head = newnode;
            tail = newnode;
        } else {
            newnode.next = head;
            head = newnode;
        }
        length++;
    }

    public Node removefirst() {
        if (length == 0) return null;
        Node temp = head;
        head = head.next;
        temp.next = null;
        length--;
        if (length == 0) {
            tail = null;
        }
        return temp;
    }

    public Node get(int index) {
        if (index < 0 && index >= length) return null;
        Node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }
        return temp;
    }

    public boolean set(int index, int value) {
        Node temp = get(index); // useing get to get the index place
        if (temp != null) { // checing if the index is null
            temp.value = value; // adding the new value
            return true; // return type is boolean
        }
        return false;
    }

    public boolean insert(int index, int value) {
        if (index < 0 || index > length) {  // no node and more than length its null
            return false;
        }
        if (index == 0) { // as its insert if we need before head
            prepend(value); // prepend allread is a function just add the value
            return true;
        }
        if (index == length) { // prepend allread is a function just add the value
            append(value); // as its insert if we need  after tail
            return true;
        }
        Node newnode = new Node(value); // new node
        Node temp = get(index - 1); // if i have to add in between i have to get before index
        newnode.next = temp.next;//  adding newnode next to temp.next as its the index
        temp.next = newnode; // then temp.next is reconnecting to newnode
        length++; //incthe length
        return true;
    }

    public Node remove(int index) {

        if (index < 0 || index >= length) { // if index is lesser or greater the null
            return null;
        }
        if (index == 0) {
            return removefirst(); // if this conditing we alredy have a function
        }
        if (index == length - 1) {
            return removeLast();// if this conditing we alredy have a function
        }

        Node temp = get(index); // if u need to add inbetween get the index
        Node pre = get(index - 1);  // get the pre index and index  with 2 var
        Node temo = pre.next;

        pre.next = temo.next;   // attaching the pre index to next var index,next
        temp.next = null; // and var index = null
        length--;
        return temp;
    }

    public void reverse() {

        Node temp = head;
        head = tail;
        tail = temp;

        Node after = temp.next;
        Node before = null;

        for (int i = 0; i < length; i++) {
            after = temp.next;
            temp.next = before;
            before = temp;
            temp = after;
        }
    }

}



