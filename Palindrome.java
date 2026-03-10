public class Palindrome{
    public static void main(String[] args) {
        String s = "Radha";
        String rev = new StringBuilder(s).reverse().toString();
        if(s.equals(rev))
        {
            System.out.println("The given string is a palindrome:");
        }
        else
        {
            System.out.println("The give string is not a palindrome:");
        }
    }
}