class Op12 
{
	public static void main(String[] args) 
	{
		StringBuilder sb1 = new StringBuilder("Ravi");
		StringBuilder sb2 = new StringBuilder("Ravi");

		System.out.println(sb1==sb2);

		//String s1 = "Ravi";
		//String s2 = "Ravi";
		//System.out.println(s1==s2);
		String s1 = new String("Ravi");
		String s2 = new String("Ravi");
		String s3 = "Ravi";
		String s4 = "Ravi";
		System.out.println(s1==s2);
		System.out.println(s2==s3);
		System.out.println(s4==s3);

	}
}
