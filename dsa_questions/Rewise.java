1.Maximum subarray Leetcode 53

  class Solution {
    public int maxSubArray(int[] nums) {
        
        int max=Integer.MIN_VALUE,sum=0;
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            sum+=nums[i];
             if(sum>max)
            {
                max=sum;
            }
            if(sum<0)
            {
                sum=0;
            }
           
        }
        return max;
    }
}
------------practice daily trust process
2.Best time to buy and sell stock (leetcode 121)

  class Solution {
    public int maxProfit(int[] prices) {
        
        int profit=0,best_time=prices[0];
        int n=prices.length;
        for(int i=1;i<n;i++)
        {
            if(best_time>prices[i])
            {
                best_time=prices[i];
            }
            if(profit<(prices[i]-best_time))
            {
                profit=prices[i]-best_time;
            }
        }
        return profit;
    }
  
}
---------------------------------pratice daily trust process
  3.maximum product subarray leeetcode 152
  class Solution {
    public int maxProduct(int[] arr) {
        int prod1 = arr[0],prod2 = arr[0],result = arr[0];
    
    for(int i=1;i<arr.length;i++) {
        int temp = Math.max(arr[i],Math.max(prod1*arr[i],prod2*arr[i]));
        prod2 = Math.min(arr[i],Math.min(prod1*arr[i],prod2*arr[i]));
        prod1 = temp;
        
        result = Math.max(result,prod1);
    }
    
    return result;
    }
}
---------------------------------pratice daily trust process
4.238. Product of Array Except Self
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int[] left = new int[n];
        int[] right=new int[n];
        
        left[0]=1;
        right[n-1]=1;
        for(int i=1;i<n;i++)
        {
            left[i]=left[i-1]*nums[i-1];
        }
        for(int i=n-2;i>=0;i--)
        {
            right[i]=right[i+1]*nums[i+1];
        }
        int[] op=new int[n];
        for(int i=0;i<n;i++)
        {
            op[i]=left[i]*right[i];
        }
     return op;
        
    }
}
---------------------------------pratice daily trust process
  5 leetcode 189 rotate array

class Solution {
    public void rotate(int[] nums, int k) {
        
        k = k%nums.length;
        reverse(nums,0,nums.length-1);
        reverse(nums,0,k-1);
        reverse(nums,k,nums.length-1);
    }
    public void reverse(int[] arr,int s,int e)
    {
        while(s<=e)
        {
            int t=arr[s];
            arr[s]=arr[e];
            arr[e]=t;
            s++;
            e--;
        }
    }
}

---------------------------------pratice daily trust process
  6 leetcode 485 max consecutive ones
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        
        int count=0,max=0;
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            if(nums[i]==1)
              count++;
            else
               count=0;
        max=Math.max(count,max);
        }
        return max;
    }
    
}

---------------------------------pratice daily trust process
  7 valid sudoku leetcode 36 (basic approach)
  class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character>[] rowSet = new HashSet[9];
        Set<Character>[] colSet = new HashSet[9];
        Set<Character>[] gridSet = new HashSet[9];
        
        for(int i = 0; i < 9; i++) {
            rowSet[i] = new HashSet<>();
            colSet[i] = new HashSet<>();
            gridSet[i] = new HashSet<>();
            
        }
        
        for(int i = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {
                int gridNo = (i/3)*3 + (j/3);
                
                if (board[i][j] != '.') {
                    boolean isPresentInRow = rowSet[i].contains(board[i][j]);
                    boolean isPresentInCol = colSet[j].contains(board[i][j]);
                    boolean isPresentInGrid = gridSet[gridNo].contains(board[i][j]);
                    
                    if (isPresentInRow || isPresentInCol || isPresentInGrid) {
                        return false;
                    }
                    
                    rowSet[i].add(board[i][j]);
                    colSet[j].add(board[i][j]);
                    gridSet[gridNo].add(board[i][j]);
                }
            }
        }
        
        return true;
      
    }
}
---------------------------------pratice daily trust process
  valid sudoku optimized one
  class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]!='.'){
                    char c=board[i][j];
                    board[i][j]='.';
                    if(!validCell(i, j, c, board))
                        return false;
                    board[i][j]=c;
                }
            }
        }
        return true;
    }
    public boolean validCell(int row, int col, char cell,char[][] board){
        for(int i=0;i<9;i++){
            if(board[row][i]==cell ){
                return false;
            }
            if(board[i][col]==cell ){
                return false;
            }

            if(board[ (3*(row/3)+ (i/3)) ][ (3*(col/3)+ (i%3)) ]==cell){
                return false;
            } 
        }
        return true;
    }
}
---------------------------------pratice daily trust process
  quick sort 
  
public class QuickSort {

    static void quickSort(int[] arr, int low, int high) {

        if (low < high) {

            int pivotIndex = partition(arr, low, high);

            quickSort(arr, low, pivotIndex - 1);

            quickSort(arr, pivotIndex + 1, high);
        }
    }

    static int partition(int[] arr, int low, int high) {

        int pivot = arr[high];

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (arr[j] < pivot) {

                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) {

        int[] arr = {5, 3, 8, 4, 2, 7, 1, 6};

        quickSort(arr, 0, arr.length - 1);

        for (int n : arr) {
            System.out.print(n + " ");
        }
    }
}
---------------------------------pratice daily trust process


