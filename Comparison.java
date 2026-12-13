import java.util.Scanner;

public class Comparison {
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter value for num1 ");
        int num1 = obj.nextInt();
        System.out.print("Enter value for num2 ");
        int num2 = obj.nextInt();
        System.out.print("Enter value for num3 ");
        int num3 = obj.nextInt();

        // Case 1: All three numbers are equal
        if (num1 == num2 && num2 == num3)
            System.out.print("All numbers are equal ");
            // Case 2: num1 and num2 are equal and greatest
        else if (num1 == num2 && num1 > num3) {
            System.out.println(num1 + " is greatest and num1 and num2 are equal");
        }
        // Case 3: num1 and num3 are equal and greatest
        else if (num1 == num3 && num1 > num2) {
            System.out.print(num1 + " is greatest and num1 and num2 are equal");
        }
        // Case 4: num2 and num3 are equal and greatest
        else if (num2 == num3 && num2 > num1) {
            System.out.print(num2 + " is greatest and num2 and num3 are equal");
        }
        // Case 5: num1 is the greatest number
        else if (num1 >= num2 && num1 >= num3) {
            System.out.println(num1 +" is greatest ");
// Check if num2 and num3 are equal
            if (num2 == num3) {
                System.out.println("num2 and num3 are equal");
            }
        }
        // Case 6: num2 is the greatest number
        else if (num2 >= num1 && num2 >= num3){
            System.out.println(num2 +" is greatest");
            // Check if num1 and num3 are equal
            if (num1 == num3){
                System.out.println("num1 and num3 are equal");
            }
        }
        // Case 7: num3 is the greatest number
        else {
            System.out.println("num3 is greatest");
            // Check if num3 is equal to num1
            if (num3 == num1) {
                System.out.println("num3 is equal to num1");
            }
            // Check if num3 is equal to num2
            if (num3 == num2){
                System.out.println("num3 is equal to num2");
            }
        }

    }
}
