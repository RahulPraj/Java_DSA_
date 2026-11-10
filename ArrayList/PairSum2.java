package ArrayList;

import java.util.ArrayList;

public class PairSum2 {

    public static boolean pairSum2(ArrayList<Integer> list,int target){
        int bp = -1;
        int n = list.size();
        //find bp
        for(int i=0;i<list.size();i++){
            if(list.get(i) > list.get(i+1)){
                bp = i;
                break;
            }
        }

        //2 point approach
        int lp = bp+1;
        int rp=bp;
        while(lp!=rp){
            //kaam
            // case1
            if(list.get(lp)+list.get(rp)==target){
                return true;
            }
            //update pointers
            //case2
            if(list.get(lp)+list.get(rp) < target){
                lp = (lp+1)%n;

            }
            //case3
            else{
                rp = (n+rp-1)%n;
            }
        }
        return  false;
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(4);
        list.add(5);
        list.add(10);
        int target =16;
        System.out.println(pairSum2(list, target));
    }
}
