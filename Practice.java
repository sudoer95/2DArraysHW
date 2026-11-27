import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Task 1
        System.out.print("\n");
        int[] arr1 = {4,7,9,2,5,8,1,6};
        System.out.print(arr1[0] + " " + arr1[2] + " " + arr1[4] + " " + arr1[6] + " ");

        //Task 2
        System.out.print("\n");
        int[] arr2 = {3,-2,0,7,-4,5};
        int sum = 0;
        for(int i : arr2) sum += i > 0 ? i : 0;
        System.out.print("\nSum: " + sum);

        //Task 3
        System.out.print("\n");
        System.out.print("\nEnter 8 integers: ");
        int[] arr3 = new int[8];
        int count = 0;
        for(int i = 0; i < arr3.length; i++) {
            arr3[i] = scan.nextInt();
            if(arr3[i] >= 10 && arr3[i] <= 20) count++;
        }
        System.out.print("\nCount: " + count);

        // Task 4
        System.out.print("\n");
        int[] arr4 = {8,3,5,3,9,2,6};
        int smallest = arr4[0];
        int index = 0;
        for(int i = 0; i < arr4.length; i++){
            if(arr4[i] < smallest){
                if(arr4[i] != smallest){
                    index = i;
                }
                smallest = arr4[i];
            }
        }
        System.out.print("\nSmallest: " + smallest + " First occurence: " + index);

        // Task 5
        System.out.print("\n");
        int[] arr5 = {1,4,-2,0,8,3};
        System.out.print("\nIncreased: ");
        for(int i = 0; i < arr5.length; i++){
            arr5[i] += 5;
            System.out.print(arr5[i] + " ");
        }

        // Task 6
        System.out.print("\n");
        int[] arr6 = {6,9,3,8,6,10,2,7};
        int counter = 0;
        for(int i : arr6) if(i > arr6[0]) counter++;
        System.out.print("\nCount: " + counter);

        // Task 7
        System.out.print("\n");
        int[] arr7 = {3,8,5,2,7,4,9,6};
        int evencount = 0;
        for(int i : arr7) if(i % 2 == 0) evencount++;
        int[] arr7even = new int[evencount];
        int incr = 0;

        for(int i : arr7){
            if(i % 2 == 0){
                arr7even[incr] = i;
                incr++;
            }
        }
        
        for(int i : arr7even) System.out.print(i + " ");
        

        // Task 8
        System.out.print("\n");
        int[] arr8 ={18,20,22,19,21,24,16};
        float average = 0;
        int count8 = 0;

        for(int i : arr8) average += i;
        average /= arr8.length;
        for(int i : arr8) if(i > average) count8++;
        System.out.print("\nAverage: " + average + "; above: " + count8);

        // Task 9
        System.out.print("\n");
        int[][] arr9 = {{1,2,3},{4,5,6}};
        for(int i = 0; i < arr9.length; i++){
            for(int j = 0; j < arr9[i].length; j++){
                System.out.print(arr9[i][j] + " ");
            }
            System.out.print("\n");
        }        

        // Task 10
        System.out.print("\n");
        int[][] arr10 = {{0,2,3},{4,0,6},{0,8,0}};
        int count10 = 0;
        for(int i = 0; i < arr10.length; i++){
            for(int j = 0; j < arr10[i].length; j++){
                if(arr10[i][j] == 0) count10++;
            }
        }    
        System.out.print("\nZeros: " + count10);    
        

        scan.close();
    }
}
