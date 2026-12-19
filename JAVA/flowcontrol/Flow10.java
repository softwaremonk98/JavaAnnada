class Flow10 
{
	//breaking fallthrough in switch
	public static void main(String[] args) 
	{
		int x = 10;
		switch (x) 
		{
			case 10:
				System.out.println("10");
				break;
			case 20:
				System.out.println("20");
				break;
			case 30: 
				System.out.println("30");
				break;
			default:
				System.out.println("Value not Found");
		}
	}
}
