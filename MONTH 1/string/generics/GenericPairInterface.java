package generics;

interface Pair<K, V> {

    K getKey();

    V getValue();
}

class OrderedPair<K, V> implements Pair<K, V> {

    private K key;
    private V value;

    public OrderedPair(K key, V value) {

        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }
}

public class GenericPairInterface {

    public static void main(String[] args) {

        OrderedPair<String, Integer> p =
                new OrderedPair<>("Age", 22);

        System.out.println(p.getKey());
        System.out.println(p.getValue());
    }
}