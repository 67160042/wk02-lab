package lab;
public class lab02 {
    public static void main(String[] args) {
     int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};  


        System.out.println("Original array:");
        printArray(array);


        System.out.println("Array after changing index 4 to 500:");
        array = change(4, 500, array);
        printArray(array);


    }
    public static int[] change(int index, int value, int[] array){


        array[index] = value;


        return array;
    }
    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
}





