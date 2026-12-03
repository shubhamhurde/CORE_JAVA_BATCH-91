//Exception handling assignment

import java.util.Scanner;

class InvalidEmailException extends Exception
{
    InvalidEmailException(String msg)
    {
        super(msg);
    }
}

class InvalidPasswordException extends Exception
{
    InvalidPasswordException(String msg)
    {
        super(msg);
    }
}

class InvalidAgeException extends Exception
{
    InvalidAgeException(String msg)
    {
        super(msg);
    }
}

class UserValidation
{
    void checkEmail(String email) throws InvalidEmailException
    {
        if (!email.matches("^[A-Za-z0-9._%+-]+@(gmail\\.com|hotmail\\.com|outlook\\.com)$"))
        {
            throw new InvalidEmailException("Invalid email!");
        }
    }

    void checkPassword(String password) throws InvalidPasswordException
    {
        if (password.length() < 8 || password.length() > 15)
            throw new InvalidPasswordException("Password must contain 8 to 15 characters!");

        if (!password.matches(".*[A-Z].*"))
            throw new InvalidPasswordException("Password must contain an uppercase letter!");

        if (!password.matches(".*[a-z].*"))
            throw new InvalidPasswordException("Password must contain a lowercase letter!");

        if (!password.matches(".*[0-9].*"))
            throw new InvalidPasswordException("Password must contain a digit!");

        if (!password.matches(".*[^A-Za-z0-9].*"))
            throw new InvalidPasswordException("Password must contain a special character!");
    }

    void checkAge(int age) throws InvalidAgeException
    {
        if (age < 5)
            throw new InvalidAgeException("Age must be at least 5!");
    }
}

class MainClass
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        UserValidation u = new UserValidation();

        try
        {
            System.out.print("Enter email: ");
            String email = sc.nextLine();

            u.checkEmail(email);

            System.out.print("Enter password: ");
            String password = sc.nextLine();

            u.checkPassword(password);

            System.out.print("Enter age: ");
            int age = sc.nextInt();

            u.checkAge(age);

            System.out.println("All details are valid.");
        }
        catch (InvalidEmailException | InvalidPasswordException | InvalidAgeException e)
        {
            System.out.println(e.getMessage());
        }
        catch (java.util.InputMismatchException e)
        {
            System.out.println("Age must be a valid number!");
        }
        finally
        {
            sc.close();
        }
    }
}
