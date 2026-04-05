package hwss1501;

public interface manager<T> {
    void add(T item);
    void remove(T item);
    void display();
    void find(int index);
    void filter(int index);
}
