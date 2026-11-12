package MyFirstPackage;

import java.util.Random;

public class MySecondClass {
    private int[] array;

    public MySecondClass(int size) {
        array = new int[size];
        Random r = new Random();
        for (int i = 0; i < size; i++) {
            array[i] = r.nextInt(100);
        }
    }

    public int GetArray(int index) { return array[index]; }
    public void SetArray(int index, int value) { array[index] = value; }

    public double CalcAvg() {
        int sum = 0;
        for (int i = 0; i < array.length; i++) sum += array[i];
        return (double) sum / array.length;
    }

    public void PrintArray() {
        for (int i = 0; i < array.length; i++) System.out.print(array[i] + " ");
        System.out.println();
    }
}