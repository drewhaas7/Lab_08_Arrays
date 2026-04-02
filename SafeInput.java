import java.util.Scanner;
public class SafeInput {

    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";  // Set this to zero length. Loop runs until it isn’t
        do
        {
            System.out.print("\n" +prompt + ": "); // show prompt add space
            retString = pipe.nextLine();
        }while(retString.length() == 0);

        return retString;

    }

    public static int getInt(Scanner pipe, String prompt)
    {
        int input = 0;
        boolean done = false;
        String badInput = "";

        while (done == false)
        {
            System.out.print("\n" + prompt + ": ");

            if (pipe.hasNextInt())
            {
                input = pipe.nextInt();
                pipe.nextLine();
                done = true;
            }
            else
            {
                badInput = pipe.nextLine();
                System.out.println("Invalid Input. You entered " + badInput + ". Please enter a valid input.");
            }
        }
        return input;
    }

    public static double getDouble(Scanner pipe, String prompt)
    {
        double input  = 0;
        boolean done = false;
        String badInput = "";

        while (done == false)
        {
            System.out.print("\n" + prompt + ": ");

            if (pipe.hasNextDouble())
            {
                input = pipe.nextDouble();
                pipe.nextLine();
                done = true;
            }
            else
            {
                badInput = pipe.nextLine();
                System.out.println("Invalid Double Input. You entered " + badInput + ". Please enter a valid DOUBLE input.");
            }
        }

        return input;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int input = 0;
        boolean done = false;
        String badInput = "";

        while (done == false)
        {
            System.out.print("\n" + prompt + " (" + low + "-" + high + "): ");

            if (pipe.hasNextInt())
            {
                input = pipe.nextInt();
                pipe.nextLine();

                if (input >= low && input <= high)
                {
                    done = true;
                }
                else // checks if range is valid
                {
                    System.out.println("Invalid Input. The range is (" + low + "-" + high + ") You entered " + input + ".");
                }
            }
            else // checks if the input is actually an integer
            {
                badInput = pipe.nextLine();
                System.out.println("Invalid Input. You entered " + badInput + ". You must enter an integer.");
            }
        }
        return input;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) // same method as RangedInt with double function replacing the integer
    {
        double input = 0;
        boolean done = false;
        String badInput = "";

        while (done == false)
        {
            System.out.print("\n" + prompt + " (" + low + "-" + high + "): ");

            if (pipe.hasNextDouble())
            {
                input = pipe.nextDouble();
                pipe.nextLine();

                if (input >= low && input <= high)
                {
                    done = true;
                }
                else // checks if range is valid
                {
                    System.out.println("Invalid Input. The range is (" + low + "-" + high + ") You entered " + input + ".");
                }
            }
            else // checks if the input is actually an integer
            {
                badInput = pipe.nextLine();
                System.out.println("Invalid Input. You entered " + badInput + ". You must enter an integer.");
            }
        }
        return input;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        boolean result = false;
        boolean done = false;
        String input = "";

        while (done == false)
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            input = pipe.nextLine();

            if (input.equalsIgnoreCase("Y") || input.equalsIgnoreCase("Yes"))
            {
                result = true;
                done = true;
            }

            else if (input.equalsIgnoreCase("N") || input.equalsIgnoreCase("No"))
            {
                result = false;
                done = true;
            }
            else
            {
                System.out.println("Invalid Input. Please enter [Y/N] instead of " + input + ".");
            }
        }
        return result;
    }

    public static String getRegExString(Scanner pipe, String prompt, String regExPattern) // from professor wulf video
    {
        String value = "";
        boolean gotAValue = false;

        do
        {
            // show the prompt
            System.out.print(prompt + ": ");
            // input the data
            value = pipe.nextLine();
            // test to see if it is correct
            if(value.matches(regExPattern))
            {
                // We have a match this String passes!
                gotAValue = true;
            }
            else
            {
                System.out.println("\nInvalid input: " + value);
            }

        }while(!gotAValue);

        return value;
    }

}

