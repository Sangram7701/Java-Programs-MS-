class SameArguments
{
    static void show(int x, long f)
    {
        System.out.println("int long arguments");
    }

    static void show(long x, int z)
    {
        System.out.println("long int arguments");
    }

    public static void main(String...s)
    {
        show(10, 10L);   // int long arguments
        show(10L, 10);   // long int arguments
        
        // For show(10, 10); -> correct it by type casting or explicitly mentioning types
        show(10, 10L);   // using int and long to match show(int, long)
        // OR
        // show(10L, 10);   // using long and int to match show(long, int)
    }
}
