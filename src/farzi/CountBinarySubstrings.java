package farzi;
import java.util.ArrayList;
public class CountBinarySubstrings {
    public static void main(String[] args) {
        System.out.println(countBinarySubstrings("100111001"));
    }
    public static int countBinarySubstrings(String s) {
        ArrayList<Integer> list = new ArrayList<>();
        char[] strArr = s.toCharArray();
        if(s.length() == 1) {
            return 0;
        }
        int count = 0;
        list.add(0);
        for(int i = 1; i < strArr.length; i++) {
            if(strArr[i] != strArr[i - 1]) {
                list.add(i);
                count++;
            }
        }
        list.add(s.length());
        for(int i = 1; i < list.size() - 1; i++) {
            int leftDiff = list.get(i) - list.get(i - 1);
            int rightDiff = list.get(i + 1) - list.get(i);

            if(leftDiff > rightDiff && rightDiff != 1) {
                count += (leftDiff - rightDiff) - 1;
            }
            else if(rightDiff > leftDiff && leftDiff != 1) {
                count += (rightDiff - leftDiff) - 1;
            }
            else if(leftDiff == rightDiff && rightDiff != 1){
                count += leftDiff - 1;
            }
        }
        return count;
    }
}
