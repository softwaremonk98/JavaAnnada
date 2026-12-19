class SHORT
{
    public static void main(String [] args)
    {
        //range: -32768 to 32767
        //8085/8086
        short s = 128;
        System.out.println(s);
		s = 32767;
        System.out.println(s);
		s = -32768;
        System.out.println(s);
		//s = -32769;//incompatible types: possible lossy conversion from int to short
        System.out.println(s);
		//s = 32768;//error: incompatible types: possible lossy conversion from int to short
        System.out.println(s);
		char ch = 32767;
		s = (short)ch;
		System.out.println(s);
		byte b = 127;
		s = b;
		System.out.println(s);

    }
}