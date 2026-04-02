import java.util.Random;
import java.util.Scanner;

public class ArrayTesting {

    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        Random rnd = new Random();

        int[] dataPoints = new int[30]; // 1a

        for (int i = 0; i < dataPoints.length; i++) { // 1b
            dataPoints[i] = rnd.nextInt(50) + 1;
        }

        for (int i = 0; i < dataPoints.length; i++) { // 1c
            System.out.print(dataPoints[i] + " | ");
        }

        int sum = 0; // 1d
        for (int i = 0; i < dataPoints.length; i++) {
            sum = sum + dataPoints[i];
        }

        System.out.println();

        double average = (double) sum / dataPoints.length; // display for part 1
        System.out.println("\nThe calculated sum of the random array dataPoints is: " + sum);
        System.out.println("\nThe calculated average of the random array dataPoints is: " + average);

        int input = SafeInput.getRangedInt(in, "Please enter an integer", 1, 50); // part 2
        int count = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == input) {
                count = count + 1;
            }
        }
        System.out.println("The integer " + input + " was found " + count + " times in the given array.");

        int value = SafeInput.getRangedInt(in, "Please enter an integer to look for", 1, 20);
        int position = -1;

        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == value) {
                position = i;
                break;
            }
    }
        if (position != -1) {
            System.out.println("The integer " + value + " was located at array index " + position);

        } else {
            System.out.println("The integer " + value + " could not be located in the array.");
        }
    }

}