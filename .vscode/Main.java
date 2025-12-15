class CircularQueue{
    int size;
    int front;
    int rear;
    int [] arr;
    CircularQueue(int size){
        this.size = size;
        front = rear = -1;
        arr = new int[size];
    }
    boolean isEmpty(){
        return front == -1;
    }
    boolean isFull(){
        return (rear + 1) % size == front;
    }
    // Enqueue
    void enQueue(int data){
        if(isFull()){
            System.out.println("queue is full");
            return;
        }
        if(isEmpty()){
            front = 0;
        }
        rear = (rear + 1) % size ;
        arr[rear] = data;
    }
    // deQueue
    int deQueue(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }
        int val = arr[front];
        if( front == rear){
            front = rear = -1;
            return val;
        }
        front = (front+1) % size ;
        return val;
        
    }
    int peek(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }
        return arr[front];
    }
    
    void print(){
         if(isEmpty()){
            System.out.println("Queue is empty");
            return;
        }
        int i = front;
        while(true){
            System.out.println(arr[i]+" ");
            if(i == rear) break;
            i = (i +1)% size; 
        }
    }
}


public class Main{
  public static void main(String[] args) {
      CircularQueue q = new CircularQueue(5);
      q.deQueue();
      q.enQueue(4);
      q.enQueue(5);
      q.enQueue(6);
      q.enQueue(7);
      q.enQueue(8);
      q.print();
      q.enQueue(5);
      System.out.println(q.peek());
      
  }
}
    

y