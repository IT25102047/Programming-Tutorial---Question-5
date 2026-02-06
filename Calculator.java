public class Calculator{
    
    /*add two integers pass as parameters and 
    return the result */
    public static int add(int num1, int num2){
        return num1 + num2;
    }

    /*multiply two integers pass as parameters and 
    return the result*/
    public static int multiply(int num1, int num2){
        return num1 * num2;
    }

    /*receive an integer as a parameter and 
    return the result after multiplying the 
    number by itself. */
    public static int square(int num){
        return num * num;
    }

    public static void main(String[] args){

    //calculating result 1
    int result1=square(add(multiply(3,4),multiply(5,7)));

    //prints the result 1
	System.out.println("Result of (3*4+5*7)^2 : "+result1);

    //calculating resuly 2
	int result2=add(square(add(4,7)),square(add(8,3)));

    //prints the result 1
	System.out.println("Result of (4+7)^2 + (8+3)^2 : "+result2);
    }
}
