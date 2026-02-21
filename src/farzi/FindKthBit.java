package farzi;

public class FindKthBit {
    public static void main(String[] args) {
        int n, k;
        n = 3;
        k = 2;
        if(n > 1) {
            System.out.println(sn(n).charAt(k-1));
        }
        System.out.println('0');
    }
    static String sn(int n) {
        if(n == 1) {
            return "0";
        }
        String sb = sn(n - 1);
        String com = comp(sb);
        String rev = reverse(com);
        String complete = sb + "1" + rev;
        return complete;
    }
    static String reverse(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i = s.length() - 1; i >=0; i--) {
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }
    static String comp(String s) {
        StringBuilder sb = new StringBuilder();
        for(char ch : s.toCharArray()) {
            if(ch == '0') {
                sb.append('1');
            } else {
                sb.append('0');
            }
        }
        return sb.toString();
    }
}
