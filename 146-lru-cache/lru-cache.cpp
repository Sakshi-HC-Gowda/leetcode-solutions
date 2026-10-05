class LRUCache {
public:
    int capacity;
    list<pair<int, int>> dll;
    unordered_map<int,list<pair<int,int>>::iterator> mp;

    LRUCache(int capacity) {
        this->capacity = capacity;
    }
    
    int get(int key) {
        if (mp.find(key) == mp.end())
        return -1;
        auto it = mp[key];

        int value = it->second;

        // Move to front = most recently used
        dll.erase(it);
        dll.push_front({key, value});
        mp[key] = dll.begin();

        return value;
    }

    void put(int key, int value) {

        // Key already exists
        if (mp.find(key) != mp.end()) {
            dll.erase(mp[key]);
        }

        // Insert as most recently used
        dll.push_front({key, value});
        mp[key] = dll.begin();

        // Remove least recently used
        if (dll.size() > capacity) {
            auto last = dll.back();
            mp.erase(last.first);
            dll.pop_back();
        }
    }
};