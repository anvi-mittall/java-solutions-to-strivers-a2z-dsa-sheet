package step_7_bit_manipulation.problems;

public class xor_of_numbers_in_a_given_range {
    public int findRangeXOR(int l, int r) {
         int ans = xor(r) ^ xor(l-1);
         return ans;
    }

    static int xor(int l){
        if(l % 4 == 0){
            return l;
        }
        if(l % 4 == 1){
            return 1;
        }
        if(l % 4 == 2){
            return l + 1;
        }
        return 0;
    }

    public static void main(String[] args) {
        xor_of_numbers_in_a_given_range obj = new xor_of_numbers_in_a_given_range();
        int l = 3;
        int r = 9;
        int result = obj.findRangeXOR(l, r);
        System.out.println("The XOR of numbers in the range [" + l + ", " + r + "] is: " + result);
    }
}
