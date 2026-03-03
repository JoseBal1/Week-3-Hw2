import java.util.ArrayList;

public class GenericQueue <T>{
    private ArrayList<T> queue=new ArrayList<>();

    public void enqueue(T element){
        queue.add(element);
    }
    public T dequeue(){
        if(queue.isEmpty()){
            return null;
        }
        return queue.remove(0);
    }
    public T peek(){
        if(queue.isEmpty()){
            return null;
        }
        return queue.get(0);
    }
    public boolean isEmpty(){
        return queue.isEmpty();
    }
    public int size(){
        return queue.size();
    }

}
