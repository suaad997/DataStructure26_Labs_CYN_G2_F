package Stack;

import java.lang.ref.PhantomReference;

public class ArrayStack<E>  implements Stack<E> {
    private E []arr;
    private static final int CAPICITY=100;
    private int t=-1;

    public ArrayStack(int c) {
        arr= (E[])new Object[c];
    }
    public ArrayStack() {
      this(CAPICITY);
    }

    @Override
    public void push(E data) {
        if(size()==arr.length)
            throw new IllegalStateException("Can't add more, Stack is full");
        else {
            arr[++t]=data;
        }
    }

    @Override
    public E pop() {
        if (isEmpty())return null;
        E delete= arr[t];
        arr[t]=null;
        t--;
        return delete;
    }

    @Override
    public E peak() {
       if (isEmpty())return null;
       else
           return arr[t];
    }

    @Override
    public boolean isEmpty() {
        return t==-1;
    }

    @Override
    public int size() {
        return t+1;
    }
    public void display(){
        for(int i=t; i>=0; i-- ){
            System.out.println(arr[i]);
        }
    }
}
