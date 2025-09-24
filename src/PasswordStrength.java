import java.util.Scanner;

public class PasswordStrength {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Password:");
        String password=sc.nextLine();
        int score=0;
        if (password.length()>=8) score+=2;
        if (password.matches(".*[A-Z].*")) score+=2;
        if (password.matches(".*[a-z].*")) score+=2;
        if (password.matches(".*[0-9].*")) score+=2;
        if (password.matches(".*[^A-za-z0-9].*")) score+=2;

        System.out.println("Checking Strength of password ");

        if (score<=4) System.out.println("Weak password");
        else if (score<=6) System.out.println("Medium Strength password");
        else if(score<=8) System.out.println("Strong password");
        else System.out.println("Very Strong password");

        System.out.println("Giving suggestion based on strenght of password");
        if (password.length()<8) System.out.println("Use atleast 8 characters");
        if (!password.matches(".*[A-Z].*")) System.out.println("Use atleast one uppercase.");
        if (!password.matches(".*[a-z].*")) System.out.println("Use atleast one lowercase.");
        if (!password.matches(".*[^A-Za-z0-9].*")) System.out.println("Use atleast one special character");

        sc.close();
    }
}
