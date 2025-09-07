public class TowersOfHanoi {
    
    // int disks;
    // String source;
    // String aux;
    // String des;

    static void TowersOfHanoi( int disks, String source, String aux, String des ) {
        if(disks != 0){
            if(disks == 1){
                System.out.println("Move disk from " + source + " to " + des);
            }
            else{
            TowersOfHanoi(disks-1, source, des, aux);// change the destination to aux
            System.out.println("Move disk from " + source + " to " + des); 
            TowersOfHanoi(disks-1, aux, source, des); // from aux to destination 
        }
    }
    }



public static void main(String[] args){
    TowersOfHanoi(3,"A","B","C");
}

}