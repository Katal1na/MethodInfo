package app;
    public class ArrayUtils {

    @MethodInfo(
            name = "sumArray",
            returnType = "int",
            description = "Calculates sum of array elements"
    )
    @Author(firstName = "Kateryna", lastName = "Li")
    public static int sumArray(int[] array) {
        int sum = 0;
        for (int num : array) {
            sum += num;
        }
        return sum;
    }

    @MethodInfo(
            name = "findMax",
            returnType = "int",
            description = "Finds maximum element in array"
    )
    @Author(firstName = "Kateryna", lastName = "Li")
    public static int findMax(int[] array) {
        int max = array[0];
        for (int num : array) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }
}