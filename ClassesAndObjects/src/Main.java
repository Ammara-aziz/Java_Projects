import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array (n): ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter an integer.");
            return;
        }
        int n = sc.nextInt();

        sc.nextLine(); // consume newline

        // Step 2: Read array elements
        String[] parts = sc.nextLine().split(" ");
        int[] arr = new int[n];
        System.out.print("Enter " + n + " integers: ");
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(parts[i]);
        }

        // Step 3: Compute total sum
        int totalSum = 0;
        for (int num : arr) {
            totalSum += num;
        }

        // Step 4: Traverse and check equilibrium
        int leftSum = 0;
        for (int i = 0; i < n; i++) {
            int rightSum = totalSum - leftSum - arr[i];
            if (leftSum == rightSum) {
                System.out.println(i); // equilibrium index
                return;
            }
            leftSum += arr[i];
        }

        // Step 5: If no equilibrium index found
        System.out.println(-1);
    }
}
