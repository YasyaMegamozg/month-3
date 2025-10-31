package junit;

public class CheckOfElements {
    public static boolean elements(int[] arr) {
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
        return hasOne && hasTwo;
    }

}
