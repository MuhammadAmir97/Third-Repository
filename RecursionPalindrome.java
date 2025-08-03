//palindrome number vo number hota hai jo dono taraf se dekhne pr same number hota hai

public class RecursionPalindrome
 {
    int number = 121, rem, reverse = 0;
int temp=number;

    public  int getRecursionPalindrome(int number, int reverse) 
{
        if (number == 0)
            return reverse;
        rem = number% 10;
        reverse= (reverse*10) + rem;
        return getRecursionPalindrome(number / 10, reverse);

    }

    public static void main(String[] args) {
RecursionPalindrome p=new RecursionPalindrome(); 

        int result = p.getRecursionPalindrome(p.number, p.reverse);
        if (result == p.number)                                                                                       //ya if(result==temp);
	{
            System.out.println("It is a palindrome Number");
        } else {
            System.out.println("it is not Palindrome Number");
        }

    }

}
