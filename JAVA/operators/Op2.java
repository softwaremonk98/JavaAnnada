class Op2 
{
	public static void main(String[] args) 
	{
		byte b = 10;
		byte a = b++;
		System.out.println(a+"----"+b);
		b = 10;
		a = ++b;
		System.out.println(a+"----"+b);
		//a = ++10;
	}
}
