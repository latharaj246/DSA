package linkedList;


public class Main {
    public static void main(String[] args) {

        LinkedList myLinkedList = new LinkedList(0);
        myLinkedList.append(1);
        myLinkedList.append(2);
        myLinkedList.append(3);
        myLinkedList.append(4);
// printing the list

//        myLinkedList.getHead();
//        myLinkedList.getTail();
//        myLinkedList.getLength();

// printing the list
//        myLinkedList.printlist();

// remove last
//        System.out.println(myLinkedList.removeLast().value + " 2 removed");
//        System.out.println(myLinkedList.removeLast().value + " 1 removed");
//        System.out.println(myLinkedList.removeLast() + " 0 removed");

        //prepend
//        myLinkedList.prepend(5);
// removefirst
//        System.out.println(myLinkedList.removefirst().value);
//        System.out.println(myLinkedList.removefirst().value);
//        System.out.println(myLinkedList.removefirst());


        System.out.print(myLinkedList.get(2).value + " index value ");
//        myLinkedList.printlist();

    }

}
