class Op20 
{
	public static void main(String[] args) throws Exception
	{
		Op20 obj = new Op20();

		System.out.println(obj instanceof Object);
		System.out.println(obj instanceof Op20);
		//System.out.println(obj instanceof Op19);
		System.out.println(Class.forName(args[0]).isInstance(obj));
	}
}
