import arraysAndStrings.CheckIfPalindrome;

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    CheckIfPalindrome checkIfPalindrome = new CheckIfPalindrome();

    System.out.println("racecar is a palindrome " + checkIfPalindrome.checkIfPalindromeString("racecar"));
    System.out.println("racecar is a palindrome " + checkIfPalindrome.checkIfPalindromeString("racescar"));

}
