package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Arrayss arr= new Arrayss();
        int []numbers={7,2,3,12,6,7,1};
        arr.shift_left_delete(numbers,1);
        arr.traversal(numbers);
     //   Arrays.sort(numbers);
//      arr.traversal(numbers);
//        int result= arr.binarySearch(numbers,9,0,numbers.length-1);
//
//        if(result!=-1)
//        System.out.println("Value found at index:"+result);
//        else
//            System.out.println("Value not found");
        //arr.traversal(numbers);

        //numbers[3]=9;
//        int []numbers2=new int[4];
//        arr.input(numbers2);
       // arr.update(numbers,9,9);
        //arr.delete(numbers,4);


       // arr.Reverse_traversal(numbers);



        //System.out.println(Arrays.toString(numbers));

//
//        for(int e:numbers)
//            System.out.println(e);
    }
}
