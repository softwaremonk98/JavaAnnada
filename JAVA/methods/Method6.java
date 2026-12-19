public class Method6 {
    public static void main(String[] args) {
        Method6 m6 = new Method6();
        m6.method1(10);
		m6.method1(10,20,30);
		m6.method1(100,new int[]{10,20,30,40});
    }
    void method1(int a,int ...x)
    {
        System.out.println("with var arg");
    }
}
