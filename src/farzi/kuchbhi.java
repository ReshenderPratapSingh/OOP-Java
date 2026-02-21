package farzi;

class Solution {
    public static String addBinary(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int carry = 0;
        int slen = a.length() > b.length() ? b.length() : a.length();

        for(int i = slen - 1; i >= 0; i--) {
            // a = 1, b = 1, c = 1 => 11
            if(a.charAt(i) == '1' && b.charAt(i) == '1' && carry == 1) {
                carry = type1(sb);
            }

            // a = 1, b = 1, c = 0 => 10
            else if(a.charAt(i) == '1' && b.charAt(i) == '1' && carry == 0) {
                carry = type2(sb);
            }

            // a = 1, b = 0, c = 1 => 10
            // a = 0, b = 1, c = 1 => 10
            // a = 0, b = 1, c = 1 => 10
            else if((a.charAt(i) == '1' || b.charAt(i) == '1') && carry == 1) {
                carry = type2(sb);
            }

            // a = 1, b = 0, c = 0 => 01
            // a = 0, b = 1, c = 0 => 01
            // a = 0, b = 1, c = 0 => 01
            else if((a.charAt(i) == '1' || b.charAt(i) == '1') && carry == 0) {
                carry = type3(sb);
            }

            // a = 0, b = 0, c = 1 => 01
            else if((a.charAt(i) == '0' && b.charAt(i) == '0') && carry == 1) {
                carry = type3(sb);
            }

            // a = 0, b = 0, c = 0 => 00
            else if((a.charAt(i) == '0' && b.charAt(i) == '0') && carry == 0) {
                carry = type4(sb);
            }

        }

        int blen = a.length() > b.length() ? a.length() : b.length() ;
        for(int i = blen - slen - 1; i >= 0; i--) {
            if(a.charAt(i) == '1' && carry == 1) {
                carry = type2(sb);
            } else {
                carry = type3(sb);
            }
        }

        if(carry == 1) {
            sb.insert(0, '1');
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(addBinary("1", "0"));
    }
    static int type1(StringBuilder sb) {
        sb.insert(0, '1');
        return 1;
    }
    static int type2(StringBuilder sb) {
        sb.insert(0, '0');
        return 1;
    }
    static int type3(StringBuilder sb) {
        sb.insert(0, '1');
        return 0;
    }
    static int type4(StringBuilder sb) {
        sb.insert(0, '0');
        return 0;
    }
}
