package practice.pB.other;

/*    Problem: Find the Culprit Character to Make a String Palindrome
      You are given a string s. Your task is to determine whether it is possible to
      make the string a palindrome by removing at most one character.
      If possible, return the index of the character whose removal will
      make the string a palindrome. If the string is already a palindrome, return -1.
      If it's not possible to make it a palindrome by removing just one character, return -2. */
public class FindCulpritToMakePalindrome {

    public static void main(String[] args) {
        FindCulpritToMakePalindrome obj = new FindCulpritToMakePalindrome();
        String input = "abcbxyzyxbcba";
        int culpritIndx = obj.findCulpritToMakePalindrome(input);

        System.out.println("culpritIndx is: " + culpritIndx);
        if (culpritIndx >= 0) {
            System.out.println("culpritIndx character is: " + input.charAt(culpritIndx));
        }
    }

    private int findCulpritToMakePalindrome(String input) {
        int s = 0;
        int e = input.length() - 1;
        char[] str = input.toCharArray();

        int ans = -1;

        while (s < e) {
            if (str[s] == str[e]) {
                s++;
                e--;
            } else {
                if (str[s] == str[e - 1]) {
                    ans = e;
                    e--;
                } else if (str[s + 1] == str[e]) {
                    ans = s;
                    s++;
                } else {
                    return -2;
                }
            }
        }
        return ans;
    }


}
