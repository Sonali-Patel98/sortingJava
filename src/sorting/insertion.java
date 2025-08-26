package sorting;
import java.util.*;
public class insertion {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr={20,10,5,7,30,25};
        insertionSort(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }

     static void insertionSort(int[] arr){
        for(int j=1;j<arr.length;j++){
            int key=arr[j];
            int i=j-1;
            while(i>=0 && arr[i]>key){
                arr[i+1]=arr[i];
                i=i-1;
                arr[i+1]=key;
            }
        }
    }
}
