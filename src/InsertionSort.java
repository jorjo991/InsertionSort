import java.util.Arrays;

public class InsertionSort {

    // here is my solution dor this sort. This is not best one , but works fine.

    public  static void insert(double [] arr, double number , int size){
        for( int i= 0; i< size+1; i++){
            if(i==size) {
                arr[i]=number;
                break;
            }
            if(number<=arr[i]){
                for( int j=size-1; j>=i; j--){
                    arr[j+1]=arr[j];
                }
                arr[i]=number;
                break;
            }
        }
    }

    public  static void insertionSort(double [] arr){

        double [] currentArr= new double[arr.length];
        int size=0;
        for (double v : arr) {
            insert(currentArr, v, size);
            size++;
        }
        System.arraycopy(currentArr, 0, arr, 0, currentArr.length);


    }



    public static void main(String[] args) {

        double [] arr = new double[7]; //1,4,6,9,,12,14,0
        arr[0]=1;
        arr[1]=3;
        arr[2]=-1;
        arr[3]=10;
        arr[4]=3;
        arr[5]=8;
        double [ ] arr1= { 10,-2,5,0,4};


        System.out.println(Arrays.toString(arr1));

    }
}
