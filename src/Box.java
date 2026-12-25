public class Box {
    private int size;
    public Box(int size) { this.size = size; }
    public void setWrong(int size) { size = size; }
    public void setRight(int size) { this.size = size; }
    public int getSize() { return size; }
    public void grow() { int size = 100; size++; }
    public boolean same(Box other) { return this.size == other.size; }
}
