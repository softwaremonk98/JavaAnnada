public class Array10 {
    
    public static void main(String[] args) {
        System.out.println(sum(new int[][]{{10,20,30},{40,50}}));
    }
    static  int sum(int [][]x)
    {
        int total = 0;
        for (int i[] : x) 
        {
            for(int j:i)
            {
                total+=j;
            }
        }
        return  total;
    }
}
