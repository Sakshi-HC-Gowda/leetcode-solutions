import java.util.*;

class LRUCache {

    int capacity;

    LinkedHashMap<Integer, Integer> map;

    LRUCache(int capacity) {
        this.capacity = capacity;

        map = new LinkedHashMap<>(capacity, 0.75f, true);
    }

    int get(int key) {

        if (!map.containsKey(key)) {
            return -1;
        }

        return map.get(key);
    }

    void put(int key, int value) {

        map.put(key, value);

        if (map.size() > capacity) {
            int firstKey = map.keySet().iterator().next();

            map.remove(firstKey);
        }
    }
}