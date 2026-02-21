package exceptionHandling;

public class Main {
    public static void main(String[] args) {
        int a = 0;
        int b = 5;

//        for pretty printing
//        'try' specifies 'try all these things' and if anything things happens badly then catch it
//        'finally' specifies no matter what happens within try code block its code block will execute for sure
        try{
            int c = b / a;
        } catch(Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("this will always execute irrespective of the code block in try");
        }

        try {
            divide(5, 0);
        } catch(Exception e) { // whether you write Exception or ArithmeticException both works fine as one is super class of another
            System.out.println(e.getMessage());
        } finally {
            System.out.println("main finally hu chaloonga hee");
        }


        try {
            divide(3, 0);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("main normal exception hoon arithmetic nahi");
        } finally {
            System.out.println("main to finally hoon chaloonga hee");
        }

//        why have you written ArithmeticException first and Exception later?
//        ans: this order should always be maintained because Exception contains all kind of exceptions
//        and if we write it first then, the other types of Exceptions won't be caught hence there is no point of writing them below the Exception
//        if we change the order then it'll say: "Exception 'java.lang.ArithmeticException' has already been caught"
//        hence more strict exceptions has to be mentioned first else below exception call won't be executed

    }
    static int divide(int a, int b) throws ArithmeticException {
        if(b == 0) {
            throw new ArithmeticException("please do not divide by zero");
//            "throw" is used when you want to display something explicitly
//            and whenever we throw an exception explicitly we've to mention it in the method above
        }
        return a / b;
    }

}
