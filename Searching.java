package Practice.Algorithms;

public class Searching {
    public static int LinearSearch(int[] arr, int n){
        for (int i = 0 ; i < arr.length ; i++){
            if(arr[i] == n ){
                return i;
            }
        }
        return -1; // else case 
    }
    public static int binarySearch(int[] arr, int n){
        int start = 0;
        int end = arr.length -1;
        while(start<=end){ // this statement is important TODO:
            int mid = (start + end)/2;
            if (arr[mid]==n){
                return mid;
            }
            else if(arr[mid]<n){
                start = mid+1;
            }
            else if( arr[mid] > n){
                end = mid-1 ; // TODO:
            }
        }
        return -1;
        
    }

    public static int binarySearchRecursion(int[] arr, int item){
        int index =  binarySearchRecursionImp(arr,item, 0, arr.length-1);
        return index;
    }

    public static int binarySearchRecursionImp(int[] arr, int item, int start, int end){
        while(start<= end){
            int mid = (start+end)/2;
            if (arr[mid] == item){
                return mid;
            }
            else if( arr[mid] < item){
                return binarySearchRecursionImp(arr, item,mid+1,end); //When you make a recursive call, you should return its result back to the caller.
            }
            else if( arr[mid] > item){
                return binarySearchRecursionImp(arr, item, start, mid - 1);
            }
        }
        return -1;

    }

    public static void main (String[] args){
        int[] arr = new int[]{1,2,3,4,5,6,7,34,53};
        System.out.println("Searched index: "+ binarySearchRecursion(arr, 2));
    }
}
