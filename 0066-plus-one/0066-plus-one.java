import java.lang.Math;
class Solution {
    public int[] plusOne(int[] digits){
        for(int i = digits.length -1 ; i >= 0 ; i--){
            if(digits[i] != 9){
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }
        int[] new_arr = new int[digits.length+1];
        new_arr[0] = 1;
        return new_arr;



        //This is unpotimized as it will lead to overflow of nunmber from long , above solution is better , it prevents overflow 
    //     long num = 0;
    //     for(int i = 0 ; i<digits.length ; i++){
    //         num=num*10+ digits[i];
    //     }
    //     num += 1;
    //     int new_len = Long.toString(num).length();
    //     int[] new_arr = new int[new_len];
    //     for(int i = 0 ; i < new_len ; i++){
    //         new_arr[new_len-1-i] = (int)num%10;
    //         num/= 10;
    //     }
    //     return new_arr;
    //    }








       
}}