package day17;

import java.util.Arrays;

public class MyArray {
    private Object[]arr;
    private int size;
    private static final int capacity=10;
    public MyArray() {
        arr=new Object[capacity];
    }
    public MyArray(int capacity) {
        if(capacity>0){ arr=new Object[capacity];}
        else if(capacity==0){
            Object []obj={};
            arr=obj;
        }
        else{
            throw new IllegalArgumentException("数组初始值异常");
        }

    }
    public int getSize(){
        return size;
    }
    public boolean add(Object o){
        add(o,arr,size);
        return true;
    }
    public void add(Object o,Object []arr,int s){
        if(s==arr.length){
            arr=grow();
        }
        arr[s]=o;
        size=s+1;
    }
    public Object getIndex(int index){
        if(index<arr.length){
            return arr[index];
        }
        else{
            throw new IllegalArgumentException("索引异常");
        }
    }
    public Object[] grow(){
        return arr= Arrays.copyOf(arr,arr.length+(arr.length>>1));
    }
    public void clear(){
        int n=size;
        size=0;
        for(int i=0;i<n;i++){
            arr[i]=null;
        }
    }
    public void addIndex(int index,Object o){
        if(index>size||index<0){
           throw  new IllegalArgumentException("索引异常");
        }
        if(size==arr.length){
            arr=grow();
        }
        System.arraycopy(arr,index,arr,index+1,size-index);
        arr[index]=o;
        size=size+1;
    }

    public Object removeIndex(int index){
        if(index>size||index<0){
            throw  new IllegalArgumentException("索引异常");
        }
            Object o=arr[index];
            System.arraycopy(arr,index+1,arr,index,size-index);
            arr[arr.length-1]=null;
            size=size-1;
          return o;
    }
}
