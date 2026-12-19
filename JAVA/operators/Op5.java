class Op5 
{
	public static void main(String[] args) 
	{
		byte a,b;
		b = 10;
		a = b++; 
		System.out.println(a+"-----"+b);//10----11
		
		b = 10;
		a = b+1; 
		System.out.println(a+"-----"+b);//11----10
	}
}
