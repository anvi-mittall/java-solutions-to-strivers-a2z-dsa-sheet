package step_7_bit_manipulation.bit_fundamentals;

public class number_is_odd_or_not {
    public boolean isOdd(int n) {
        if((n & 1) == 1){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        number_is_odd_or_not obj = new number_is_odd_or_not();
        int n = 5;
        if(obj.isOdd(n)){
            System.out.println(n + " is odd.");
        }else{
            System.out.println(n + " is even.");
        }
    }
}
