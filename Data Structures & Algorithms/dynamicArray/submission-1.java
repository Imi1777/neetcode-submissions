class DynamicArray {
    private int[] arr;
    private int length;
    private int capacity;

    public DynamicArray(int capacity) {
     this.capacity = capacity;
     this.arr = new int [this.capacity];
     this.length = 0;

    }

    public int get(int i) {
     return this.arr[i];
    
    }

    public void set(int i, int n) {
     this.arr[i] = n;
    }

    public void pushback(int n) {
    if(length < capacity){
        this.arr[this.length] = n;
        this.length++;
    } else{
        resize();
        this.arr[this.length] = n;
        this.length++;
    }
    }

    public int popback() {
    int num = arr[length - 1];
    length--;
    return num;
    }

    private void resize() {
      // Step 1: Create a new array with double capacity
    int[] newArr = new int[this.capacity * 2];

    // Step 2: Copy existing elements into the new array
    for (int i = 0; i < this.length; i++) {
        newArr[i] = this.arr[i];
    }

    // Step 3: Point arr to the new array
    this.arr = newArr;

    // Step 4: Update the capacity
    this.capacity *= 2;
    }

    public int getSize() {
        return this.length;

    }

    public int getCapacity() {
      return this.capacity;
    }
}
