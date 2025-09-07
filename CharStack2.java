public class CharStack2 {
    int top;
    int size;
    char[] arr;

    public CharStack2(int size){
        arr = new char[size];
        this.size = size;
        this.top = -1;
    }

    public boolean isFull(){
        return top == size-1;
    }

    public boolean isEmpty(){
        return top == -1;
    }
    public void push(char item){
        if(!isFull()){
            top++;
            arr[top] = item;
        }
        else{
            throw new StackOverflowError();
        }
    }

    public char pop(){
        if(!isEmpty()){
            char temp = arr[top];
            arr[top] = 0;
            top--;
            return temp;
        }
        else{
            throw new IndexOutOfBoundsException(size);
        }
    }

    public char peek(){
        if(!isEmpty()){
            return arr[top];
        }
        else{
            throw new IndexOutOfBoundsException(-1);
        }
    }

// write a function that returns a boolean checking whether a given word is a palindrome or not 

    public boolean isPalindrome(String word){
        CharStack2 charStack = new CharStack2(word.length()); // word.length TODO:
        String reverseword = "";
        for(char item : word.toCharArray()){
                charStack.push(item);
        }
        while(!charStack.isEmpty()){
        reverseword = reverseword + charStack.pop(); 
        }

        return word.equals(reverseword); TODO:

    }

    // Write a code segment to check whether the parentheses are balanced 


    public boolean balancedParenthesis(String exp){
        CharStack2 charStack = new CharStack2(exp.length());
        for( char item : exp.toCharArray()){
            if( item == '(' || item =='[' || item =='{'){ /// char means '' TODO:
                charStack.push(item);
            }
            else if( item == ')' || item == ']' || item == '}'){
                if(charStack.isEmpty()){ TODO:
                    return false;
                }
                else{
                    char temp = charStack.pop();

                    if(item == ')' && temp!='('){
                        return false;
                    }
                    if(item == ']' && temp!='['){
                        return false;
                    }
                    if(item == '}' && temp!='{'){
                        return false;
                    }   
                }

            }
        }

        if(charStack.isEmpty()){
            return true;
        }
        else{
            return false;
        }        
}

        public static void main(String[] args){
            CharStack2 new_Stack = new CharStack2(10);
            boolean result1 = new_Stack.balancedParenthesis("[{(1+2)+5]}");
            boolean result2 = new_Stack.balancedParenthesis("[((1+2)+5]])]");

            System.out.println(result1);
            System.out.println(result2);

        }

    }