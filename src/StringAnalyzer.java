public class StringAnalyzer {

    public static void main(String[] args) {

        StringBuilder st=new StringBuilder();
        st.append("dcba");
        System.out.println(st.reverse());

        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = "World";


        System.out.println("Original String s1: " + s1);
        s1.concat(" World");
        System.out.println("String s1 after concat: " + s1);
        System.out.println();


        System.out.println("charAt on s1: " + s1.charAt(1));
        System.out.println("substring on s1: " + s1.substring(2));
        System.out.println("indexOf(l) on s1: " + s1.indexOf('l'));
        System.out.println("s1 equals s2: " + s1.equals(s2));
        System.out.println("s1 equals s3: " + s1.equals(s3));
        System.out.println("s1 compareTo s2: " + s1.compareTo(s2));
        System.out.println("s1 compareTo s3: " + s1.compareTo(s3));
    }
}
