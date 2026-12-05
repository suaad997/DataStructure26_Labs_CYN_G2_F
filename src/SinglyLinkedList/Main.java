package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<String> slist=new SinglyLinkedList<String>();
        slist.addFirst("Rafa");
        slist.addFirst("Raghd");
        slist.addFirst("Saja");
        slist.addFirst("Nebras");
        System.out.println(slist.getFirst());
        System.out.println(slist.getLast());
    }
}
