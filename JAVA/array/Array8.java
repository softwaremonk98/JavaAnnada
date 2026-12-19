class Array8
{
    public static void main(String[] args) {
        int[]arr = new int[5];
        System.out.println(arr.length);
        int[]a = {10,20,30,40,50,60};
        System.out.println(a.length);
        int[][] b = new int[3][5];
        System.out.println(b.length);
        System.out.println(b[2].length);
        int [][][]c = new int[4][5][6];
        System.out.println(c.length);

        String s1 = new String("ravikant");
        System.out.println(s1);
        System.out.println(s1.length());
    }
}