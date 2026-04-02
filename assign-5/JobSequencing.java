import java.util.ArrayList;
import java.util.Arrays;


public class JobSequencing {
    public static void main(String[] args) {
        int[] deadlines = {2, 1, 2, 1, 1};
        int[] profit = {100, 19, 27, 25, 15};

        SendPair result = jobSequencing(deadlines, profit);

        System.out.println("Total Profit: " + result.totalProfit);
        System.out.println("Jobs selected (IDs): " + result.ID);
    }

    static class SendPair{
        ArrayList<Integer> ID;
        int totalProfit;

        SendPair(ArrayList<Integer> ID, int totalProfit){
            this.ID = ID;
            this.totalProfit = totalProfit;
        }
    }

    public static SendPair jobSequencing(int[] deadlines, int[] profit){
        int n = deadlines.length;

        int[][] jobs = new int[n][3];

        for (int i = 0; i < n; i++) {
            jobs[i][0] = profit[i];
            jobs[i][1] = deadlines[i]; 
            jobs[i][2] = i+1;
        }

        Arrays.sort(jobs, (a,b)->Integer.compare(b[0], a[0])); // sorting the array according to the profit of jobs in a descending order
        
        // find the maximum deadline
        int maxDeadline = 0;
        for (int i = 0; i < n; i++) {
            maxDeadline = Math.max(maxDeadline,jobs[i][1]);
        }

        // track slots
        int[] slots = new int[maxDeadline];
        int totalProfit = 0;
        ArrayList<Integer> trackJobs = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int start = Math.min(maxDeadline,jobs[i][1]) - 1;
            for (int j = start; j >= 0; j--) {
                if(slots[j] == 0){  
                        slots[j] = 1;
                        totalProfit += jobs[i][0];
                        trackJobs.add(jobs[i][2]);
                        break;
                }
            }
        }

        return new SendPair(trackJobs,totalProfit);
    }
}
