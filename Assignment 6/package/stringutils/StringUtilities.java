package stringutils;

public class StringUtilities{
    public String concatenate(String s1, String s2){
        return s1 + s2;
    }

    public String reverse(String s){
        return new StringBuilder(s).reverse().toString();
    }

    public int getLength(String s){
        return s.length();
    }
}
