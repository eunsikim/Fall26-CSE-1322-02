public class recursion_example {
    public static double multiply_recursion(double num1, double num2){
        if(num2 == 0){
            return 0;
        }

        return num1 + multiply_recursion(num1, num2 - 1);
    }
    public static void main(String[] args) {
        System.out.println(multiply_recursion(2, 4));
    }    
}
