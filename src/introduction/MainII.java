package introduction;
//import introduction.MainI;
// here i'm able to access the Plant class/ make its object w/o having written import statement because it's present in the same package as MainII
public class MainII {
    public static void main(String[] args) {
        Plant plant1 = new Plant();
        System.out.println(plant1.name);
        // import is used to access properties & methods defined in other classes within other packages(may or may not)
        // introduction.MainI is the path where Plant & Animal class is defined
        System.out.println();

        Animal animal1 = new Animal("cow", 4, true);
        System.out.println(animal1.name +" having " + animal1.legCount + " legs" + " possess horns: " + animal1.possesHorns);
    }
}
