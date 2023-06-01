public class Queue <T>{
    Node <T> front;
    Node <T> rear;

    void enqueue(T data){
        Node <T> newNode = new Node(data);
        if(isEmpty()){
            front = rear = newNode;
        }else{
            rear.next = newNode;
            rear = newNode;
        }
    }
    T dequeue(){
        if(isEmpty()){
            System.out.println("Queue is empty!");
            return null;
        }
        T data = front.data;
        front = front.next;
        return data;
        }
        T peek(){
        if(isEmpty()){
            return front.data;
        }
        int size(){
            Node <T> temp = front;
            int count = 0;
            while(temp.next != null){
                count++;
                temp = temp.next;
            }
        }
    }


    boolean isEmpty(){
        return front == null;
    }
}
