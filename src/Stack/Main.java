package Stack;

public class Main {
    public static void main(String[] args) {
      //  LinkedStack<Integer> lstack =new LinkedStack<Integer>();
        ArrayStack<Integer> lstack =new ArrayStack<Integer>();
        lstack.push(1);
        lstack.push(2);
        lstack.push(3);
        lstack.push(4);      //
        lstack.pop();
        lstack.pop();
        System.out.println("the peak is:"+lstack.peak());
        lstack.display();

    }
}
