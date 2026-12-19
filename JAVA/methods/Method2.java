public class Method2 {
    public static void main(String[] args) {
        Method2 m2 =new Method2();
        m2.method1();
        m2.method1(10);
        m2.method1(10,20);
        m2.method1(10,20,30,40);
        m2.method1(10,20,30,40,50,60,70,80);
        m2.method1(30,40);
    }
    // void method1()
    // {
    //     System.out.println("no arg");
    // }
    void method1(int a)
    {
        System.out.println("one arg");
    }
    void method1(int a, int b)
    {
        System.out.println("2 arg");
    }
    void  method1(int ...x)
    {
        System.out.println("Var arg");
    }
}
