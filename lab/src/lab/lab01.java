package lab;

import java.util.Scanner;


public class lab01{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();
        int[] array = new int[size];


       for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            array[i] = scanner.nextInt();
        }


        System.out.print("The elements in the array are: ");
        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + " ");
        }
       
        int[] newArray = searchAll(5,array);


       if(newArray != null) {
            System.out.println("found at:");
            for(int i = 0; i < newArray.length; i++) {
                System.out.println(newArray[i]);
            }
        }
        else {
            System.out.println("not found");
        }
        scanner.close();      
    }
    public static int[] searchAll(int value,int[] array) {
       
        boolean found = false;
        int[] array2 = new int[array.length];
        for(int i = 0;i < array.length;i++){
            if(array[i] == value){
                array2[i] = i;
                found = true;
            } else {
                array2[i] = -1;
            }
        }
        if(found) {
            return array2;
        }
     return null;
    }


}
