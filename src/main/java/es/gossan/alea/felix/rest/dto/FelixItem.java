package es.gossan.alea.felix.rest.dto;

public class FelixItem<K, V> {
    private K key;
    private V value;

    public FelixItem(K key, V v) {
        this.key = key;
        this.value = v;
    }

    public K getKey() {
        return key;
    }

    public void setKey(K key) {
        this.key = key;
    }

    public V getValue() {
        return value;
    }

    public void setValue(V value) {
        this.value = value;
    }

}
