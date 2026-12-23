import java.util.*;
public class class35Hashmap {
    
    public static void main(String[] args) {
        //here there will be key and the value 
        //the implementaion is like arraylist or hashset
        HashMap<String,Integer> map =new HashMap<>();//here the H and M are the capicital, not small ok


        //insert (add)
        map.put("India", 120);
        map.put("USA", 30);
        map.put("china", 100);
        map.put("Rusia", 20);


        //for print 
        System.out.println(map);

        // //like insert we can update the existing value like 
        // map.put("India", 150);//if there is no record exist then it will create the new record 
        // System.out.println(map);

        // //search the Key
        // if (map.containsKey("china")) {//here the searching the key note the value 
        //     System.out.println("present in the map");
        // }else{
        //     System.out.println("not present china");
        // }

        // //another serach here the value 
        // System.out.println(map.get("china"));//the search key that is exist
        // System.out.println(map.get("UK"));//the search that not exist
        // //for the above statement will be "null"

        // int arr[]={15,18,21};
        // //normal way 
        // for(int i=0;i<3;i++){
        //     System.out.print(arr[i]+" ");
        // }
        // System.out.println();

        // //in this way we use to iterate the map
        // //note : this ia just a way in the array in the hashmap saparate syntax
        // for(int val:arr){
        //     System.out.print(val+" ");
        // }
        // System.out.println();
        // //the above both are same 


        // for(Map.Entry<String,Integer> e:map.entrySet()){//here the firat Map m is capital and secound map is how you defined
        //     System.out.println(e.getKey());
        //     System.out.println(e.getValue());
        // }

        // Set<String> keys=map.keySet();
        // for(String key:keys){
        //     System.out.println(key+" "+map.get(key));
        // }//it also print the key and value 


        //delete
        map.remove("china");
        System.out.println(map);





    }
}
