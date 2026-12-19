public class Instance {
	int i = 10;
    public static void main(String[] args) {
        //System.out.println(i);
		Instance i1 = new Instance();
		System.out.println(i1.i);
		Instance i2 = new Instance();
		System.out.println(i2.i);
		i2.i = 20;
		System.out.println(i1.i);
		System.out.println(i2.i);
    }
}
