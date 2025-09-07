package Practice.Hashtable;

public class LinearProbing2 {
    
    private int[] arr;
    private int size;

    public LinearProbing2( int size){
        arr = new int[size];
        this.size = size;
    }

    // write this function again
    public void put(int key){
        int index = key % size;
        int originalIndex = index;
        while (arr[index] != 0){
            index = (index+1) % size;
        
            if ( index == originalIndex){
                throw new RuntimeException("Array is full");
            }
        }
        arr[index] = key;

        }

    public boolean contains( int key){
        int index = key % size;
        int originalIndex = index;
        while(arr[index] != key){
            index = (index+1) % size;

            if (index == originalIndex){
                return false;
            }
        }
        return true;
    }

    public static void main (String[] args){
        LinearProbing2 hash = new LinearProbing2(10);
        hash.put(4);
        hash.put(39);
        hash.put(14);
                hash.put(34);       
       
        System.out.println(hash.contains(22));
        System.out.println(hash.contains(39));
        System.out.println(hash.contains(14));
                System.out.println(hash.contains(34));

    
    }
    }
