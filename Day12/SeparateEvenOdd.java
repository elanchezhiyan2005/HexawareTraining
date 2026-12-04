public class SeparateEvenOdd {
    public static void main(String[] args) {
        int[] arr = {11, 20, 15, 8, 7, 12, 9};

        int[] result = new int[arr.length];
        int index = 0;

        for (int num : arr) {
            if (num % 2 == 0) {
                result[index++] = num;
            }
        }

        for (int num : arr) {
            if (num % 2 != 0) {
                result[index++] = num;
            }
        }

        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
