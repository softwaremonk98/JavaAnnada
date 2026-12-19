class Flow12 
{
	//fallthrough in switch
	public static void main(String[] args) 
	{
		int x = 50;
		switch (x) 
		{
			// default:
			// 	System.out.println("Value not correct");
			case 10:
				System.out.println("10");
			default:
				System.out.println("Value not correct");
				//break;
			case 20:
				System.out.println("20");
			case 30: 
				System.out.println("30");
		}
	}
}
