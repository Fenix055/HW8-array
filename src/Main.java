public class Main {
    public static void main(String[] args) {
        /// Task 1
        byte[] arr1 = new byte[]{1, 2, 3};
        float[] arr2 = new float[]{1.57f, 7.654f, 9.986f};
        boolean[] arr3 = {false, true};

        /// Task 2
        for (byte i = 0; i < arr1.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(arr1[i]);
        }
        System.out.println();

        for (byte i = 0; i < arr2.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(arr2[i]);
        }
        System.out.println();

        for (byte i = 0; i < arr3.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(arr3[i]);
        }
        System.out.println();

        /// Task 3
        for (byte i = (byte) (arr1.length - 1); i >= 0; i--) {
            if (i < arr1.length - 1) {
                System.out.print(", ");
            }
            System.out.print(arr1[i]);
        }
        System.out.println();

        for (byte i = (byte) (arr2.length - 1); i >= 0; i--) {
            if (i < arr2.length - 1) {
                System.out.print(", ");
            }
            System.out.print(arr2[i]);
        }
        System.out.println();

        for (byte i = (byte) (arr3.length - 1); i >= 0; i--) {
            if (i < arr3.length - 1) {
                System.out.print(", ");
            }
            System.out.print(arr3[i]);
        }
        System.out.println();

        /// Task 4
        for (byte i = 0; i < arr1.length; i++) {
            if (arr1[i] % 2 == 1) {
                arr1[i]++;
            }
            System.out.print(arr1[i] + " ");
        }
    }
}