public class LinkedList1 {
//reference to the head node
    LinkedListNode1 head;


// creating a method to insert a node to the front
    public void insertNodetoFront1( int data){
        LinkedListNode1 newList = new LinkedListNode1(data);
            if (head == null){
                head = newList;
            }
            else{
                newList.next = head; // Set the next of the newList to the current head OTher way around is not correct
                head = newList;
            }
    }

// creating a method to insert a node to the back of the linkedlist
    public void insertNodeToBack1(int data){
        LinkedListNode1 newList = new LinkedListNode1(data);
        if(head == null){
            head = newList;
        }
        else{
            LinkedListNode1 temp = head;
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = newList;
        }
    }

// creating a method to insert a node to a given index in the linkedlist
    public void insertToIndex1(int data, int index){
        LinkedListNode1 newList = new LinkedListNode1(data);
        if( index ==0){
            if ( head == null){
                head = newList;
            }
            else{
                newList.next = head;
                head = newList;
            }
        }
        else{
            int currIndex = 0;
            LinkedListNode1 temp = head;
            while(temp != null && currIndex < index -1 ){
                temp = temp.next; // newList.insertToIndex1(3,1111);// head --> 12 --> 34 --> 10 --> 1111 --> 3 --> 22 --> 11
                currIndex++;
            }
            if( temp!= null && currIndex == index-1){
                newList.next = temp.next;// dont mess up the order here TODO:
                temp.next = newList;
            }
            else{
                throw new IndexOutOfBoundsException(index);
            }
        }
    }

// to print the contents of the Linked List
    public void printItAll1(){
        LinkedListNode1 temp = head;
        System.out.print("[");
        while(temp!= null){
            System.out.print(temp.data);
            System.out.print(" ");
            temp = temp.next;
        }
        System.out.print("]");
    }
    // write a code string to output the values on the linked lists seperated by commas 
    @Override
    public String toString(){
        String theOutput = "[ ";
        if (head == null){
            theOutput = theOutput + "]";
        }
        else{
            LinkedListNode1 temp = head;
            while(temp != null){
                theOutput = theOutput + String.valueOf(temp.data);
                if (temp.next != null){
                    theOutput = theOutput + ", ";
                }
                temp = temp.next; // forgot to update the value of temp TODO:
            }
            theOutput = theOutput + "]" ;
        }
    return theOutput;
    }
    // write the code get the data from the index 
    public int getDataByIndex1(int index){
        if ( head ==null){
            throw new IndexOutOfBoundsException(index);
        }
        else{
            LinkedListNode1 temp = head;
            int currIndex = 0;
            while(temp!= null && currIndex < index){
                temp = temp.next; // get the temp to the right spot
                currIndex++;
            }
            if (temp!= null && currIndex == index){
                return temp.data;
            }
            else{
            throw new IndexOutOfBoundsException(index);
            }
        }
    }
   // change the else part ( from the retrieve code segment in getDataByIndex such that we can UPDATE 
    //the linked list node instead of getting out the data

        public void updateDataByIndex1(int index, int data){
        if ( head ==null){
            throw new IndexOutOfBoundsException(index);
        }
        else{
            LinkedListNode1 temp = head;
            int currIndex = 0;
            while(temp!= null && currIndex < index){
                temp = temp.next; // get the temp to the right spot
                currIndex++;
            }
            if (temp!= null && currIndex == index){
                temp.data = data;
            }
            else{
            throw new IndexOutOfBoundsException(index);
            }
        }
    }
    // write the code segment to delete nodes from the linked list by index
        public void deleteDataByIndex1(int index){
        if ( head ==null){
            throw new IndexOutOfBoundsException(index);
        }
        else{
        
            if(index ==0){
                LinkedListNode1 temp = head; // i feel like we have to make the temp twice SEPERATELY because its only valid for that loop
                head = head.next;
                temp.next = null;
            }
            else{
                int currIndex = 0;
                 LinkedListNode1 temp = head;
                while(temp!=null && currIndex<index-1){
                    temp = temp.next;
                    currIndex++;
                }
                if(temp!=null && currIndex==index-1){
                    LinkedListNode1 delNode = temp.next;
                    temp.next = delNode.next;
                    delNode.next = null;
                }
                else{
                    throw new IndexOutOfBoundsException(index);
                }
            }
        }
    }


    // Deleting the linked list node by data

       public void deleteDataBydata1(int data){ 4
        if ( head ==null){
            throw new IndexOutOfBoundsException(data);
        }
        else{
            
            if(head.data == data){
                LinkedListNode1 temp = head;
                head = head.next;
                temp.next = null;
            }
            else{
                LinkedListNode1 temp = head; 
                while(temp.next!=null && temp.next.data != data){ // have to be temp.next, if not gives error "Cannot read field "data" because "temp.next" is null"
                    temp = temp.next;                             //TODO:
                }
                if(temp.next!=null && temp.next.data == data){  // TODO:
                    LinkedListNode1 delNode = temp.next;
                    temp.next = delNode.next;
                    delNode.next = null;
                }
                else{
                    throw new IndexOutOfBoundsException(data);
                }
            }
        }
    }


        public static void main(String[] args){
            LinkedList1 newList = new LinkedList1(); //head --> null
            newList.insertNodetoFront1(3); // head --> 3
            newList.insertNodetoFront1(10); // head --> 10 --> 3
            newList.insertNodetoFront1(34); // head --> 34 --> 10 --> 3
            newList.insertNodetoFront1(12); // head --> 12 --> 34 --> 10 --> 3
            newList.insertNodeToBack1(56); // head --> 12 --> 34 --> 10 --> 3 --> 56
            newList.insertNodeToBack1(22); // head --> 12 --> 34 --> 10 --> 3 --> 22
            newList.insertNodeToBack1(11); // head --> 12 --> 34 --> 10 --> 3 --> 22 --> 11
            newList.insertToIndex1(1111,3);// head --> 12 --> 34 --> 10 --> 1111 --> 3 --> 22 --> 11
            newList.printItAll1();
            System.out.println("");
            System.out.println(newList.getDataByIndex1(3));
            newList.updateDataByIndex1(7, 99);
            //newList.deleteDataByIndex1(7);
            newList.deleteDataBydata1(66);
            System.out.println(newList.toString());

        }
    }
