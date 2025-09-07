public class Stack2 {
    private int[] arr;
    private int size;
    private int top;

    public Stack2(int size){
        arr = new int[size];
        this.size = size;
        this.top = -1;
    }

    void push(int item){
        if( !isFull()){
            top++;
            arr[top] = item;
        }
        else{
            throw new StackOverflowError();
        }
    }


    public int pop(){
        if ( !isEmpty()){
            int temp = arr[top];
            arr[top] =0;
            top--;
            return temp;
        }
        else{
            throw new IndexOutOfBoundsException(-1);
        }
    }


     public int peek(){
        if(!isEmpty()){
            return arr[top];
        }
        else{
            throw new IndexOutOfBoundsException(-1);
        }
     }

    public boolean isFull(){
        return  top == size -1;
        }


  public boolean isEmpty(){
        return top == -1;
  }

    public static void main (String[] args){
        Stack2 stack = new Stack2(5);
        System.out.println(stack.top);
        stack.push(4);
        stack.push(5);
        stack.push(6);
        System.out.println(stack.top);
        System.out.println(stack.isFull());
        System.out.println(stack.pop());
        System.out.println(stack.peek());
    }
}