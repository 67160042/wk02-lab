package lab;
public class lab03 {
    public static void main(String[] args) {
     int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};  


        System.out.println("Original array:");
        printArray(array);


        System.out.println("Array after swap index:");
        array = swap(4, 5, array);
        printArray(array);


    }
    public static int[] swap(int index1, int index2, int[] array) {
        int temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
        return array;
    }
    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
}





