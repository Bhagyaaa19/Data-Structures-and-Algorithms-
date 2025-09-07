
public class HashTableLinearProbing {
    
    private int[] arr;
    private int size;

    // add the constructor
    public HashTableLinearProbing(int size){
        arr = new int[size];
        this.size = size;
    }

    public void put ( int value){
        int index = value % size;
        if(arr[index] == 0){
            arr[index] = value;
        }
        else{
            int i = index + 1;
            while( i != index){
                if(arr[i] ==0){
                    arr[i] = value;
                    break;
            }
            i = (i+1)% size;

        }
    }
}

public boolean contains(int value){
    int index = value%size;
    if(arr[index] == value){
        return true;
    }else{
        int i = index + 1;
        while( i != index){
            if(arr[i] == value){
                return true;
        }
        i = (i+1)% size;
    }
}
    return false;
}


public static void main (String[] args){
    HashTableLinearProbing hashtable = new HashTableLinearProbing(5);
    hashtable.put(5);
    hashtable.put(3);
    System.out.println(hashtable.contains(25));
}
}