public class DLList1 {
    
    DLLNode1 head;
    DLLNode1 tail;

// we dont need a constructor

public void insertToFront(int data){
    DLLNode1 newNode = new DLLNode1(data); // make the node
    if(head == null){
        head = newNode;
        tail = newNode;
    }
    else{
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }
}

public void insertToBack(int data){
    DLLNode1 newNode = new DLLNode1(data);
    if(head == null){
        head = newNode;
        tail = newNode;
    }
    else{
        newNode.prev = tail; // follow this order TODO:
        tail.next = newNode;
        tail = newNode;
    }
}

public void insertToIndex(int index, int data){
    DLLNode1 newNode = new DLLNode1(data);
    if(index == 0){
        head = newNode;
        tail = newNode;
    }
    else{
        int currIndex = 0;
        DLLNode1 temp = head;
        while(temp.next != null && currIndex < index - 1){
            temp = temp.next;
            currIndex++;
        }
        if (temp.next != null && currIndex == index - 1){ // TODO:
            newNode.prev = temp;
            newNode.next = temp.next;
            temp.next.prev = newNode;
            temp.next = newNode;
        }
        else{ // when last node
            if(temp.next == null && currIndex == index -1){
                newNode.prev = tail;
                tail.next = newNode;
                tail = newNode;
            }
            else{
                throw new IndexOutOfBoundsException(index);
            }
        }
    }
}

public int getData(int index){
    if ( head == null){
        throw new IndexOutOfBoundsException(index);
    }
    else{
        // if( index ==0){ // no need to handle this case wenama
        //     return head.data;
        // }
        // else{
            DLLNode1 temp = head;
            int currIndex = 0;
            while( temp != null && currIndex < index ){
                temp =temp.next;
                currIndex++;
            }
            if (temp != null && currIndex == index){
                return temp.data;
            }
            else{
                throw new IndexOutOfBoundsException(index);
            }
    }
}

public void updateByIndex(int index, int data){
    if(head == null){
        throw new IndexOutOfBoundsException(index);
    }
    else{
    DLLNode1 temp = head;
    int currIndex = 0;
    while(temp != null && currIndex < index){
        temp = temp.next;
        currIndex++;
    }
    if( temp!= null && currIndex == index){
        temp.data = data;
    }
    else{
        throw new IndexOutOfBoundsException(index);
    }
    }
}

public void deleteNodeByIndex(int index){
    if(head == null){
        throw new IndexOutOfBoundsException(index);
    }
    else{
        
        if(index == 0){
            delNode = head;
            head = head.next;
            delNode.next = null;
            head.prev = null;
        }
        else{
            
            int currIndex = 0;
            DLLNode1 temp = head;
            while(temp.next.next != null && currIndex < index -1){
                temp = temp.next;
                currIndex++;
            }
            if( temp.next.next != null && currIndex == index - 1){
                DLLNode1 delNode;
                delNode = temp.next;
                temp.next = delNode.next;
                delNode.prev = null;
                temp.next.prev = temp;
                delNode.next = null;
            }
            else if( temp.next.next == null && currIndex == index - 1){
                tail.prev = null;
                tail = temp;
                tail.next = null;
                
            }
            else{
                throw new IndexOutOfBoundsException(index);
            }
        
            
        }
    }
}


//public void deleteNodeByData(int data){

public String toString(){
    String output = "[";
    if (head == null){
        output = output + "]";
    }
    else{
        DLLNode1 temp = head;
        while(temp != null){
            output = output + String.valueOf(temp.data);
            if(temp.next != null){
                output = output + ",";
            }
            temp = temp.next;
        }
        output = output + "]";
    }
    return output;
}

public static void main(String[] args){
    DLList1 list = new DLList1();
    list.insertToFront(4); // 4
    list.insertToFront(2); // 2 --> 4
    list.insertToBack(9);  // 2 --> 4 --> 9
    list.insertToBack(23); // 2 --> 4 --> 9 --> 23
    System.out.println(list.toString());
    System.out.println(list.getData(3));
    list.updateByIndex(2,43);
    System.out.println(list.toString());
    list.deleteNodeByIndex(3);
    System.out.println(list.toString());

}
}
