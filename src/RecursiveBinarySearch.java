import java.util.Arrays;
import java.util.Scanner;

public class RecursiveBinarySearch {

    public static int binarySearch(int[] array, int left, int right, int value) {
        if (left > right) {
            return -1;
        }

        int middle = (left + right) / 2;

        if (array[middle] == value) {
            return middle;
        } else if (value > array[middle]) {
            return binarySearch(array, middle + 1, right, value);
        } else {
            return binarySearch(array, left, middle - 1, value);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap so luong phan tu cua mang: ");
        int n = scanner.nextInt();
        int[] array = new int[n];

        System.out.println("Nhap cac phan tu cua mang:");
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        Arrays.sort(array);

        System.out.println("Mang sau khi sap xep:");
        System.out.println(Arrays.toString(array));

        System.out.print("Nhap gia tri can tim: ");
        int value = scanner.nextInt();

        int result = binarySearch(array, 0, array.length - 1, value);

        if (result == -1) {
            System.out.println("Khong tim thay gia tri " + value + " trong mang.");
        } else {
            System.out.println("Gia tri " + value + " duoc tim thay tai chi so: " + result);
        }
    }
}