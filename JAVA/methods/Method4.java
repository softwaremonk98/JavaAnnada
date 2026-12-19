public class Method4 {
    public static void main(String[] args) {
        Method4 m4 = new Method4();
        m4.method1();
        m4.method1(10);
        m4.method1(10,20,30,40,50,60,70,80,90,100);
    }
    void  method1(int ...x)
    {
        int total=0;
        if(x.length==0)
        {
            System.out.println("No input...");
        }
        else
        {
            for (int i : x) {
                total+=i;
            }
            System.out.println("Sum is: "+total);
        }
    }
}
