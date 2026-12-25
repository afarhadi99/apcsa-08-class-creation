# Scope Tracing (S44 homework)

Predict every output **before** you run anything. All six snippets use this class, which is already in `src/Box.java`. To check, paste a snippet into the `main` method of `src/ScopeCheck.java`.

```java
public class Box {
    private int size;
    public Box(int size) { this.size = size; }
    public void setWrong(int size) { size = size; }
    public void setRight(int size) { this.size = size; }
    public int getSize() { return size; }
    public void grow() { int size = 100; size++; }
    public boolean same(Box other) { return this.size == other.size; }
}
```

## Snippet 1

```java
Box a = new Box(5);
System.out.println(a.getSize());
```

**My prediction:**

**Actual output:**


## Snippet 2

```java
Box a = new Box(5);
a.setWrong(9);
System.out.println(a.getSize());
```

**My prediction:**

**Actual output:**


## Snippet 3

```java
Box a = new Box(5);
a.setRight(9);
System.out.println(a.getSize());
```

**My prediction:**

**Actual output:**


## Snippet 4

```java
Box a = new Box(5);
a.grow();
System.out.println(a.getSize());
```

**My prediction:**

**Actual output:**


## Snippet 5

```java
Box a = new Box(3);
Box b = new Box(7);
a.setWrong(7);
System.out.println(a.same(b));
a.setRight(7);
System.out.println(a.same(b));
```

**My prediction:**

**Actual output:**


## Snippet 6

```java
int total = 10;
for (int i = 1; i <= 3; i++) {
    int step = i * 2;
    total += step;
}
System.out.println(total);
// What happens if you add System.out.println(step); here?
```

**My prediction:**

**Actual output:**

## Which snippet surprised you most, and why?
