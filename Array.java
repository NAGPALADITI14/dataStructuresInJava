public class Array {
    int[] arr;
    int size;
    Array(int length){
        arr = new int[length];
        size = 0;
    }

    void insert(int value){
        if(size == arr.length){
            System.out.println("Array is full");
            return;
        }
        arr[size] = value;
        size++;
    }

    void insertAt(int idx, int value){
        if(size == arr.length){
            System.out.println("Array is full");
            return;
        }
        if(idx < 0 || idx > size){
            System.out.println("Invalid index");
            return;
        }
        for(int i = size-1; i >= idx;i--){
            arr[i+1] = arr[i];
        }
        arr[idx] = value;
        size++;

    }
    void deleteAt(int idx){
        if(idx < 0 || idx >= size){
            System.out.println("Invalid index");
            return;
        }
        for(int i = idx;i<= size-2;i++){
            arr[i] = arr[i+1];
        }
        arr[size-1] = 0;
        size--;
    }

    int search(int target){
        for(int i = 0;i<size;i++){
            if(arr[i] == target){
                return i;
            }
        }
        return -1;
    }

    void update(int idx, int value){
        if(idx < 0 || idx >= size){
            System.out.println("Invalid index");
            return;
        }
        arr[idx] = value;
        return;
    }
    int get(int idx){
        if(idx < 0 || idx >= size){
            return -1;
        }
        return arr[idx];
    }

    void reverse(){
        int l = 0;
        int r = size-1;
        while(l < r){
            int temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;
            l++;
            r--;
        }
    }

    void resize(int newCapacity){
        if(newCapacity < size){
            System.out.println("Invalid capacity");
            return;
        }
        // when newCapacity is of existing size -> no need of change
        if(newCapacity == size){
            return;
        }
        int[] a = new int[newCapacity];
        for(int i=0;i<size;i++){
            a[i] = arr[i];
        }
        arr = a;
    }
    void display(){
        for(int i : arr){
            System.out.print(i + " ");
        }
        System.out.println();
    }
    public static void main(String[] args){
        Array money = new Array(10);
        for(int i=0;i<10;i++){
            money.insert(10 * (i+1));
        }
        money.display();

        System.out.println(money.search(15));
        System.out.println(money.search(10));

        money.update(2,25);
        money.display();

        System.out.println(money.get(10));
        money.reverse();
        money.display();

        money.resize(5);
        money.display();
    }
}
