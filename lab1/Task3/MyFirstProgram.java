import  java.util.Random;

class MyFirstClass {
    public static void main(String[] args) {
        for (String arg : args) {
            System.out.println(arg);
        }

        MySecondClass obj = new MySecondClass(10);

        System.out.println("Среднее: " + obj.CalcAvg());
        obj.PrintArray();
    }
}

class MySecondClass {
    private int[] array;

    public MySecondClass(int size) {
        array = new int[size];
        Random r = new Random();

        for (int i = 0; i < size; i++) {
            array[i] = r.nextInt(100);
        }
    }

    int GetArray(int index) {
        return array[index];
    }

    void SetArray(int index, int value) {
        array[index] = value;
    }

    double CalcAvg() {
        int sum = 0;

        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }

        return (double) sum / array.length;
    }

    void PrintArray() {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
}


