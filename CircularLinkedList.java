// creating a LinkedList - THis is the correct code
public class CircularLinkedList{
    
    CircularLinkedListNode head; //reference to the head node
    CircularLinkedListNode tail; //reference to the tail node

// this is the class for one node
public class CircularLinkedListNode{
    int data;
    CircularLinkedListNode next;

// the constructor
        CircularLinkedListNode(int data){
            this.data = data;
        }
}
    
    // creating a method to insert a node to the front
    public void insertToFront(int data){
        // first handle empty linked list case
        if (head == null){
            CircularLinkedListNode theNode = new CircularLinkedListNode(data); // creating the new node
            head = theNode; // pointing the head to the new node
            tail = theNode.next; // pointing the tail to the next section of theNode
            tail = head; // pointing tail back to where the head is pointing

        }
        else {
        CircularLinkedListNode theNode = new CircularLinkedListNode(data); // first create a new node call "theNode"
        theNode.next = head; //make a link from the next part of the node pointing to the head
        head = theNode; // finally assigning the head to the node
        tail = head; // pointing tail back to where the head is pointing

        }
    }

     // creating a method to insert a node to the back of the linkedlist
    public void insertToBack(int data){
    //first handle empty node case
    if (head == null){
        CircularLinkedListNode theNode = new CircularLinkedListNode(data); // create the new node
        head = theNode; // assigning head to the newNode
        tail = theNode.next; // pointing the tail to the next section of theNode
        tail = head; // pointing tail back to where the head is pointing

    }
    else{
        CircularLinkedListNode theNode = new CircularLinkedListNode(data); // create the new node first
        theNode.next = theNode; // first, we point the node to itself and keep
        CircularLinkedListNode temp = head; // create a new pointer called temp and point it to the node that head is also pointing to 
    // we need to traverse till the one before the last node
        while(temp.next != head){
            temp = temp.next; // traversing the temp pointer along the linked list
        }
        temp.next = theNode; // comes out of the while loop when we get to the right point( node before the end).
        // we do this and link the new Node to the end of the Linked list
        head = theNode.next; // pointing the next part of the new node back to the head
    }
    }

    // creating a method to insert a node to a given index in the linkedlist
    public void insertToIndex(int index, int data){
        CircularLinkedListNode theNode = new CircularLinkedListNode(data); // creating the new node
        theNode.next = theNode; // first, we point the node to itself and keep

        // handle index = 0 case
        if (index == 0){
            if (head == null){
                head = theNode; // assigning head to the newNode
                tail = theNode.next; // pointing the tail to the next section of theNode
                tail = head; // pointing tail back to where the head is pointing
            }
            else {
                theNode.next = head; //make a link from the next part of the node pointing to the head
                head = theNode; // finally assigning the head to the node
                tail = head; // pointing tail back to where the head is pointing
            }
        }

        // handle the other cases
        else{
            int currIndex = 0; // to keep track of the current index
            CircularLinkedListNode temp = head; // pointer to traverse the list
            while(temp!=null && currIndex < index-1){ // till we get to the right spot. We also get out of the while loop if there is a null
                temp = temp.next; // move the temp pointer to the next spot
                currIndex++; // increase the current index by one
            }
            if (temp!=null && currIndex == index-1){ // We get to the right spot 
                theNode.next = temp.next; // Insert the new node at the right index - first make a link from the next part of the new node to the next part of the temp ( pointing to the same spot)
                temp.next = theNode; // point from the temp to the new node
                    if (temp.next ==head){// handle the last node case
                        tail = theNode.next; // assigning the tail and pointing it to the head
                        head = tail;
                    }
            }
            else{
                throw new IndexOutOfBoundsException(index);// This is just an error 
            }
        }
    }


//     // to print the contents of the Linked List
//         public void printItAll(){
//             TheLinkedListNode node = head; // getting the node from the head of the linked list
//             while (node !=null){
//                 System.out.print(node.data+" "); // when using print instead of println, it prints on the same line 
//                 node = node.next;
//             }
//             System.out.println("");
//         }
    
//     // write a code string to output the values on the linked lists seperated by commas 
        @Override
    public String toString(){
        String TheOutput = "[";
        if (head==null){
            TheOutput = TheOutput + " ]";
            return TheOutput;

        }
        else{
            CircularLinkedListNode temp = head;
            while (temp!=null ){
                TheOutput = TheOutput + String.valueOf(temp.data); 
                if(temp.next != head){
                    TheOutput = TheOutput + ", ";
                }
                temp = temp.next;
                }
        
            TheOutput = TheOutput + "]";

        return TheOutput;

        }
    }

    // write the code get the data from the index 
    public int getDataByIndex(int index){
        if (head == null){ // no need to specially handle index = 0 case here. It can be put to the normal case 
            throw new IndexOutOfBoundsException(index);
        }
        else{
            CircularLinkedListNode temp = head;
            int currIndex = 0;
            while (temp!=null && currIndex < index){
                temp = temp.next;
                currIndex++;
            }
            if ((temp!=null && currIndex == index)){
                return (temp.data);

            }

            else{
                throw new IndexOutOfBoundsException(index);
            }
        }
    }

    // change the else part ( from the retrieve code segment in getDataByIndex such that we can UPDATE 
    //the linked list node instead of getting out the data
    public void updateDataByIndex(int index, int data){
        if (head == null){ // no need to specially handle index = 0 case here. It can be put to the normal case 
            throw new IndexOutOfBoundsException(index);
        }
        else{
            CircularLinkedListNode temp = head;
            int currIndex = 0;
            while (temp!=null && currIndex < index){
                temp = temp.next;
                currIndex++;
            }
            if ((temp!=null && currIndex == index)){
                temp.data = data;

            }

            else{
                throw new IndexOutOfBoundsException(index);
            }
        }
    }

    // write the code segment to delete nodes from the linked list by index
    public void deleteNodeByIndex(int index){
        // handle empty node case
        if(head == null){
            throw new IndexOutOfBoundsException(index);
        }
        else{
            if(index ==0){ // handling 0 index case since theres a pointer
            CircularLinkedListNode temp = head;
            head = head.next; // these statements should come exactly in this order ( if order changes the next part of the list drops)
            temp.next = null; // these statements should come exactly in this order ( if order changes the next part of the list drops)
            head = tail; // pointing the tail to the head 
            }
            
            else{
            int currIndex = 0;
            CircularLinkedListNode temp = head;
                while(temp != null && currIndex < index-1){ //traversing the list 
                temp = temp.next;
                currIndex++;
            }
            
            if( temp != null && currIndex == index-1){
                CircularLinkedListNode delNode = temp.next; // assigning delNode to the node next to the temp node ( this is the node that we delete)
                // the below two statements should come exactly in this order ( if order changes the next part of the list drops)
                temp.next = delNode.next; // assigning the node next to the deleting node as the one next to temp
                delNode.next=null; // poiting the delNode to the null

                if (temp.next == head){ // handling last node case
                    tail = temp.next; // assigning the tail to the last node 
                }
            }

            else{
                throw new IndexOutOfBoundsException(index);
            }
        }
    }
    }

    // Deleting the linked list node by data
        public void deleteNodeByData(int data){
        // handle empty node case 
        if(head == null){
            throw new IndexOutOfBoundsException(data);

        }
        else{
            if(head.data == data){ // handling 0 index case since theres a pointer
            CircularLinkedListNode temp = head;
            head = head.next; // these statements should come exactly in this order ( if order changes the next part of the list drops)
            temp.next = null; // these statements should come exactly in this order ( if order changes the next part of the list drops)
            head = tail; // assigning the tail back to the head of the list
        }
            
            else{
            CircularLinkedListNode temp = head;
                while(temp != null && temp.next.data != data){
                temp = temp.next;
    
            if( temp != null && temp.next.data == data){
                CircularLinkedListNode delNode = temp.next; // assigning delNode to the node next to the temp node ( this is the node that we delete)
                // the below two statements should come exactly in this order ( if order changes the next part of the list drops)
                temp.next = delNode.next; // assigning the node next to the deleting node as the one next to temp
                delNode.next=null; // poniting the delNode to the null

                if (temp.next == head){ // handling last node case
                    tail = temp.next; // assigning the tail to the last node
                }
            }

            else{
                throw new IndexOutOfBoundsException(data);
            }
            }
            }
    }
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
    newList.insertToIndex(0,99);
    System.out.println(newList);
    newList.insertToIndex(8,100);
    System.out.println(newList);
    System.out.println(newList.getData(7));
    newList.updateByIndex(8, 444);
    System.out.println(newList);
    newList.deleteNodeByIndex(8);
    System.out.println(newList);
    newList.deleteNodeByData(89);
    System.out.println(newList);



}
}
