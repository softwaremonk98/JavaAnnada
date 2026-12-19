public class Array9 {
    public static void main(String[] args) {
        System.out.println(sum(new int[]{10,20,30,40,50}));
    }
    static  int sum(int []x)
    {
        int total = 0;
        for (int i : x) 
            {
            total+=i;
        }
        return  total;
    }
}
