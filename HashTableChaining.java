
public class HashTableChaining {

        private java.util.LinkedList<Integer>[] arr;
        // arr is an array of LinkedList<Integer> objects. It's an array of linked lists where each element in the array represents a 
        // "bucket" or a slot in the hash table. Each linked list is used to store values that have the same hash 
        // code (collisions).
        private int size;
    
        public HashTableChaining(int size) { // constructuor
            arr = new java.util.LinkedList[size]; //creating an array of linked lists 
            this.size = size;
        }
    
        public void put( int value){
            int index = value % size;
            if (arr[index] == null){ // check whether anything is there in that place 
                arr[index] = new java.util.LinkedList<Integer>(); // Create a new linked list if the bucket is empty
            }
            arr[index].add(value); // Add the value to the linked list at the calculated index
        }

        public boolean contains( int value ){
            int index = value % size;
            if (arr[index] != null){
                return arr[index].contains(value); //This line checks if the value exists in the linked list at the calculated index. It uses the contains method of the LinkedList class to determine if the value is present in the linked list. If the value is found in the linked list, this method returns true, indicating that the hash table contains the value.
            }

            return false; // if theres no value in the key or whether is the value in the key is something different 
        }
    
        public static void main(String[] args){
            HashTableChaining hashTable = new HashTableChaining(10);
    //         hashTable.put(5);
            hashTable.put(15);
            System.out.println(hashTable.contains(15));
            System.out.println(hashTable.contains(24));
        }
        }    
    
