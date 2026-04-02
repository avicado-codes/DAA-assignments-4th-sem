// find the maximum and minimum element of an array using divide and conquer

public class MaxMin {
    public static void main(String[] args){
        int[] arr = {-100, -4, 78, -87, 3, 0};

        Pair res = getMinMax(arr, 0, 4);

        System.out.println("Minimum: " + res.min + "\nMaximum: " + res.max);
    }

    static class Pair{
        int max;
        int min;
        public Pair(int min, int max){
            this.min = min;
            this.max = max;
        }
    }

    public static Pair getMinMax(int[] arr, int l, int h){
        // for 1 element base case
        if(l == h){
            return new Pair(arr[l], arr[l]);
        }

        // for 2 element base case
        if(l+1 == h){
            if(arr[l] < arr[h]) return new Pair(arr[l],arr[h]);
            else    return new Pair(arr[h],arr[l]);
        }

        int mid = (l+h)/2;
        Pair left = getMinMax(arr, l, mid);
        Pair right = getMinMax(arr, mid+1, h);

        int overallMin = Math.min(left.min, right.min);
        int overallMax = Math.max(left.max,right.max);

        return new Pair(overallMin,overallMax);
    }
}
