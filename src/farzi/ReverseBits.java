package farzi;

public class ReverseBits {
    public static void main(String[] args) {
        ReverseBits revBit = new ReverseBits();

        String binary = revBit.binaryRepresentation(43261596);
        System.out.println(binary);
        long ans = revBit.decimalRepresentation(binary);
        System.out.println(ans);
    }
    String binaryRepresentation(int n) {
        String binary = "";

        for(int i = 0; i < 32; i++) {
            int bi = 1 << i;
            int lsb = n & bi;
            if(lsb != 0) {
                lsb = lsb >> i;
            }
            binary = binary + lsb;
        }

        return binary;
    }
//    long decimalRepresentation(long num) {
//        int i = 0;
//        long rev = 0;
//
//        while(num != 0) {
//            long mod = num % 10;
//            rev = rev + mod * (int) Math.pow(2, i);
//            num /= 10;
//        }
//
//        return rev;
//    }
long decimalRepresentation(String binary) {
    long rev = 0;
    int len = binary.length() - 1;
    for(int i = 0; i < binary.length(); i++) {
        int bit = binary.charAt(len - i) - '0';  // Convert char to int (0 or 1)
        rev = rev + bit * (1L << i);       // bit * 2^i
    }

    return rev;
}
}
