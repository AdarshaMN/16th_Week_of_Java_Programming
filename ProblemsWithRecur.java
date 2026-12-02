import java.util.Arrays;

public class ProblemsWithRecur {
    
    public static void main(String[] args) {
        
        int result = fibonacci(5);
        System.out.println(result);

        int stairs = climbStairsUsingRecur(6);
        System.out.println(stairs);

        int tabulation = climbStairUsingTab(5);
        System.out.println(tabulation);

        int arr[] = {1, 2, 2, 1, 4, 5};
        printDuplicates(arr);

        duplicatesValues(arr);
    }

    public static int fibonacci(int n)
    {
        if(n <= 1)
        {
            return n;
        }

        int[] dp = new int[n + 1];

        dp[0] = 0;
        dp[1] = 1;

        for(int i = 2; i <= n; i++)
        {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        int ans = dp[n];

        return ans;
    }

    public static int climbStairsUsingRecur(int n)
    {
        if(n <= 2)
        {
            return n;
        }

        int result = climbStairsUsingRecur(n - 1) + climbStairsUsingRecur(n - 2);

        return result;
    }

    public static int climbStairUsingTab(int n)
    {
        if(n <= 1)
        {
            return n;
        }

        int []bottomDown = new int[n + 1];
        bottomDown[0] = 1;
        bottomDown[1] = 1;

        for(int i = 2; i <= n; i++)
        {
            bottomDown[i] = bottomDown[i - 1] + bottomDown[i - 2];
        }

        int result = bottomDown[n];
        
        return result;
    }

    public static void printDuplicates(int arr[])
    {
        Arrays.sort(arr);

        int max = arr[arr.length - 1];
        int value[] = new int[max + 1];

        for(int i = 0; i < arr.length; i++) {
            //take values from numbers and use it 
            int count = arr[i];
            value[count]++;
        }

        for(int j = 0; j < arr.length; j++) {
            if(value[j] > 1)
            {
                System.out.print(j + " ");
            }
        }
    }

    public static boolean duplicatesValues(int arr[])
    {
        boolean isDuplicate[] = new boolean[arr.length - 1];

        for(int i = 0; i < arr.length; i++)
        {
            if(isDuplicate[arr[i]] == true)
            {
                System.out.println(arr[i]);
            }
            else
            {
                isDuplicate[arr[i]] = true;
            }
        }
        return false;
    }
}
