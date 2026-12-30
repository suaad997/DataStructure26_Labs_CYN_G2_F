package Stack;

public interface Stack<E> {
    public void push(E data);
    public E pop();
    public E peak();
    public boolean isEmpty();
    public int size();

}
