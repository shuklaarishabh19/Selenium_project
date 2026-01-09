package practice.pB.other;

public class MoveZerosToEnd {

    public static void main(String[] args) {
        MoveZerosToEnd obj = new MoveZerosToEnd();
        int[] arr = {2, 7, 0, 9, 0, 6, 5, 4, 0, 1, 0};
        obj.moveZerosToEnd(arr);
    }


    public void moveZerosToEnd(int[] array) {

        int len = array.length;
        int i = 0;
        while (array[i] != 0) {
            i++;
        }
        int j = i + 1;
        while (j < len) {
            if (array[i] == 0 && array[j] != 0) {
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;

                i++;
                j++;
            } else if (array[i] != 0) {
                while (array[i] != 0) {
                    i++;
                }
            } else {
                while (j < len && array[j] == 0) {
                    j++;
                }
            }
        }

        for (int x : array) {
            System.out.print(x + " ");
        }


//        WebDriver driver = new ChromeDriver();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

}
