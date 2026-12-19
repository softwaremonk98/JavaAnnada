class INTEGER
{
    public static void main(String[] args)
    {
        int i = 32768;
        System.out.println(i);
		i = 2147483647;
        System.out.println(i);
		i = -2147483648;
        System.out.println(i);
		//i = 2147483648;// error: integer number too large
        System.out.println(i);
		//i = -2147483649;// error: integer number too large
        System.out.println(i);
		byte b= 127;
		i = b;
		System.out.println(i);
		short s = 32767;
		i = s;
		System.out.println(i);
		char ch = '1';
		i = ch;
		System.out.println(i);
    }
}