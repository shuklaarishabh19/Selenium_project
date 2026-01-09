package practice.pB.other;

public class MergeSortedArray {

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 5, 6};
        int[] arr2 = {4, 7};
        MergeSortedArray obj = new MergeSortedArray();
        obj.mergeSortedArray(arr1, arr2);

    }

    public void mergeSortedArray(int[] arr1, int[] arr2) {
        int len1 = arr1.length;
        int len2 = arr2.length;
        int i = 0;
        int j = 0;

        int[] ans = new int[len1 + len2];
        int k = 0;

        while (i < len1 && j < len2) {

            if (arr1[i] < arr2[j]) {
                ans[k++] = arr1[i];
                i++;
            } else {
                ans[k++] = arr2[j];
                j++;
            }
        }
        while (i < len1) {

            ans[k++] = arr1[i];
            i++;
        }
        while (j < len2) {

            ans[k++] = arr2[j];
            j++;
        }

        for (int x : ans) {
            System.out.print(x + " ");
        }
    }
}
