import MyFirstPackage.MySecondClass;

class MyFirstClass {
    public static void main(String[] args) {
        MySecondClass obj = new MySecondClass(10);
        obj.SetArray(0, 3);
        System.out.println(obj.GetArray(0));
        System.out.println(obj.CalcAvg());
        obj.PrintArray();
    }
}