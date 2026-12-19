public class Method8 {
    public static void main(String[] args) {
        Method8 m8 = new Method8();
        m8.method1(new int[]{10,20,30});
    } 
   void method1(int arr[])
   {
		System.out.println("Array arg");
   }
   void method1(int...x)
   {
		System.out.println("var arg");
   }
}
