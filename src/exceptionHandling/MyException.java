package exceptionHandling;

public class MyException extends Exception{
    public MyException(String message) {
        super(message);
    }

    public static void main(String[] args) {
        String name = "Reshendra";
        try {
            if(name.equals("Reshendra")) {
                throw new MyException("name is Reshendra");
            }
        }
        catch (MyException e){
            System.out.println(e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("main finally hoon chaloonga hee");
        }
    }
}
