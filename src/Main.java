import java.util.Scanner;
import java.security.SecureRandom;

//The main function
void main() {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Password generator version 1.0\n");

    int length = getLength(scanner);

    boolean numbers =  getChoice(scanner, "Include numbers? (y/n): ");

    boolean uppercase = getChoice(scanner, "Include uppercase letters? (y/n): ");

    boolean symbols = getChoice(scanner, "Include symbols? (y/n): ");

    String password = generatePassword(length, uppercase, numbers, symbols);

    System.out.println("\nGenerated Password: " + password);

    scanner.close();
}

//Function for getting desired length of password.
public static int getLength(Scanner scanner)
{
    int length = 0;

    while (length < 6 || length > 15)
    {
        System.out.print("Enter desired password length (6-15): ");
        length = scanner.nextInt();

        if (length < 6 || length > 15)
        {
            System.out.println("Length must be between 6 and 15.");
        }

    }

            return length;
}

//Function for getting choices for various prompts.
public static boolean getChoice(Scanner scanner, String prompt)
{
    while (true)
    {
        System.out.print(prompt);

        String answer = scanner.next();

        if (answer.equalsIgnoreCase("y"))
        {
            return true;
        }

        if (answer.equalsIgnoreCase("n"))
        {
            return false;
        }

        System.out.println("Please enter y or n.");
    }
}

/*Function for generating the password based on desired inputs. Uses random
*/
public static String generatePassword(int length,
                                      boolean useUppercase,
                                      boolean useNumbers,
                                      boolean useSymbols)
{
    String lowercase = "abcdefghijklmnopqrstuvwxyz";
    String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    String numbers = "0123456789";
    String symbols = "!@#$%^&*";

    //Creates duplicate of String lowercase to use as base for password.
    String characterPool = lowercase;

    /*The following if statements add the respective strings to lowercase if
    they were chosen to be included in the password.*/
    if (useUppercase)
    {
        characterPool += uppercase;
    }

    if (useNumbers)
    {
        characterPool += numbers;
    }

    if (useSymbols)
    {
        characterPool += symbols;
    }

    /*Generates secure random numbers for password creation and stores password
    as it is being built.*/
    SecureRandom random = new SecureRandom();
    StringBuilder password = new StringBuilder();

    for (int i = 0; i < length; i++)
    {
        int randomIndex = random.nextInt(characterPool.length());
        password.append(characterPool.charAt(randomIndex));
    }

    return password.toString();
}