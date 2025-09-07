package Practice.Queue;

public class Queue {
    int[] arr;
    int front;
    int rear;

    public Queue(int size){
        this.arr = new int[size];
        this.front = -1;
        this.rear = -1;
    }

    public void enqueue(int item) {
        if(!isFull()){
            if(isEmpty()){
                front++; // only necessary if the array is empty
            }
            rear = (rear + 1)% arr.length;
            arr[rear] = item;
        }
        else{
            throw new ArrayIndexOutOfBoundsException(-1);
        } 
            
    }

    public int dequeue() {
        if (!isEmpty()){ // cant dequeue if array is empty 
            int temp = arr[front];
            arr[front] = 0;

            if(front == rear){ // if theres only one element
                front = rear = -1;
            }
            else{
                front = (front + 1) % arr.length ;
            }
            return temp;
        }
        else{
            throw new ArrayIndexOutOfBoundsException(-1);
        }
    }

    public boolean isEmpty() {
  
            return front==-1 && rear == -1;
        }
    

    public boolean isFull() {
        return (front == 0 && rear == arr.length - 1) || (rear == front-1);
    }

    public void printElements(int[] arr){
        System.out.print("[");
        for( int i=0; i<arr.length; i++){
            System.out.print(arr[i]);
            if(i!=arr.length-1){
            System.out.print(" , ");
            }
        }
        System.out.println("]");
    }

    public static void main(String args[]){
        Queue theQueue = new Queue(5);
        theQueue.enqueue(5);
        theQueue.enqueue(4);
        theQueue.enqueue(6);
        theQueue.enqueue(9);
        theQueue.enqueue(3);
        System.out.println(theQueue.isFull());
        theQueue.dequeue();
        theQueue.dequeue();
        theQueue.dequeue();
        theQueue.dequeue();
        theQueue.dequeue();
        System.out.println(theQueue.isEmpty());
        theQueue.printElements(theQueue.arr);

    }

    }