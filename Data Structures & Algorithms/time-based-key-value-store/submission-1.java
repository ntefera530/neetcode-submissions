class TimeMap {

    HashMap<String, List<Pair<String, Integer>>> map;

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        Pair<String, Integer> pair = new Pair(value, timestamp);
        map.computeIfAbsent(key, k -> new ArrayList<>());
        map.get(key).add(pair);
    }
    
    public String get(String key, int timestamp) {
        if(map.containsKey(key) == false){
            return "";
        }
        List<Pair<String, Integer>> list = map.get(key);

        int low = 0;
        int high = list.size() - 1;
        String out = "";

        while(low <= high){
            int mid = low + (high - low)/2;
            Pair<String, Integer> cur = list.get(mid);

            if(cur.getValue() <= timestamp){
                out = cur.getKey();
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }

        return out;
    }

}

    private static class Pair<K, V> {
        private final K key;
        private final V value;

        public Pair(K key, V value) {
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
