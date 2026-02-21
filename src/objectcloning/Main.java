package objectcloning;

public class Main {
//    why have we mentioned 'throws CloneNotSupportedException' in the function signature?
//    ans: because kunal.clone(); throws an exception and we know that if anything inside a method throws an exception then we've to mention that in the method signature
    public static void main(String[] args) throws CloneNotSupportedException {
        Human kunal = new Human(12, "kunal kushuwaha");
        Human twin = new Human(kunal);

        System.out.println(twin);

//        Human twinI = kunal.clone();
//        in the above statement we're are trying to clone the kunal object in twinI ref. var. which is of Human type
//        since we've overidden the clone() method of Object class in the Human class which returns us Object type data
//        we've to cast it into our Human type because java won't let you assign a Object reference to a Human variable w/o explicit casting
        Human twinI = (Human) kunal.clone();
        System.out.println(twinI);
    }
}
