package org.leetcode.prefixsum;

public class MinimumPenalty_2483 {
    public static void main(String[] args) {
        MinimumPenalty_2483 minimumPenalty2483 = new MinimumPenalty_2483();
        String s1= "YYNY";
        System.out.println("Min Penalty: "+ minimumPenalty2483.bestClosingTime(s1));

        String s2= "NNNNN";
        System.out.println("Min Penalty: "+ minimumPenalty2483.bestClosingTime(s2));

        String s3 = "YNNYNY";
        System.out.println("Min Penalty: "+ minimumPenalty2483.bestClosingTime(s3));
    }

    public int bestClosingTime(String customers) {
        int max =0, score=0, best=-1;


        for(int i=0;i<customers.length();i++){
            char c = customers.charAt(i);
            if(c == 'Y') score++;
            else score--;
            if(score>max){
                max = score;
                best = i;
            }
            System.out.println(customers+" : "+i+" : "+max+" : "+score+" : "+best);

        }
        return best+1;
    }

}
