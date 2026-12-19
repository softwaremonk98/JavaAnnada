class Op13 
{
	public static void main(String[] args) 
	{
		Thread t1 = new Thread();
		Thread t2 = new Thread();

		System.out.println(t1==t2);//false
		t1 =t2;
		System.out.println(t1==t2);//true
	}
}
