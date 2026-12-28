package step_9_greedy_algo.easy;

public class lemonade_change {
    public boolean lemonadeChange(int[] bills) {
        int five = 0;
        int ten = 0;
        for(int i=0; i<= bills.length - 1; i++){
            if(bills[i] == 5){
                five++;
            }

            else if(bills[i] == 10){
                if(five > 0){
                    five--;
                    ten++;
                }else{
                    return false;
                }
            }

            else{
                if(ten > 0 && five > 0){
                    ten--;
                    five--;
                }else if(five >= 3){
                    five = five - 3;
                }
                else{
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        lemonade_change obj = new lemonade_change();
        int[] bills = {5, 5, 5, 10, 20};
        System.out.println(obj.lemonadeChange(bills));
    }
}
