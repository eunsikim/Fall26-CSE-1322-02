using System;
using System.Collections.Generic;
public class Pass_by_value_and_reference{
    public static void add_5(ref int a)
    {
        a += 5;
    }
    public static void Main(string[] args)
    {
        int x = 0;

        Console.WriteLine(x);

        add_5(ref x);

        Console.WriteLine(x);
    }
}