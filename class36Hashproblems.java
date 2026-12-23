import java.util.*;
public class class36Hashproblems {
    static  class HashMap<k,v>{//here it called the genarics 
        private class Node{//here defining linked list node
            k key;
            v value;

            public Node(k key,v value){//contrcator 
                this.key=key;
                this.value=value;
            }
        }
        private int n;//no of nodes 
        private int N;//no of buckets
        private LinkedList<Node> buckets[] ;//the array name is buckets this is acutual hashmap 


        @SuppressWarnings("unchecked")//this line for avoid the warnings 
        public HashMap(){
            this.N=4;//the no of buckets 
            this.buckets=new LinkedList[4];
            for(int i=0;i<4;i++){//here the empty linkedlist will come 
                this.buckets[i]=new LinkedList<>();
            }
        }

        private int hashfunction(k key){
            int bi=key.hashCode();//here this hashcode function can return -ve or +ve but we want only +ve so downline 
            return Math.abs(bi)%N; //here y %N becouse it should be 0-N-1 it help don't understand watch 36:50 min   
        }

        private int serachinLL(k key,int bi){
            LinkedList<Node> ll=buckets[bi];

            for(int i=0;i<ll.size();i++){
                if (ll.get(i).key==key) {
                    return i;
                }
            }

            return -1;
        }

        private void rehash(){
            LinkedList<Node> oldbuckets[]=buckets;
            buckets=new LinkedList[N*2];//hare empty bucket ha been created 
            N=N*2;

            for(int i=0;i<N;i++){//why not N*2 becouse n is alredy double 
                buckets[i]=new LinkedList<>();
            }

            for(int i=0;i<oldbuckets.length;i++){
                LinkedList<Node> ll=oldbuckets[i];
                for(int j=0;j<ll.size();j++){
                    Node data =ll.get(j);
                    put(data.key, data.value);
                }
            }
        }

        public void put(k key,v value){
            int bi=hashfunction(key);//bucket index
            int di=serachinLL(key,bi);//data index inside the linked list
            
            //if the di value is 0 or 0+ then it is existing data or else new data -1
            if (di==-1) {//key not exist
                 buckets[bi].add(new Node(key, value));
                 n++;//here the no of the nodes will increase
            }else{//exist them update the value 
                Node data=buckets[bi].get(di);
                data.value=value;
            }

            double lamda=(double)n/N;
            if (lamda>2.0) {//here landa>k but k is return direcetly 
                //rehashing like explain 4 is becomes 8 or 12 like that return in the notes or watch the 36 at 22:00 min
                rehash();
            }

        }

        public boolean containskey(k key){
            int bi=hashfunction(key);//bucket index
            int di=serachinLL(key,bi);//data index inside the linked list
            
            //if the di value is 0 or 0+ then it is existing data or else new data -1
            if (di==-1) {//key not exist
                return false;
            }else{//exist them update the value 
                return true;
            }
        }

        public v remove(k key){//copy from get for this only others all put
            int bi=hashfunction(key);//bucket index
            int di=serachinLL(key,bi);//data index inside the linked list
            
            //if the di value is 0 or 0+ then it is existing data or else new data -1
            if (di==-1) {//key not exist
                return null;
            }else{//exist them update the value 
                Node data=buckets[bi].remove(di);
                n--;
                return data.value;
            }
        }

        public v get(k key){
            int bi=hashfunction(key);//bucket index
            int di=serachinLL(key,bi);//data index inside the linked list
            
            //if the di value is 0 or 0+ then it is existing data or else new data -1
            if (di==-1) {//key not exist
                return null;
            }else{//exist them update the value 
                Node data=buckets[bi].get(di);
                return data.value;
            }
        }

        public ArrayList<k> keySet(){
            ArrayList<k> keys=new ArrayList<>();

            for(int i=0;i<buckets.length;i++){//bi
                LinkedList<Node> ll=buckets[i];
                for(int j=0;j<ll.size();j++){//di
                    Node data = ll.get(j);
                    keys.add(data.key);
                }
            }
            return keys;
        }

        public boolean isEmpty(){
            return n==0;
        }

    }
    
    public static void main(String[] args) {
        HashMap<String,Integer> map= new HashMap<>();//here not using java inbuilt hashmap we are using the hashmap function
        
        
        map.put("India", 120);
        map.put("USA", 30);
        map.put("china", 100);
        map.put("Rusia", 20);

        ArrayList<String> keys=map.keySet();
        for(int i=0;i<keys.size();i++){
            System.out.println(keys.get(i)+" "+map.get(keys.get(i)));
        }

        
    }
}
