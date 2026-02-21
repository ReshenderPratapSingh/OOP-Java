package generics.comparision;

public class Student implements Comparable <Student>{
    int rno;
    double marks;

    @Override
    public String toString() {
        return "marks: " + marks + ", rno: " + rno;
    }

    @Override
    public int compareTo(Student o) {
        int diff = (int)(this.marks - o.marks);
        return diff;
//        if diff == 0 then both have equal marks
//        if diff > 0 then kunal has more marks than rahul
//        if diff < 0 then kunal has more marks than rahul
    }
    public int compare(Student o) {
        int diff = (int)(this.rno - o.rno);
        return diff;
//        compares roll nos of stuents
    }

    public Student(int rno, double marks) {
        this.rno = rno;
        this.marks = marks;
    }
}