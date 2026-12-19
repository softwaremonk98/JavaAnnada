class Static1 
{
	static int i = 100;
	public static void main(String[] args) 
	{
		System.out.println(i);
		Static1 s1 = new Static1();
		Static1 s2 = new Static1();
		System.out.println(s1.i);
		System.out.println(s2.i);
		s2.i = 2000;
		System.out.println(s1.i);
		System.out.println(s2.i);
		Static1.i = 3000;
		System.out.println(s1.i);
		System.out.println(s2.i);
	}
}
