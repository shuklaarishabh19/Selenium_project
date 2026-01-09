package practice.pA;

public class FirstUniqueInString {

    public static void main(String[] args) {
        String input = "Selenium";
        int len= input.length();

        int[] arr = new int[256];
        for(int i=0;i<len;i++){
            arr[input.charAt(i)]++;
        }

        for(int i=0;i<len;i++){
            if (arr[input.charAt(i)]==1){
                System.out.println(input.charAt(i));
                return;
            }

        }
    }
}
