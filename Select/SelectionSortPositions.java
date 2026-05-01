import java.util.Scanner;

public class SelectionSortPositions {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Get the size of the array
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        
        int[] a = new int[n];
        
        // 2. Fill the array with user input
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
        }

        // 3. For each element, find how many elements are smaller than it.
        // This count represents its index in a sorted array.
        for (int i = 0; i < n; i++) {
            int targetPosition = 0;
            
            for (int j = 0; j < n; j++) {
                if (a[j] < a[i]) {
                    targetPosition++;
                }
            }
            
            // Print the position followed by a space
            System.out.print(targetPosition + " ");
        }
        
        scanner.close();
    }
}
