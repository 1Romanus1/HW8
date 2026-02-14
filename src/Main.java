  import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        int[] inputArray1 = {30000, 45000, 37500, 42800, 32000};
        float[] outputArray1 = new float[4];
        int sum = 0;
        int min = inputArray1[0];
        float mid;
        int max = inputArray1[0];
        for (int i = 0; i < inputArray1.length; i++) {
            sum += inputArray1[i];
            if (inputArray1[i] > max) {
                max = inputArray1[i];
            }
            if (inputArray1[i] < min) {
                min = inputArray1[i];
            }
        }
        mid = (float) sum / inputArray1.length;
        outputArray1[0] = sum;
        outputArray1[1] = max;
        outputArray1[2] = min;
        outputArray1[3] = mid;
        System.out.println("inputArray1: " + Arrays.toString(inputArray1));
        System.out.println("outputArray1: " + Arrays.toString(outputArray1));

        float[] inputArray2 = {30000, 45000, 37500, 42800, 32000};
        float[] outputArray2 = new float[inputArray2.length];
        for (int i = 0; i < inputArray2.length; i++) {
            outputArray2[i] = inputArray2[i] * 0.13f;
        }
        System.out.println("Входной массив: ");
        for (float value : inputArray2) {
            System.out.println(value + " ");
        }
        System.out.println();
        System.out.println("13 % налог: ");
        for (double value : outputArray2) {
            System.out.println(value + " ");
        }
        System.out.println();

        int[] inputArray3 = {3465, 4534, 6544, 7546, 4346};
        boolean[] outputArray3 = new boolean[inputArray3.length];
        for (int i = 0; i < inputArray3.length; i++) {
            outputArray3[i] = inputArray3[i] > 5000;

        }
        System.out.println("inputArray3: " + Arrays.toString(inputArray3));
        System.out.println("outputArray3: " + Arrays.toString(outputArray3));

        int[] inputArray4 = {10520, 6750, 8840, 1952, 4790};
        boolean[] outputArray4 = new boolean[inputArray4.length];
        for (int i = 0; i < inputArray4.length; i++) {
            if (inputArray4[i] > 4200) {//Пусть будет 4200 руб. погашения кредита каждый месяц.
                outputArray4[i] = true;
            } else {
                outputArray4[i] = false;
                break;

            }

        }
        System.out.println("Остаток на кредитном счете клиента в начале каждого месяца " + Arrays.toString(inputArray4));
        System.out.println("Динамика платижей: " + Arrays.toString((outputArray4)));

        int[] inputArray5 = {3424, 2354, 1245, 568, 6754};
        int outputArray5 = 0;
        for (int profit : inputArray5) {
            if (profit > 0) {
                outputArray5++;
            }
        }
        System.out.println("inputArray5: " + Arrays.toString(inputArray5));
        System.out.println("Количество рентабельных месяцев: " + outputArray5);
    }
}