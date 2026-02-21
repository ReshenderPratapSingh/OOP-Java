package generics.comparision;

import java.util.Arrays;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        Student kunal = new Student(12, 12.34);
        Student rahul = new Student(13, 15.67);

        if(kunal.compareTo(rahul) < 0){
            System.out.println("rahul has more marks");
        }
//        Student class has two fields rno and marks
//        now java doesn't know which parameter is being compared
//        in order to do this we implement Comparable interface

        Student karan = new Student(14, 18.92);
        Student arjun = new Student(1, 10.92);
        Student arpit = new Student(10, 17.92);

        Student[] list = {kunal, rahul, karan, arjun, arpit};

        System.out.println(Arrays.toString(list));
        Arrays.sort(list);
        System.out.println(Arrays.toString(list));
        Arrays.sort(list, new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return -(int)(o1.rno - o2.rno); // putting '-' sign sorts the elements in the descending order
            }
        });
        System.out.println(Arrays.toString(list));
//        for(int i = 0; i < list.length - 1; i++) {
//            if(list[i].compare(list[i + 1]) > 0) {
//                System.out.println(list[i].rno);
//            }
//        }
//        Arrays.sort(list);
//        System.out.println(Arrays.toString(list));
    }
}
