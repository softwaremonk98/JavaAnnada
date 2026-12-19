class Op19 
{
	public static void main(String[] args) throws Exception
	{
		Object o = Class.forName(args[0]).newInstance();
		System.out.println(o.getClass().getName());
		o = new Op17();
		System.out.println(o.getClass().getName());
	}
}
