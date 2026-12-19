class Instance2 
{
	int i = 1000;

	public static void main(String[] args) 
	{
		//System.out.println(i);
		//methodOne();
		Instance2 i1 = new Instance2();
		System.out.println(i1.i);
		i1.methodOne();		
	}
	void methodOne()
	{
		System.out.println(i);
	}
}
