public class Trancation<K,V> {
    Entry<K,V>[][] stack;
    int top;

    public Trancation(int size) {
        this.stack = new Entry[size][];
        this.top = -1;
    }

    public void push(Entry<K,V>[] snapshot){
        stack[++top] = snapshot;
    }

    public Entry<K,V>[] pop(){
        if(top == -1)return null;
        return stack[top--];
    }

    public void clear(){
        top = -1;
    }

}
