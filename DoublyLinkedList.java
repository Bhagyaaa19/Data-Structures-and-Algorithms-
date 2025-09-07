//creating the Doubly Linked List

public class DoublyLinkedList{
    DoublyLinkedListNode head;
    DoublyLinkedListNode tail;

// this is the class for one node
public class DoublyLinkedListNode{
    int data;
    DoublyLinkedListNode prev;
    DoublyLinkedListNode next;

// the constructor of the DoublyLinkedListNode class to make a new node 

DoublyLinkedListNode(int data){
    this.data = data;
    this.prev = null;
    this.next = null;
}
} //DoublyLinkedListNode class ends here 

// new method to insert a new node to the front of the list

public void insertToFront(int data){
    //first make the new linked list node
    DoublyLinkedListNode newNode = new DoublyLinkedListNode(data);
    // handling the empty linkedlist case
    if (head == null){
        head = newNode; // pointing the head to the new node. Saying we point to previous, we dont mention that too
        //.prev and .next is there for the reference of the node
        tail = newNode; // its not newNode.next = tail , the entire last node is tail
        // data is assigned while making the newNode
    }
    else{
        newNode.next=head; // pointing the next section of newNode to the head
        head.prev = newNode; // pointing the previous section of head to the newNode
        head = newNode; // finally pointing the head to the newNode
    }
}

// creating a method to insert a node to the back of the linkedlist
public void insertToBack(int data){
    //creating the new node first
    DoublyLinkedListNode newNode = new DoublyLinkedListNode(data);
    //handling the empty list case
    if (head == null){
        head = newNode;
        tail = newNode;
    }
    else{
        //newNode.next = null; // i think this optional
        newNode.prev= tail ;
        tail.next = newNode;
        tail = newNode; // if you put newNode = tail its wrong. You assign the right thing to the left 
    }
}


// creating a method to insert a node to a given index in the linkedlist
public void insertToIndex(int index, int data){
    DoublyLinkedListNode newNode = new DoublyLinkedListNode(data); // first create the new node 
    //handling the empty list case
    if (index == 0){
        if (head == null){
            head = newNode;
            tail = newNode;
             }
        else{
        newNode.next=head; // pointing the next section of newNode to the head
        head.prev = newNode; // pointing the previous section of head to the newNode
        head = newNode; // finally pointing the head to the newNode    
        }
    }
    else {
    // handle the other cases
        int currIndex = 0;
        DoublyLinkedListNode temp = head;
        while (temp.next != null && currIndex < index-1) { //traversing the node 
            temp = temp.next;
            currIndex++;
        }
        if (temp.next != null && currIndex == index - 1){ // we at the right spot now
            newNode.next = temp.next; // pointing the newNode to the node next to the temp
            temp.next.prev = newNode;
            temp.next = newNode;
            newNode.prev = temp;
        }
        else{
            // handle the last node case 
            if(temp.next==null && currIndex == index - 1){
                newNode.prev= tail ;
                tail.next = newNode;
                tail = newNode; // if you put newNode = tail its wrong. You assign the right thing to the left 

            }

            else{
                throw new IndexOutOfBoundsException(index);
            }
        }
    }

    }


// write the code get the data from the index
public int getData(int index){

    //handle empty list node 
    if (head == null){
        throw new IndexOutOfBoundsException(index);
    }
    else{
        int currIndex = 0;
        DoublyLinkedListNode temp = head;
    while (temp != null && currIndex < index){ // tp get to the right spot 
        temp = temp.next;
        currIndex++;
    }
    if (temp!=null && currIndex == index){
        return (temp.data);
    }
    else{
        throw new IndexOutOfBoundsException(index);
    }
}
}

// change the else part ( from the retrieve code segment in getDataByIndex such that we can UPDATE 
    //the linked list node instead of getting out the data
public void updateByIndex(int index, int data){

    //handle empty list node 
    if (head == null){
        throw new IndexOutOfBoundsException(index);
    }
    else{
        int currIndex = 0;
        DoublyLinkedListNode temp = head;
    while (temp != null && currIndex < index){ // to get to the right spot 
        temp = temp.next;
        currIndex++;
    }
    if (temp!=null && currIndex == index){
        temp.data=data;
    }
    else{
        throw new IndexOutOfBoundsException(index);
    }
}
}

// write the code segment to delete nodes from the linked list by index
public void deleteNodeByIndex(int index){
    // first handle the empty list
    if(head == null){
        throw new IndexOutOfBoundsException(index);
    }
    else{ // handle deleting the first node
        DoublyLinkedListNode temp = head;
        if(index == 0){
            head=head.next;
            temp.next = null;
            head.prev = null;
        }
        else{ // handle deleting an intermediate node 
            int currIndex = 0 ;
            while(temp.next.next != null && currIndex < index-1){
                temp = temp.next;
                currIndex++;
            }

            if( temp.next.next != null && currIndex == index-1){
                DoublyLinkedListNode delNode = temp.next; // assigning delNode to the node next to the temp node ( this is the node that we delete)
                // the below two statements should come exactly in this order ( if order changes the next part of the list drops)
                temp.next = delNode.next; // assigning the node next to the deleting node as the one next to temp
                temp.next.prev = temp;
                delNode.next=null; // poiting the delNode to the null
                delNode.prev=null;
            }

            else{
                if(temp.next.next == null && currIndex == index-1){
                    temp.next = null;
                    tail.prev = null;
                    tail.next= null;
                    tail = temp;

                }
                else{
                    throw new IndexOutOfBoundsException(index);
            }
        }
    }
    }



}

// Deleting the linked list node by data
public void deleteNodeByData(int data){
    // first handle the empty list 
    if(head == null){
        throw new IndexOutOfBoundsException(data);
    }
    else{ // handle deleting the first node
        DoublyLinkedListNode temp = head;
        if(head.data == data){
            head=head.next;
            temp.next = null;
            head.prev = null;
        }
        else{ // handle deleting an intermediate node 
            while(temp.next.next != null && temp.next.data != data){
                temp = temp.next;
            }

            if( temp.next.next != null && temp.next.data == data){
                DoublyLinkedListNode delNode = temp.next; // assigning delNode to the node next to the temp node ( this is the node that we delete)
                // the below two statements should come exactly in this order ( if order changes the next part of the list drops)
                temp.next = delNode.next; // assigning the node next to the deleting node as the one next to temp
                temp.next.prev = temp;
                delNode.next=null; // poiting the delNode to the null
                delNode.prev=null;
            } 

            else{
                if(temp.next.next == null && temp.next.data == data){ // handling  the last node case
                    temp.next = null;
                    tail.prev = null;
                    tail.next= null;
                    tail = temp;

                }
                else{
                    throw new IndexOutOfBoundsException(data);
            }
        }
    }
    }



        }


//method to print the contents of the list 
@Override
public String toString() {
    String output = "[";
    if (head == null){
        output = output + "]";
    }

    else{
        DoublyLinkedListNode temp = head;
        while(temp != null){
            output = output + String.valueOf(temp.data);
            if (temp.next != null){
            output = output + ",";
            }
            temp = temp.next;
        }
        output = output + "]";
    }
    return output;
}

public static void main(String[] args){
    DoublyLinkedList newList = new DoublyLinkedList(); //head --> null
    System.out.println(newList);
    newList.insertToFront(3);
    System.out.println(newList);
    newList.insertToFront(32);
    System.out.println(newList);
    newList.insertToFront(55);
    System.out.println(newList);
    newList.insertToBack(4);
    System.out.println(newList);
    newList.insertToBack(9);
    System.out.println(newList);
    newList.insertToBack(65);
    System.out.println(newList);
    newList.insertToIndex(6,89);
    System.out.println(newList);
    System.out.println(newList.getData(6));
    newList.updateByIndex(6, 444);
    System.out.println(newList);
    newList.deleteNodeByIndex(4);
    System.out.println(newList);
    newList.deleteNodeByData(65);
    System.out.println(newList);

}
}