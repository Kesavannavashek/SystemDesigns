import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class LRUcache {

    public static void main(String[] args) {
        LRUcache c = new LRUcache(2);
        c.put(1,2);
        c.put(2,3);
        c.put(1,5);
        System.out.println(c.get(2) );
        c.put(1,5);
        c.put(3,4);
        c.put(2,4);
        c.put(4,5);
        System.out.println(c.get(2));

    }

    HashMap<Integer,Integer> map;
    LinkedList<Integer> list;
    LRUcache(int cap) {
        // code here
        map = new HashMap<>(cap);
        list = new LinkedList<>();
    }

    public int get(int key) {
        if(map.containsKey(key)){
           list.remove((Integer)key);
           list.addFirst(key);
           return map.get(key);
        }
        return -1;
        // your code here
    }


    public void put(int key, int value) {
        // your code here
        if(!map.containsKey(key)){
            if(list.size() >= 2){
                Integer removed= list.removeLast();
                map.remove(removed);
            }
            map.put(key,value);
            list.addFirst(key);

        }
        else{
            list.remove((Integer) key);
            list.addFirst(key);
            map.put(key,value);

        }
    }
}
