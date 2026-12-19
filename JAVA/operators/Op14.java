class Op14 
{
	public static void main(String[] args) 
	{
		Object o1 = new Object();
		Thread t1 = new Thread();
		String s1 =  new String();
		System.out.println(o1==t1);
		System.out.println(o1==s1);
		//System.out.println(t1==s1);
	}
}
