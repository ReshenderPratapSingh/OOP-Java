package access;

public class ObjectDemo {
    int num;

    public ObjectDemo(int num) {
        this.num = num;
    }

    float gpa;
    public ObjectDemo(int num, float gpa) {
        this.num = num;
        this.gpa = gpa;
    }

//    already covered
//    @Override
//    public String toString() {
//        return super.toString();
//    }

//    @Override
//    protected void finalize() throws Throwable {
//        super.finalize();
//    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

//    @Override
//    public boolean equals(Object obj) {
//        return super.equals(obj);
//    }

//    here we're modifying the default equals method to check if objects properties are same or not
    @Override
    public boolean equals(Object obj) {
        return this.num == ((ObjectDemo)obj).num;
//        "((ObjectDemo)obj).num" this particular thing is called casting,
//        obj is of Object type, so we've to cast it to ObjectDemo type
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public static void main(String[] args) {
        ObjectDemo obj = new ObjectDemo(4);

        System.out.println(obj.hashCode()); // 2065951873 random integer

        ObjectDemo obj1 = new ObjectDemo(12, 79.9f);
        ObjectDemo obj2 = new ObjectDemo(12, 87.8f);

//        confused: which prop to compare num or gpa of the two objects
//        if(obj1 < obj2) {
//            System.out.println("obj1 is les than obj2");
//        }

        if(obj1 == obj2) {
            System.out.println("obj1 is les than obj2");
        }

        if(obj1.equals(obj2)) {
            System.out.println("obj1 is less than obj2");
        }

//        difference b/w "==" & ".equals()"
//        one is a comparator while other is a method
//        == checks if two objects are pointing to the same reference variable or not
//        .equals() checks if contents of the objects are equal or not

        System.out.println(obj1.getClass()); // class access.ObjectDemo
        System.out.println(obj1.getClass().getSimpleName()); // ObjectDemo


    }
}
