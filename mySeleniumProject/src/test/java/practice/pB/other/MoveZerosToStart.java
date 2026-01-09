package practice.pB.other;

public class MoveZerosToStart {

    public static void main(String[] args) {
        MoveZerosToStart obj = new MoveZerosToStart();
        int[] arr = {2, 7, 0, 9, 0, 6, 5, 4, 0, 1, 0};
        obj.moveZerosToStart(arr);
    }


    public void moveZerosToStart(int[] array) {

        int len = array.length;
        int i = len - 1;
        while (i >= 0 && array[i] != 0) {
            i--;
        }
        int j = i - 1;
        while (j >= 0) {
            if (array[i] == 0 && array[j] != 0) {
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            } else {
                if (array[j] == 0) {
                    while (j >= 0 && array[j] == 0) {
                        j--;
                    }
                } else if (array[i] != 0) {
                    while (i >= 0 && array[i] != 0) {
                        i--;
                    }
                }
            }
        }

        for (int x : array) {
            System.out.print(x + " ");
        }


    }

}
