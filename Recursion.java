import java.util.Arrays;

public class Recursion {
    
    public static void main(String[] args)
    {
        //printNumbersIncre(5);
        int size = 5;
        
        long result = fibnocciSeries(size);
        System.out.println("Result " + result);

        long[] memo = new long[size+1];
        Arrays.fill(memo, -1);

        result = memoiRecursive(size, memo);
        System.out.println("Result =" + result);

        int climbStairs = climbStairs(size);
        System.out.println("Result is " + climbStairs);

        //memo for climbStairs
        int[] memoization = new int[size];
        Arrays.fill(memoization, -1);

        climbStairs = memoWithClimStairs(size, memoization);
        System.out.println("The Memoization is " + climbStairs);

    }

    public static void printNumbersIncre(int max)
    {
        //it must Termination condition
        if(max == -1)
        {
            return;
        }
        // logic to handle the current data.
        System.out.println(max);
        printNumbersIncre(max);
    }

    public static long fibnocciSeries(int n)
    {
        if(n <= 1)
        {
            return n;
        }

        //recursive
        long privious = fibnocciSeries(n - 1);
        long beforePrevious = fibnocciSeries(n - 2);

        long result = privious + beforePrevious;
        return result;
    }

    public static long memoiRecursive(int n, long[] memo)
    {
        if (n <= 1) {
        return n;
    }

    if (memo[n] != -1) {
        return memo[n];             
    }
        long previous = memoiRecursive(n - 1, memo);
        long beforePrevious = memoiRecursive(n - 2, memo);
        long result = previous + beforePrevious;
        memo[n] = result; 

        return result;
    }

    public static int climbStairs(int n)
    {
        if(n <= 1)
        {
            return n;
        }

        int wayFromOneBelow = climbStairs(n - 1);
        int wayFromTwoBelow = climbStairs(n - 2);

        int result = wayFromOneBelow + wayFromTwoBelow;
        return result;
    }

    public static int memoWithClimStairs(int n, int[] memo)
    {
        if(n <= 1)
        {
            return n;
        }

        if(memo[n] != -1)
        {
            return memo[n];
        }

        int climbOneWayStair = memoWithClimStairs(n - 1, memo);
        int climbTwoWayStair = memoWithClimStairs(n - 2, memo);

        int result = climbOneWayStair + climbTwoWayStair;
        memo[n] = result;
        
        return result;
    }
}
