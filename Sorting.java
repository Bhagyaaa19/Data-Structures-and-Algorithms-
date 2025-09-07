package Practice.Algorithms;

import java.util.Arrays;

public class Sorting {


    
    public static void selectionSort(int[] arr){
        for (int i=0 ; i < arr.length -1 ; i++){ // sorted portion
            int maxIndex = 0;
            for(int j =1 ; j < arr.length - i ; j++){ // traversing the unsorted portion for each i
                if(arr[j] > arr[maxIndex]){
                    maxIndex = j ; //change the maxIndex to the index of j 
                }
            } // end the for loop here, if not this will change when it finds the first element that is greater than arr[0]
                    int temp = arr[maxIndex]; // get the maximum value and store it in a temp variable
                    // we do the swapping now --> last element in unsorted portion with the identified max index
                    arr[maxIndex] = arr[arr.length - i - 1]; // asigned last item of unsorted portion to the place where maxIndex was identified
                    arr[arr.length - i - 1] = temp; // swap complete
                }
        }
    
        public static void bubbleSort(int[] arr){
            for(int i =0 ; i < arr.length -1 ; i++){
                for(int j=0 ; j < arr.length - 1 ; j++){
                    if(arr[j] > arr[j+1]){
                        int temp = arr[j];
                        arr[j] = arr[j+1];
                        arr[j+1] = temp;
                    }
                }
            }
        }

        public static void bubbleSortImproved(int[] arr){
            for(int i =0 ; i < arr.length -1 ; i++){
                boolean swapped = false;
                for(int j=0 ; j < arr.length - 1 ; j++){
                    if(arr[j] > arr[j+1]){
                        int temp = arr[j];
                        arr[j] = arr[j+1];
                        arr[j+1] = temp;
                        swapped = true;
                    }
                }
                if(!swapped){
                    break;
                }
            }
        }

        public static void insertionSort(int[] arr){
            for (int i = 1 ; i < arr.length ; i++ ){
                int temp = arr[i];
                int j = i - 1;
                while ( j >= 0 && arr[j] > temp){
                    arr[j+1] = arr[j];
                    j--;
                }
                arr[j+1] = temp;
            }
        }

        public static void mergeSort(int[] arr){
            mergeSortImp(arr,0, arr.length -1 );

        }

        public static void mergeSortImp(int[] arr, int start, int end){
            if(start<end){
                int mid = (start + end) /2;
                mergeSortImp(arr, start, mid);
                mergeSortImp(arr,mid+1,end);
                merge(arr, start, mid, end);

            }
        }

        public static void merge (int[] arr, int start, int mid, int end){
            int left = start;
            int right = mid+1;
            int[] temp = new int[end-start+1];
            int index = 0;

            while(left <= mid && right <= end){
                if(arr[left] < arr[right]){
                    temp[index] = arr[left];
                    index++;
                    left++;
                }
                else{
                    temp[index++] = arr[right++];
                }
            }
            while(left<=mid){
                temp[index++] = arr[left++];
            }
            while(right<=end){
                temp[index++] = arr[right++];
            }

            for(int i = 0; i < temp.length; i++){
                arr[start+i] = temp[i]; //start+1 TODO:
            }
        }

        public static void print( int[] arr){
            System.out.print("[");
            for ( int i = 0; i<arr.length ; i++){
                System.out.print(arr[i]);
                if (i != arr.length-1){
                    System.out.print(",");
                }
                else{
                    System.out.print("]");
                }

            }
        }

        public static void main(String[] args) {
            int[] data1 = new int [] {12,21,5,33,100,54};
            int[] data = new int[] { 12, 21, 5, 33, 100, 54, 43, 333, 2342 };

            System.out.println("Unsorted: "+Arrays.toString(data));
           //selectionSort(data);
           //System.out.println("Sorted (Selection): "+Arrays.toString(data));
    //        bubbleSort(data);
    //        System.out.println("Sorted (Bubble): "+Arrays.toString(data));
    //        bubbleSortImproved(data);
    //        System.out.println("Sorted (Bubble-Improved): "+Arrays.toString(data));
    //        insertionSort(data);
    //        System.out.println("Sorted (Insertion): "+Arrays.toString(data));
            mergeSort(data);
            System.out.println("Sorted (Merge): "+Arrays.toString(data));
    
            //try Arrays.sort() - quick sort is used in this
        }
        }
    

