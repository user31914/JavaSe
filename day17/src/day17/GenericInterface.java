package day17;

public interface GenericInterface <E>{
    void showValue(E e);
}
class imp<E> implements GenericInterface<E>{
    @Override
    public void showValue(E value) {
        System.out.println(value);
    }
}