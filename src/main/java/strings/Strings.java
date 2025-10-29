package strings;

public class Strings {
    public static void main(String[] args) {
        String str = "JavaProgram";
        System.out.println(str.hashCode());
        // System.out.println(str);
        String newStr = str.concat("ing");
        // System.out.println(str);
        String str1 = "JavaProgram";
        System.out.println(str == str1);
        String str2 = new String("JavaProgram").intern();
        String str3 = new String("JavaProgram");
        System.out.println(str3 == str2);
        String lowerCase = str.toLowerCase();
        System.out.println(lowerCase);
        char c = str.charAt(3);
        System.out.println(c);
//        for (int i = 0; i < str.length(); i++) {
//            System.out.print(str.charAt(i) + " ");
//        }
        boolean isPresent = str.contains("Pro");
        System.out.println(isPresent);
        boolean isEquals = str.equals("JavaProgram");
        System.out.println(isEquals);
        System.out.println(str + " is an immutable string with length " + str.length());
        StringBuilder sb = new StringBuilder("JavaProgram");
        System.out.println(sb);
        System.out.println(sb.hashCode());
        StringBuilder sb1 = new StringBuilder("JavaProgram");
        System.out.println(sb == sb1);
//        sb.append("ing");
//        System.out.println(sb);
        System.out.println(sb.length());
        int lastIndexOfA = sb.lastIndexOf("a");
        System.out.println(lastIndexOfA);
        int indexOfA = sb.indexOf("a");
        System.out.println(indexOfA);
        System.out.println(sb.reverse());
        System.out.println(sb.deleteCharAt(6));
        StringBuilder sb2 = new StringBuilder(str);
        sb2.reverse();
        str = sb2.toString();
        System.out.println(str);
        System.out.println(str.hashCode());
    }
}
