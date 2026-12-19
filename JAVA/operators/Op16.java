class Op16 
{
	public static void main(String[] args) 
	{
		Object  o =  new Object();
		Float f =  new Float(10.5);
		Integer i = new Integer(10);
		System.out.println(o instanceof Object);
		System.out.println(o instanceof Float);
		//System.out.println(i instanceof Float);
		System.out.println(i instanceof Object);
		System.out.println(f instanceof Object);
	}
}
