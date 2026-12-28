package step_9_greedy_algo.easy;

import java.util.Arrays;

public class assign_cookies {
    public int findMaximumCookieStudents(int[] Student, int[] Cookie) {
        Arrays.sort(Student);
        Arrays.sort(Cookie);
        int i = 0;
        int j = 0;
        int count = 0;

        while(i < Student.length && j < Cookie.length){
            if(Cookie[j] >= Student[i]){
                i++;
                j++;
                count++;
            }else{
                j++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        assign_cookies obj = new assign_cookies();
        int[] Student = {1, 2, 3};
        int[] Cookie = {1, 1};
        System.out.println(obj.findMaximumCookieStudents(Student, Cookie));
    }
}
