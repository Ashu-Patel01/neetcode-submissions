class MyHashSet {
    int[] MyHashSet = new int[1000001];
    public MyHashSet() {
        Arrays.fill(MyHashSet, -1);
    }
    
    public void add(int key) {
        MyHashSet[key] = key;
    }
    
    public void remove(int key) {
        MyHashSet[key] = -1;
    }
    
    public boolean contains(int key) {
        if(MyHashSet[key]==key){
            return true;
        }else{
            return false;
        }
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */