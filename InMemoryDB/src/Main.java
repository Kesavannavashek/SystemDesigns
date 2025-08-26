public class Main {
    public static void main(String[] args) {
        Manager<String,Integer> manager = new Manager<>();
//        manager.set(1,10);
        manager.set("b",20);
        manager.set("b",30);
        manager.set("a",30);
        manager.unset("b");
        System.out.println(manager.get("b"));
        System.out.println(manager.get("a"));
//        System.out.println(manager.get(1));
        manager.begin();
        manager.set("a",60);
        manager.set("b",10);
        System.out.println(manager.get("b"));
        System.out.println(manager.get("a"));
        manager.rollback();
        System.out.println(manager.get("b"));
        System.out.println(manager.get("a"));
        manager.set("a",60);
        manager.commit();
        manager.rollback();
        System.out.println(manager.get("a"));

    }
}
