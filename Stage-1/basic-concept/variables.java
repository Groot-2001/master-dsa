// Variables are containers to store data.
// In Java, every variable must have a declared type, which can't change later.
// Primitive types: int, float, double, char, boolean, byte, short, long (used for basic values).
// Reference types: Used for objects (like String, arrays, custom classes).

public class variables{
//byte: 8-bit signed integer, range from -128 to 127.
// short: 16-bit signed integer, range from -32,768 to 32,767.
// int: 32-bit signed integer, range from -2,147,483,648 to 2,147,483,647.
// long: 64-bit signed integer, range from -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807.
// float: 32-bit floating-point number, approximately 6 to 7 decimal digits of precision.
// double: 64-bit floating-point number, approximately 15 to 16 decimal digits of precision.
// char: 16-bit unsigned Unicode character, range from 0 to 65,535.
// boolean: represents true or false, no numeric range.

    public static void main(String[] args){
        byte b = 100;
        System.out.println(b);

        short s = 2500;
        System.out.println(s);

        int i = 100000;
        System.out.println(i);

        long l = 15000000000L;
        System.out.println(l);

        float f = 5.75f;
        System.out.println(f);

        double d = 19.99;
        System.out.println(d);

        char c = 'A';
        System.out.println(c);

        boolean flag = true;
        System.out.println(flag);
    }
}