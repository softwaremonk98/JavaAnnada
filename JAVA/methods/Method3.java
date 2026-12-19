public class Method3 {
    public static void main(String[] args) {
        Method3 m3 = new Method3();
        m3.method1(10);//var arg
        m3.method1(10,20);// 2 arg
        m3.method1(new int[]{10,20,30,40});
        m3.method1(10,20,30,40);//var arg
    }
    void method1(int a,int b)
    {
        System.out.println("2 arg");
    }
    void method1(int ...x)
    {
        System.out.println("var arg");
    }
}
