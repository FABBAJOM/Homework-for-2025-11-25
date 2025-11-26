package org.example;
/*1. Given a string, return a string made of the first 2 chars (if present),
however include first char only if it is 'o' and include the second only if it is 'z',
so "ozymandias" yields "oz".

startOz("ozymandias") → "oz"
startOz("bzoo") → "z"
startOz("oxx") → "o"*/

public class Exercise1 {
    public static String startOz(String a) {
        if (a.indexOf("o")==0 && a.indexOf("z")==1) {
            return "oz";
        } else if (a.indexOf("o")==0) {
            return "o";
        } else if (a.indexOf("z")==1) {
            return "z";
        }
        return null;
    }
    public static void main() {
        System.out.println(startOz("ozymandias"));
        System.out.println(startOz("bzoo"));
        System.out.println(startOz("oxx"));
    }
}