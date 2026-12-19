package step_8_recursion.medium;

import java.util.ArrayList;
import java.util.List;

public class combination_sum_III {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> combinationSum3(int k, int n) {
        findCombination(1,0,k,n, new ArrayList<>());
        return ans;
    }

    public void findCombination(int start, int sum, int k, int n, List<Integer> list){
        if(list.size() == k){
            if(sum == n){
                ans.add(new ArrayList<>(list));
            }
            return;
        }

        for(int i=start; i<=9; i++){
            list.add(i);
            findCombination(i+1, sum + i, k, n, list);
            list.remove(list.size() - 1);
        }
    }

    public static void main(String[] args) {
        combination_sum_III obj = new combination_sum_III();
        int k = 3;
        int n = 7;
        List<List<Integer>> result = obj.combinationSum3(k, n);
        System.out.println("The unique combinations of " + k + " numbers that sum up to " + n + " are: " + result);
    }
}
