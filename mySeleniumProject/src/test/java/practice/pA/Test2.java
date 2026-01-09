package practice.pA;

// Update array index value with multiplication of rest index values
public class Test2 {

    public static void main(String[] args) {
        int[] arr ={1,2,3,4};
        int len=arr.length;
        int overallProduct = 1;

        for(int i=0;i<len;i++){
            overallProduct*=arr[i];
        }

        for (int i=0;i<len;i++){
            arr[i]=overallProduct/arr[i];
        }
        for (int i=0;i<len;i++){
            System.out.println(arr[i]);
        }


    }
}
