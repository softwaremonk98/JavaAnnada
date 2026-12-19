class Op4 
{
	public static void main(String[] args) 
	{
		int a,b;
		b = 10;
		a = b++; 
		System.out.println(a+"-----"+b);//10----11
		
		b = 10;
		a = b+1; 
		System.out.println(a+"-----"+b);//11----10
	}
}
