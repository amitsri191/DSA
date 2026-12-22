class Solution {
    public String intToRoman(int x) {
        int[] integer={1000,900,500,400,100,90,50,40,10,9,5,4,1};
        String[] str={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        StringBuilder sb=new StringBuilder();
        int i;
        while (x!=0){
            i=0;
            while (i<integer.length) {
                if (x>=integer[i]){
                    x=x-integer[i];
                    sb.append(str[i]);
                }
                else {
                    i++;
                }
            }
        }
        return sb.toString();
    }
}