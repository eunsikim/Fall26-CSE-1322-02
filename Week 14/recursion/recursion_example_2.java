public class recursion_example_2 {
    public static String reverse_string(String s){
        if(s.isEmpty()){
            return "";
        }

        return reverse_string(s.substring(1)) + s.charAt(0);
    }

    public static void main(String[] args) {
        System.out.println(reverse_string("Hello"));
    }
}
