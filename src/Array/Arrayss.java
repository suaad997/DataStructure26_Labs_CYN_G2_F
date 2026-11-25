package Array;

import java.util.Scanner;

public class Arrayss {
    Scanner scanner =new Scanner(System.in);

    public void traversal(int []a){
        for(int i=0; i<a.length;i++)
         System.out.println("Index["+i+"]="+a[i]);
    }

    public void Reverse_traversal(int []a){
        for(int i=a.length-1; i>=0;i--)
            System.out.println("Index["+i+"]="+a[i]);
    }
    public void input(int[]a){
        System.out.println("Enter "+a.length+" elements");
        for(int i=0; i<a.length;i++)
            a[i]=scanner.nextInt();
    }
    public void update(int []a, int index, int nvalue){
            if(index <0 || index >=a.length)
                System.out.println("Index not found");
            else{
                a[index]=nvalue;
            }
    }

    public void delete(int []a, int index){
        if(index <0 || index >=a.length)
            System.out.println("Index not found");
        else{
            a[index]=0;
        }

    }  //a{1,3,5,6,-45677777}  d=1
    public void shift_left_delete(int []a, int index){
        if(index <0 || index >=a.length)
            System.out.println("Index not found");
        else{
           for(int i=index ; i<a.length-1; i++){    //i=4
               a[i]=a[i+1];

           }
           a[a.length-1]=Integer.MIN_VALUE;
        }

    }


    public int linearSearch(int []a, int svalue){
        for(int i=0; i<a.length;i++){
            if(svalue==a[i])
                return i;
        }
        return -1;
    }

    //a={2,5,7,8,12,15,19}   s=15           f=4 l=6
    public int binarySearch(int []a  , int svalue, int findex, int lindex){
      while(findex<=lindex){
        int mid=(findex+lindex)/2; //5
        if(svalue==a[mid])
            return mid;
        if(svalue>a[mid])
            findex=mid+1;  //4
        if(svalue<a[mid])
            lindex=mid-1;
      }

    return -1;
    }













}
