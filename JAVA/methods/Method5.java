public class Method5 {
    public static void main(String[] args) {
        Method5 m5 = new Method5();
		m5.method1(10,20,30);
    }
    void method1(int...x)
    {
        System.out.println("var arg");
    }
    void method1()
    {
        System.out.println("No arg");
    }
    void method1(int a)
    {
        System.out.println("one arg");
    }
}
