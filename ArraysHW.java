import java.util.Scanner;

public class ArraysHW {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Task 11
        int[] arr11 = {2,4,6,8,1,3,5,7};
        int sum = 0;
        System.out.print("\nArray: ");
        for(int i = 0; i < arr11.length; i++){
            System.out.print(arr11[i] + " ");
            if(i % 2 != 0) sum += arr11[i];
        }
        System.out.print("\nSum: " + sum);

        // Task 12
        int[] arr12 = new int[10];
        int count = 0;
        System.out.print("\n\nEnter 10 integers: ");
        for(int i = 0; i < arr12.length; i++){
            arr12[i] = scan.nextInt();
            if(arr12[i] % 3 == 0) count++;
        }
        System.out.print("Array: ");
        for(int i = 0; i < arr12.length; i++) System.out.print(arr12[i] + " ");
        System.out.print("\nCount: " + count);

        // Task 13
        int[] arr13 = {5,2,8,2,7,9,1,6};
        System.out.print("\n\nArray: ");
        for(int i = 0; i < arr13.length; i++) System.out.print(arr13[i] + " ");
        System.out.print("\nEnter value to search: ");
        int value = scan.nextInt();
        int index = -1;
        for(int i = 0; i < arr13.length; i++){
            if(arr13[i] == value){
                index = i;
                break;
            }
        }
        if(index != -1){
            System.out.print("Index: " + index);
        }else{
            System.out.print("Not found");
        }

        // Task 14
        int[] arr14 = {4,12,7,20,3,15,8};
        System.out.print("\n\nArray: ");
        for(int i = 0; i < arr14.length; i++) System.out.print(arr14[i] + " ");
        System.out.print("\nEnter limit: ");
        int limit = scan.nextInt();
        for(int i = 0; i < arr14.length; i++){
            if(arr14[i] > limit) arr14[i] = limit;
        }
        System.out.print("Updated: ");
        for(int i = 0; i < arr14.length; i++) System.out.print(arr14[i] + " ");

        // Task 15
        int[] arr15 = {10,20,15,5,25};
        int total = 0;
        System.out.print("\n\nPrices: ");
        for(int i = 0; i < arr15.length; i++){
            System.out.print(arr15[i] + " ");
            total += arr15[i];
        }
        double average = (double) total / arr15.length;
        System.out.print("\nTotal: " + total);
        System.out.print("\nAverage: " + average);

        // Task 16
        int[] arr16 = new int[6];
        int passed = 0;
        System.out.print("\n\nEnter 6 scores: ");
        for(int i = 0; i < arr16.length; i++){
            arr16[i] = scan.nextInt();
            if(arr16[i] >= 60) passed++;
        }
        System.out.print("Scores: ");
        for(int i = 0; i < arr16.length; i++) System.out.print(arr16[i] + " ");
        System.out.print("\nPassed: " + passed);

        // Task 17
        int[] arr17 = {1,3,5,2,4,6};
        int[] doubled = new int[6];
        System.out.print("\n\nOriginal: ");
        for(int i = 0; i < arr17.length; i++){
            System.out.print(arr17[i] + " ");
            doubled[i] = arr17[i] * 2;
        }
        System.out.print("\nDoubled: ");
        for(int i = 0; i < doubled.length; i++) System.out.print(doubled[i] + " ");

        // Task 18
        int[] arr18a = {1,2,3,4,5,6};
        int[] arr18b = {1,8,3,9,5,0};
        int matches = 0;
        System.out.print("\n\nFirst array: ");
        for(int i = 0; i < arr18a.length; i++) System.out.print(arr18a[i] + " ");
        System.out.print("\nSecond array: ");
        for(int i = 0; i < arr18b.length; i++){
            System.out.print(arr18b[i] + " ");
            if(arr18a[i] == arr18b[i]) matches++;
        }
        System.out.print("\nMatches: " + matches);

        // Task 19
        int[][] matrix19 = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        System.out.print("\n\nMatrix:");
        for(int i = 0; i < matrix19.length; i++){
            int rowSum = 0;
            System.out.print("\n");
            for(int j = 0; j < matrix19[i].length; j++){
                System.out.print(matrix19[i][j] + " ");
                rowSum += matrix19[i][j];
            }
            System.out.print(" Sum: " + rowSum);
        }

        // Task 20
        int[][] matrix20 = {
            {2,8,3,1},
            {9,4,6,5},
            {7,0,11,2}
        };
        System.out.print("\n\nMatrix:");
        for(int i = 0; i < matrix20.length; i++){
            int largest = matrix20[i][0];
            System.out.print("\n");
            for(int j = 0; j < matrix20[i].length; j++){
                System.out.print(matrix20[i][j] + " ");
                if(matrix20[i][j] > largest) largest = matrix20[i][j];
            }
            System.out.print(" Largest: " + largest);
        }

        scan.close();
    }
}
