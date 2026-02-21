package properties.inheritance;

public class BoxPrice extends BoxWeight{
    double cost;

    BoxPrice() {
        super();
        this.cost = -1;
    }

    BoxPrice(BoxPrice other) {
        super(other);
        this.cost = other.cost;
    }

    BoxPrice(double side, double weight, double cost) {
//        super(side);
//        super(weight);
//        we can't call two constructor as only one explicit constructor call is allowed
        super(side, weight);
        this.cost = cost;
    }

    public BoxPrice(double l, double w, double h, double weight, double cost) {
        super(l, w, h, weight);
        this.cost = cost;
    }

    public static void main(String[] args) {

        BoxPrice box1 = new BoxPrice();
        System.out.println(box1.l);
        System.out.println(box1.weight);
        System.out.println(box1.cost);


    }
}
