public class Literal4 {
    public static void main(String[] args) {
        float f = 123.456f;
        System.out.println(f);
        double d = 123.456D;
        System.out.println(d);
        long l = 123l;
        f = l;
        System.out.println(f);
        f = 0123;
        System.out.println(f);
        f = 0123.0f;
        System.out.println(f);
        f = 1_23_789.4_5_6f;
        System.out.println(f);
    }
}
