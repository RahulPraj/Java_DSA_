package ArrayList;

import java.util.ArrayList;

public class BasicsArrayList {
    public static void main(String[] args) {
        // creating ArrayList
        // Integer
        ArrayList<Integer> list = new ArrayList<>();
        // String
        // ArrayList<String> list2 = new ArrayList<>();
        // Boolean
        // ArrayList<Boolean> list3 = new ArrayList<>();

        // Operations
        // 1.Add element -> add element in list
        // TC - O(1)
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        // System.out.println(list);

        // 2.Get element -> we can get any element with the help of index number
        // TC - O(1)
        // int element =  list.get(3);
        // System.out.println(element);

        // 3. remove element -> delete element from a list
        // TC-O(n)
        // list.remove(2);
        // System.out.println(list);

        // 4.Set element at index -> we can set element at any index means change value of that index
        // set(index,new value)
        // TC- O(n)
        // list.set(2, 10);
        // System.out.println(list);

        // 5.contains element -> it check if the element exists or not 
        // it gives boolean value 
        //TC-O(n)
        // System.out.println(list.contains(1));
        // System.out.println(list.contains(11));

        // 6.size() -> it use to find the length/size of the AL.
        //It is same like AL
        System.out.println("size of list:"+list.size());

        // now we can apply loop also in AL
        //print AL
        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i) + " ");
        }
        System.out.println();

        // print reverse AL
        //TC= O(n)
        for(int i=list.size()-1;i>=0;i--){
            System.out.print(list.get(i) + " ");
        }
        System.out.println();
    }
}
