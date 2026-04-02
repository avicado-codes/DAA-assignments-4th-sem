import java.util.*;

public class KnapSackG {

    public static void main(String[] args){
        int[] val = {60, 100, 120};
        int[] wt = {10, 20, 30};
        int capacity = 50;
        int n = 3;

        System.out.println(fractionalKnapsack(val, wt, n, capacity));

    }

    static class ItemComparator implements Comparator<int[]>{
        public int compare(int[] a, int[] b){ // a[0] == value, a[1] == weight
            double r1 = (float)a[0]/a[1];
            double r2 = (float)b[0]/b[1];

            return Double.compare(r2, r1); //descending order
        }
    }

    static double fractionalKnapsack(int[] values, int[] weights, int totalItems, double totalCapacity){
        int[][] items = new int[totalItems][2];

        for (int i = 0; i < totalItems; i++) {
            items[i][0] = values[i];
            items[i][1] = weights[i];
        }

        Arrays.sort(items, new ItemComparator());

        double currWeight = 0.0;
        double totalVal = 0.0;

        for (int i = 0; i < totalItems; i++) {
            if(items[i][1]+currWeight <= totalCapacity){
                currWeight += (double)items[i][1];
                totalVal += (double)items[i][0];
            }
            else{
                double remainingWeight = totalCapacity - currWeight;
                totalVal += items[i][0]*remainingWeight/items[i][1];
                break;
            }
        }
        return totalVal;
    }
}
