public class Method7 {
    public static void main(String[] args) {
        Method7 m7 = new Method7();
        m7.method1(10);
		m7.method1(10,20,30);
		m7.method1(100,new int[]{10,20,30,40});
    }
    void method1(int ...x,int a)
    {
        System.out.println("with var arg");
    }
}
