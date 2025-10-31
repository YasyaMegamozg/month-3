package junit;


import java.util.Arrays;

public class ArrayOfOneAndTwo {
    public static int[] elements(int[] arr) {
        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                index = i;
            }
        }
        if (index == -1) {
            throw new RuntimeException("Массив не содержит единиц");
        }
        return Arrays.copyOfRange(arr, index + 1, arr.length);
    }

    public static boolean checkOfElements(int[] arr) {
        boolean hasOne = false;
        boolean hasTwo = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                hasOne = true;
            } else if (arr[i] == 2) {
                hasTwo = true;
            } else {
                return false;
            }
        }
        return hasOne&&hasTwo;
    }


    public static void main(String[] args) {
//        System.out.println(Arrays.toString(elements(new int[]{1, 2, 3, 1, 2, 2})));
//        System.out.println(Arrays.toString(elements(new int[]{1, 2, 3})));
//        System.out.println(Arrays.toString(elements(new int[]{2, 2, 2, 2})));

//
    }

}
