public class HashTable {

    private int[] arr;
    private int size;

    public HashTable(int size) { // constructuor
        arr = new int[size];
        this.size = size;

    }

    public void put( int value){
        int index = value % size; // H(k)=k%size
        arr[index] = value; // going to the index and putting the value there

    }
    public boolean contains( int value ){
        int index = value % size;
        if (arr[index] == value){ // checks whether a given value is in the array or not 
            return true;
        }
    
        return false; // if theres no value in the key or whether is the value in the key is something different 

    }

    public static void main(String[] args){
        HashTable hashTable = new HashTable(10);
        hashTable.put(5);// 5%10
        // hashTable.put(15);// 15%10
        System.out.println(hashTable.contains(15));
        // System.out.println(hashTable.contains(24));
    }
}
