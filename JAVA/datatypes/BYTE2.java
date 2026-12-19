class BYTE2 
{
	public static void main(String[] args) 
	{
		byte b = 120;
		System.out.println(b);
		b = -128;
		System.out.println(b);
		//b=130; //incompatible types: possible lossy conversion from int to byte
		//b= 10.5; //incompatible types: possible lossy conversion from double to byte
		//b=10.5f; //ncompatible types: possible lossy conversion from float to byte
		//b = "ABC"; // incompatible types: String cannot be converted to byte
		b='Z';
		System.out.println(b);
	}
}
