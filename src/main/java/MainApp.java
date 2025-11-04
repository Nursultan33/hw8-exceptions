public class MainApp {

    public static void main(String[] args) {
        String arr[][] = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };
        System.out.println(arrToIntAndSum(arr));
    }

    public static int arrToIntAndSum(String[][] arr) {
        if (arr.length != 4) {
            throw new AppArraySizeException("Должно быть 4 строки");
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length != 4) {
                throw new AppArraySizeException("В строке: " + (i + 1) + ", неправильное количество элементов");
            }
        }

        int sum = 0;
        int rows = 0;
        int columns = 0;
        try {
            for (int i = 0; i < arr.length; i++) {
                rows++;
                for (int j = 0; j < arr[i].length; j++) {
                    columns++;
                    sum += Integer.parseInt(arr[i][j]);
                }
                columns = 0;
            }
        } catch (NumberFormatException ex) {
            throw new AppArrayDataException("Неверное значение в строке: " + rows + ", столбце: " + columns);
        }
        return sum;
    }

}
