package arraysAndStrings;

public class CheckIfPalindrome {

    public boolean checkIfPalindromeString(String palindromes) {

        int left =0;
        int right = palindromes.length()-1;

        while(left < right){
            if (palindromes.charAt(left) != palindromes.charAt(right)){
                return false;
            }
            left++;
            right--;
            }
        return true;
        }
}
