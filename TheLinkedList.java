// creating a LinkedList - THis is the correct code
public class TheLinkedList{
    
    TheLinkedListNode head; //reference to the head node


public class TheLinkedListNode{
    int data;
    TheLinkedListNode next;

// the constructor

        TheLinkedListNode(int data){
            this.data = data;
            this.next = null;
        }
}
    
    // creating a method to insert a node to the front
    public void insertToFront(int data){
        // first handle empty linked list case
        if (head == null){
            TheLinkedListNode theNode = new TheLinkedListNode(data); // creating the new node
            head = theNode; // pointing the head to the new node
        }
        else {
        TheLinkedListNode theNode = new TheLinkedListNode(data); // first create a new node call "theNode"
        theNode.next = head; //make a link from the next part of the node pointing to the head
        head = theNode; // finally assigning the head to the node
        }
    }

    // creating a method to insert a node to the back of the linkedlist
    public void insertToBack(int data){
    //first handle empty node case
    if (head == null){
        TheLinkedListNode TheNode = new TheLinkedListNode(data); // create the new node
        head = TheNode; // assigning head to the newNode
    }
    else{
        TheLinkedListNode TheNode = new TheLinkedListNode(data); // create the new node first
        TheLinkedListNode temp = head; // create a new pointer called temp and point it to the node that head is also pointing to 
    // we need to traverse till the one before the last node
        while(temp.next != null){
            temp = temp.next; // traversing the temp pointer along the linked list
        }
        temp.next = TheNode; // comes out of the while loop when we get to the right point( node before the end).
        // we do this and link the new Node to the end of the Linked list
    }
    }

    // creating a method to insert a node to a given index in the linkedlist
    public void insertToIndex(int index, int data){
        TheLinkedListNode theNode = new TheLinkedListNode(data); // creating the new node
        // handle index = 0 case
        if (index == 0){
            if (head == null){
                head = theNode; // pointing the head to the new node
            }
            else {
                theNode.next = head; //make a link from the next part of the node pointing to the head
                head = theNode; // finally assigning the head to the node
            }
        }

        // handle the other cases
        else{
            int currIndex = 0; // to keep track of the current index
            TheLinkedListNode temp = head; // pointer to traverse the list
            while(temp!=null && currIndex < index-1){ // till we get to the right spot. We also get out of the while loop if there is a null
                temp = temp.next; // move the temp pointer to the next spot
                currIndex++; // increase the current index by one
            }
            if (temp!=null && currIndex == index-1){ // We get to the right spot 
                theNode.next = temp.next; // Insert the new node at the right index - first make a link from the next part of the new node to the next part of the temp ( pointing to the same spot)
                temp.next = theNode; // point from the temp to the new node
            }
            else{
                throw new IndexOutOfBoundsException(index);// This is just an error 
            }
        }
    }


    // to print the contents of the Linked List
        public void printItAll(){
            TheLinkedListNode node = head; // getting the node from the head of the linked list
            while (node !=null){
                System.out.print(node.data+" "); // when using print instead of println, it prints on the same line 
                node = node.next;
            }
            System.out.println("");
        }
    
    // write a code string to output the values on the linked lists seperated by commas 
        @Override
    public String toString(){
        String TheOutput = "[";
        if (head==null){
            TheOutput = TheOutput + " ]";
            return TheOutput;

        }
        else{
            TheLinkedListNode temp = head;
            while (temp!=null ){
                TheOutput = TheOutput + String.valueOf(temp.data); 
                if(temp.next != null){
                    TheOutput = TheOutput + ", ";
                }
                temp = temp.next;
                }
        
            TheOutput = TheOutput + "]";

        return TheOutput;

        }
    }
// write the code get the data from the index 
    // write the code get the data from the index 
    public int getDataByIndex(int index){
        if (head == null){ // no need to specially handle index = 0 case here. It can be put to the normal case 
            throw new IndexOutOfBoundsException(index);
        }
        else{
            TheLinkedListNode temp = head;
            int currIndex = 0;
            while (temp!=null && currIndex < index){
                temp = temp.next;
                currIndex++;
            }
            if ((temp!=null && currIndex == index)){
                return (temp.data); // we need to specifically design the case of the right inde, cant just expect this to be the exit place of the while loop TODO:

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
            TheLinkedListNode temp = head;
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
            TheLinkedListNode temp = head;
            head = head.next; // these statements should come exactly in this order ( if order changes the next part of the list drops)
            temp.next = null; // these statements should come exactly in this order ( if order changes the next part of the list drops)
            }
            
            else{
            int currIndex = 0;
                TheLinkedListNode temp = head;
                while(temp != null && currIndex < index-1){
                temp = temp.next;
                currIndex++;
            }
            
            if( temp != null && currIndex == index-1){
                TheLinkedListNode delNode = temp.next; // assigning delNode to the node next to the temp node ( this is the node that we delete)
                // the below two statements should come exactly in this order ( if order changes the next part of the list drops)
                temp.next = delNode.next; // assigning the node next to the deleting node as the one next to temp
                delNode.next=null; // poiting the delNode to the null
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
            TheLinkedListNode temp = head;
            head = head.next; // these statements should come exactly in this order ( if order changes the next part of the list drops)
            temp.next = null; // these statements should come exactly in this order ( if order changes the next part of the list drops)
            }
            
            else{
            TheLinkedListNode temp = head;
                while(temp != null && temp.next.data != data){
                temp = temp.next;
    
            if( temp != null && temp.next.data == data){
                TheLinkedListNode delNode = temp.next; // assigning delNode to the node next to the temp node ( this is the node that we delete)
                // the below two statements should come exactly in this order ( if order changes the next part of the list drops)
                temp.next = delNode.next; // assigning the node next to the deleting node as the one next to temp
                delNode.next=null; // poniting the delNode to the null
            }

            else{
                throw new IndexOutOfBoundsException(data);
            }
            }
            }
    }
}

        public static void main(String[] args){
            TheLinkedList newNode = new TheLinkedList(); //head --> null
            newNode.insertToFront(3); // head --> 3
            newNode.insertToFront(10); // head --> 10 --> 3
            newNode.insertToFront(34); // head --> 34 --> 10 --> 3
            newNode.insertToFront(12); // head --> 12 --> 34 --> 10 --> 3
            newNode.insertToBack(56); // head --> 12 --> 34 --> 10 --> 3 --> 56
            newNode.insertToBack(22); // head --> 12 --> 34 --> 10 --> 3 --> 22
            newNode.insertToBack(11); // head --> 12 --> 34 --> 10 --> 3 --> 22 --> 11
            newNode.insertToIndex(3,1111);// head --> 12 --> 34 --> 10 --> 1111 --> 3 --> 22 --> 11
            newNode.printItAll();
            System.out.println (newNode);
            int TheData = newNode.getDataByIndex(0);
            System.out.println (TheData);
            newNode.updateDataByIndex(5,3333);
            System.out.println (newNode);
            newNode.deleteNodeByIndex(2);
            System.out.println (newNode);
            newNode.deleteNodeByData(34);
            System.out.println (newNode);




}
}

