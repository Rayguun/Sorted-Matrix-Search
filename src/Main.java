public class Main {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };

        System.out.println(arr[1][0]); // Output: 5

        int[] result = MatrixSearch(arr, 5);
        if (result != null) {
            System.out.println("[" + result[0] + "," + result[1] + "]");
        } else {
            System.out.println("Key not found");
        }
    }

    public static int[] MatrixSearch(int[][] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] == key) {
                    return new int[]{i, j};
                }
            }
        }
        return null; // Key not found
    }
}