public class CustomMap<K,V> {
    private final Entry<K,V>[] data;
    int size ;

    public CustomMap(int mapSize) {
        this.data = new Entry[mapSize];
        this.size = 0;
    }

    public Entry<K,V> put(K key, V value){
        Entry<K,V> entry = new Entry(key,value);
        for (int i=0;i<size;i++){
            if(data[i].getKey() == key) {
                data[i].setValue(value);
                return entry;
            }
        }
        if(size+1 < data.length){
            data[size++] = entry;
            return entry;
        }
        return null;
    }

    public V get(K key){
        for (int i = 0; i < size; i++) {
            if (data[i].getKey() == key)return data[i].getValue();
        }
        return null;
    }

    public Entry<K,V> unset(K key){
        Entry<K,V> entry = null;
        for (int i = 0; i < size; i++) {
            if (data[i].getKey() == key){
                entry = data[i];
                for (int j = i; j < data.length-1; j++) {
                    data[j] = data[j+1];
                }
                size--;
                return entry;
            }
        }
        return entry;
    }

    public Integer count(V value){
        int count = 0;
        for(Entry entry : data){
            if (entry.getValue() == value)count++;
        }
        return count;
    }

    public Entry<K,V>[] copyEntries(){
        Entry<K,V>[] copy = new Entry[size];
        for (int i = 0; i < size; i++) {
            copy[i] = new Entry(data[i].getKey(), data[i].getValue());
        }
        return copy;
    }

    public void restore(Entry<K,V>[] entries){
        size = entries.length;
        for (int i = 0; i < size; i++) {
            data[i] = new Entry(entries[i].getKey(), entries[i].getValue());
        }
    }

}
