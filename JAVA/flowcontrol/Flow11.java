class Flow11 
{
	//fallthrough in switch
	public static void main(String[] args) 
	{
		int month = 3;
		switch (month) 
		{
			case 1:
			case 2:
			case 3: 
				System.out.println("1st Quadrant");
				if(month==1)
					System.out.println("January");
				else if(month==2)
					System.out.println("February");
				else
					System.out.println("March");
				break;
			case 4:
			case 5:
			case 6: 
				System.out.println("2nd Quadrant");
				break;
			case 7:
			case 8:
			case 9: 
				System.out.println("3rd Quadrant");
				break;
			case 10:
			case 11:
			case 12: 
				System.out.println("4th Quadrant");
				break;
		}
	}
}
