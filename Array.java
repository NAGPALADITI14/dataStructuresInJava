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
    void display(){
        for(int i : arr){
            System.out.print(i + " ");
        }
        System.out.println();
    }
    public static void main(String[] args){
        Array money = new Array(5);
        money.insert(10);
        money.display();
        money.insert(20);
        money.display();
        money.insertAt(1,15);
        money.display();
        money.insertAt(4,50);
        money.display();

    }
}
