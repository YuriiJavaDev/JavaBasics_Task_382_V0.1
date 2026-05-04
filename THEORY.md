## Interfaces from the standard library: Comparable, Serializable, etc.

### 1. The Comparable<T> Interface

Have you ever sorted a list of numbers or strings? Of course you have! Now imagine you have a list of your own objects—for example, a list of students, products, or cats. How will Java know what order to sort them in? That's exactly what the **Comparable<T>** interface is for.

This interface defines the **"natural order"** of objects—that is, the order that is logical for a given data type. For example, for numbers—ascending, for strings—alphabetically, for students—by last name or age (your choice).

#### How Comparable Works

The interface is very simple: it has only one method:

```java
public interface Comparable<T> {
    int compareTo(T o);
}
```

The **compareTo** method must return:

- a negative number if the current object is "less than" the other;
- **0**, if "equal";
- a positive number, if "greater".

#### Example: sorting students by age

Let's add a **Student** class and implement the **Comparable<Student>** interface for it:

```java
public class Student implements Comparable<Student> {
    //“Student objects can be compared with each other”
    private String name;
    private int age;
    
    public Student(String name, int age){
        this.name = name;
        this.age = age;
    }
    
    // Example getters
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    
    @Override
    public int compareTo(Student other){
        // Sort by age (ascending)
        return Integer.compare(this.age, other.age);
    }
    
    @Override
    public String toString(){
        return name + " (" + age + ")";
    }
}
```

- **Why use `Integer.compare(...)`**

👉 Because it's the **safe and correct way to compare two `int`**

**⚠️ What's the problem?**

If the numbers are large:

```java
    int a = Integer.MAX_VALUE;
    int b = -1;
    
    a-b// overflow!
```

👉 The result will be incorrect due to **overflow**

**🔍 If you use `Integer.compare`**

```java
Integer.compare(a,b);
```

👉 The result will be:

```
1
```

✔️ Because `a > b`

✔️ Everything works **correctly**, no surprises

Now we can easily sort an array or list of students:

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Vasya", 20));
        students.add(new Student("Petya", 18));
        students.add(new Student("Masha", 22));
        
        Collections.sort(students); // Works thanks to Comparable!
        
        System.out.println("Sorted students:");
        for (Student s : students) {
        System.out.println(s);
        }
    }
}
```

**Result:**

```
Petya (18)
Vasya (20)
Masha (22)
```

#### Important note

If you implement **Comparable**, try to ensure that **compareTo** works consistently with **equals**. That is, if **a.compareTo(b) == 0**, then a.equals(b) should be **true**. Otherwise, sorting and collections may behave unpredictably, and you'll have cause for philosophical reflection on the meaning of a programmer's life.

- **Collections**

📌 1. There are **collections (data types) - these are where the data is **stored**.

Examples:

- `List` → list
- `Set` → set
- `Map` → dictionary

👉 these are **interfaces**

---

📌 2. There are **classes (implementations) - these are the specific structures we create:

- ArrayList → implementation of `List`
- HashSet → implementation of `Set`
- HashMap → implementation of `Map`

👉 we write:

```java
    List<String> list = new ArrayList<>();
```

---

📌 3. And there's also `Collections` ❗ - a set of ready-made methods for working with collections.

- sort
- shuffle
- find the maximum, etc.

---

**📌 5. Example**

```java
    List<Integer> list = new ArrayList<>();
    list.add(3);
    list.add(1);
    list.add(2);
```

👉 this is **data**

---

Now:

```java
Collections.sort(list);
```

👉 is a **data operation**

---

- **Basic Collections Methods**

**🔹 1. List — the most common**

**✔ Sorting**

```java
Collections.sort(list);
```

---

**✔ Shuffling**

```java
Collections.shuffle(list);
```

---

**✔ Reversing**

```java
Collections.reverse(list);
```

---

**✔ Swapping elements**

```java
Collections.swap(list,0,2);
```

---

**✔ Fill with a value**

```java
Collections.fill(list,0);
```

---

**🔹 2. Search / Analysis**

**✔ Minimum**

```java
Collections.min(list);
```

**✔ Maximum**

```java
Collections.max(list);
```

---

**✔ Element Frequency**

```java
Collections.frequency(list,"A");
```

👉 Number of occurrences

---

**✔ Is there an intersection**

```java
Collections.disjoint(list1,list2);
```

👉 `true` → no common elements

---

**🔹 3. Addition**

**✔ Add multiple elements at once**

```java
Collections.addAll(list,"A","B","C");
```

---

### 2. The Serializable Interface

Serialization is the ability of an object to be converted into a sequence of bytes (for example, to save itself to a file or send it over a network) and then restored back to its original state. Imagine you want to save the state of your game or send an object to the server—serialization is essential.

Java has the Serializable marker interface for this purpose. A marker interface means it doesn't contain any methods, but simply "marks" the class as serializable.

- **📌 What does this mean**

👉 means:

> an object of this class can be saved to a byte stream (e.g., a file) and restored back

---

**📌 Important Features**

- ❌ the interface **contains no methods**
- ❌ nothing needs to be implemented
- ✔ serves as a **label (permission)** for the JVM

---

**📌 How it works**

When called:

```
out.writeObject(obj);
```

Java:

1. Checks:

```
obj instanceof Serializable
```

2. If ❌ no → `NotSerializableException`
3. If ✔ yes → performs serialization

---

**📌 Role in the process**

`Serializable` tells the JVM:

> "use of the built-in serialization mechanism is allowed"
>

---

**📌 What the JVM does**

- reads the object's fields (via reflection)
- writes them in binary form
- when reading:
- creates the object without a constructor
- restores the field values

---

**📌 What is NOT serialized**

- methods
- static fields
- transient fields

---

**📌 Summary**

👉 `Serializable`:

- does not add behavior
- does not contain methods
- is a marker
- is needed to verify and enable serialization

```java
import java.io.Serializable;

public class Student implements Serializable {
    private String name;
    private int age;
    
    // ... rest of the code
}
```

---

#### How to serialize an object

The **ObjectOutputStream** and **ObjectInputStream** classes are used for serialization and deserialization. Example: saving an object to a file and reading it back:

```java
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Student s = new Student("Katya", 19);
        
        // Saving the object to a file
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("student.dat"))) {
            out.writeObject(s);
        }
        
        // Reading the object from a file
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("student.dat"))) {
            Student loaded = (Student) in.readObject();
            System.out.println("Loaded: " + loaded);
        }
    }
}
```

**Note:** All fields of an object (and nested objects) must also be serializable, otherwise an error will occur.

- **Explanation**

---

**📌 What is serialization**

👉 It's the process:

> object → byte stream → file

And deserialization:

> bytes → object

---

**📌 What exactly is saved**

When we do:

```java
out.writeObject(s);
```

👉 The **state of the object** is saved, namely:

- field values (`name`, `age`)
- class information (`Student`)
- object structure

---

🔹 In our case:

```java
Student s=new Student("Katya",19);
```

👉 The file will contain something like this:

```
[class metadata][name="Katya"][age=19]
```

(not as text, but in binary form)

---

**📌 What exactly does Java write**

Java writes:

1. 📦 **class description**
- class name
- version (serialVersionUID)
2. 📦 **object fields**
- `name = "Katya"`
- `age = 19`
3. 📦 **object graph**
- if there are other objects inside → they are also saved

---

📌 How does reading happen?

```java
Student loaded = (Student)in.readObject();
```

👉 Java does the opposite:

---

🔹 Steps:

**1. Reads bytes from the file**

---

**2. Figures out which class is needed**

👉 Looks for the `Student` class in our code

---

**3. Creates an object WITHOUT a constructor**

❗ Important:

👉 The constructor is NOT called

---

**4. Fills in the fields directly**

```
name="Katya"
age=19
```

---

**5. Returns the finished object**

```java
(Student)in.readObject();
```

---

**📌 Why cast is needed**

```
(Student)
```

👉 Because `readObject()` returns:

```
Object
```

---

**📌 Analogy**

👉 Serialization is like: 📸 **taking a snapshot of an object**

👉 Deserialization: 🧩 **reconstructing an object from a snapshot**

#### Why a marker interface is needed

The **Serializable** interface doesn't require you to implement any methods—it simply tells the JVM: "This object can be serialized." If you forget to implement it, attempting serialization will result in a **NotSerializableException**.

---

### 3. Other Important Standard Library Interfaces

#### Cloneable Interface

Another marker interface. Its purpose is to indicate to the JVM that an object can be cloned using the Object.clone() method (the clone() method is defined in the Object class). Without it, attempting to call clone() will throw an exception.

👉 by default:

- makes a bitwise copy of the object
- but ❗ if the class does not implement Cloneable → an exception will be thrown

However, cloning in Java is a tricky topic. The default cloning is a shallow copy, and it is often better to write your own copy methods instead.

```java
public class Student implements Cloneable {
    private String name;
    private int age;
    
    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
```

#### 📌 How to use

```java
    Students1=newStudent("Anna",20);
    Students2=s1.clone();
    
    System.out.println(s1==s2);// false (different objects)
```

- **Cloning Problems**

---

**⚠️ The main problem is shallow copy**

`clone()` makes a **shallow copy**

**👉 What does this mean?**

If there is an object inside:

```java
class Student implements Cloneable {
    private String name;
    private List<String> courses;
}
```

then:

```java
    Student s2 = s1.clone();
```

👉 `courses` will be the **same object** for `s1` and `s2`

---

**❌ Problem**

```java
    s2.getCourses().add("Math");
```

👉 will change for `s1` too 😬

---

**📌 Deep copy**

To fix this:

```java
@Override
public Student clone() {
    try {
        Student copy = (Student) super.clone();
        copy.courses = new ArrayList<>(this.courses); // new copy of the list
        return copy;
    } catch (CloneNotSupportedException e) {
        throw new RuntimeException(e);
    }
}
```

---

**🤔 Why is this even used?**

#### ✔️ When needed:

- quickly copy an object
- when working with collections/caches
- in some older APIs

---

**🚫 Why is it often NOT used**

Because `clone()` has problems:

1. ❌ strange contract (remember about `Cloneable`)
2. ❌ checked exception
3. ❌ easy to forget about deep copy
4. ❌ non-obvious behavior

---

**✅ Modern alternative (better!)**

**✔️ Copy constructor**

```java
public Student(Student other) {
    this.name = other.name;
    this.age = other.age;
}
```

---

**✔️ Factory Method**

```java
public Student copy() {
    return new Student(this.name, this.age);
}
```

---

**💡 Summary**

- `Cloneable` is **permission to clone**
- `clone()`:
- makes **shallow copy**
- requires care
- in real-world practice:
  👉 copy constructors are more commonly used than `clone()`

#### AutoCloseable Interface

This interface contains only one method, **close()**. Any class that implements it can be used in the **try-with-resources** construct—automatically closing resources (e.g., files, streams):

```java
public class MyResource implements AutoCloseable {
    @Override
    public void close() {
        System.out.println("Resource closed!");
    }
}

public class Main {
    public static void main(String[] args) {
        try (MyResource res = new MyResource()) {
            System.out.println("Working with resource");
        }
        // Here, res.close() is called automatically
    }
}
```

**📌 What does try-with-resources do**

```java
    try (MyResource res = new MyResource()) {
        System.out.println("Running");
    }
```

👉 Java automatically does:

```java
MyResource res = new MyResource();
    try {
        System.out.println("Running");
    } finally {
        res.close(); // ALWAYS called
    }
```

---

**🔥 Main advantage**

✔️ The resource is **guaranteed to close**, even if:

```java
    throw new RuntimeException();
```

**📌 An example with real meaning**

The most common case is files:

```java
    try (BufferedReader br = new BufferedReader(new FileReader("file.txt"))) {
        System.out.println(br.readLine());
    }
```

👉 We don't need to write `finally`

**🤔 When to use**

✔️ When there is a resource that needs to be closed:

- file
- database connection
- socket
- stream

---

**🚫 When NOT needed**

❌ For regular objects (Student, User, etc.)

#### Iterable<T> Interface

This interface allows your object to be iterated over in a for-each loop. Contains only one method, **iterator()**, which returns an **Iterator<T>** object.

👉 The meaning of the interface:

> "I can return an iterator object that can iterate over my elements."

```java
public class MyList implements Iterable<String> {
    // ... internal storage
    
    @Override
    public java.util.Iterator<String> iterator() {
        // Return an iterator for iterating over the elements
        return ...;
    }
}
```

All standard collections (ArrayList, HashSet, etc.) implement Iterable, so they can be iterated over using for-each.

**📌 Why is for-each necessary?**

When we write:

```java
    for (String s : myList) {
        System.out.println(s);
    }
```

👉 Java actually rewrites this as:

```java
    Iterator<String> it = myList.iterator();
    
    while (it.hasNext()) {
        String s = it.next();
        System.out.println(s);
    }
```

---

**📌 What does `Iterator`** do?

```java
interface Iterator<T> {
    boolean hasNext();
    T next();
}
```

---

#### 🔍 Its role:

- `hasNext()` → Is there a next element?
- `next()` → Give the next element.

#### **Comparator<T>** Interface

This interface allows you to compare objects **by different rules** without changing the objects themselves. For example, sort students by name instead of age.

```java
import java.util.Comparator;

Comparator<Student> byName = new Comparator<Student>() {
    @Override
    public int compare(Student a, Student b) {
        return a.getName().compareTo(b.getName());
    }
};
```

In modern Java, this is usually done using lambda expressions:

```java
Comparator<Student> byName = (a, b) -> a.getName().compareTo(b.getName());
```

#### Observer, EventListener

These interfaces are used to build the "observer" and "event listener" patterns—when one object reacts to events occurring in another. For example, in graphical interfaces (Swing, JavaFX), button handlers implement the **ActionListener** interface.

### 4. Practice: Implementing Comparable and Serializing an Object

#### Example 1. Comparable for a Custom Class

Let's write a **Book** class that can be sorted by publication year:

```java
public class Book implements Comparable<Book> {
    private String title;
    private int year;
    
    public Book(String title, int year) {
        this.title = title;
        this.year = year;
    }
    
    @Override
    public int compareTo(Book other) {
        return Integer.compare(this.year, other.year);
    }
    
    @Override
    public String toString() {
        return title + " (" + year + ")";
    }
}
```

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Book> books = Arrays.asList(
        new Book("Java for Dummies", 2018),
        new Book("War and Peace", 1869),
        new Book("Harry Potter", 1997)
        );
        Collections.sort(books);
        System.out.println(books);
    }
}
```

**Result:**

```
[War and Peace (1869), Harry Potter (1997), Java for Dummies (2018)]
```

- **Relationship: Book implements Comparable<Book> and Collections.sort(books)**

We have:

```java
    Collections.sort(list);
```

and:

```java
    List<Book>
```

---

**📌 Step 1. What `Collections.sort(list)` requires**

Method:

```java
    Collections.sort(list)
```

👉 Expects:

> a list whose elements can be compared

---

**📌 Step 2. The compiler asks**

Java asks:

> "How do I compare two Books?"

---

**📌 Step 3. There are only 2 options**

**✔ Option 1: Book can compare itself**

```java
public class Book implements Comparable<Book>
```

👉 then there is:

```java
    compareTo(Book other)
```

---

**✔ Option 2: External Comparator**

```java
    Collections.sort(list, (a,b) -> ...)
```

---

**📌 Step 4. We call:**

```java
    Collections.sort(list);
```

👉 We did NOT pass a Comparator

---

**📌 Step 5. So Java concludes:**

> "then Book must be able to compare itself"

---

**📌 Step 6. So it looks for:**

```java
    Comparable<Book>
```

---

**📌 Step 7. If it's not there → error**

```java
    ClassCastException
```

or compile error

---

#### Example 2. Object Serialization

```java
import java.io.*;

public class Book implements Serializable {
    private String title;
    private int year;
    // ... constructor, getters, toString
    
    public Book(String title, int year) {
        this.title = title;
        this.year = year;
    }
    
    @Override
    public String toString() {
        return title + " (" + year + ")";
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Book book = new Book("Java for Dummies", 2018);
        
        // Save the object to a file
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("book.dat"))) {
            out.writeObject(book);
        }
        
        // Read an object from a file
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("book.dat"))) {
            Book loaded = (Book) in.readObject();
            System.out.println("Loaded: " + loaded);
        }
    }
}
```

### 5. Table: Main Interfaces of the Standard Library

| **Interface** | **Purpose** | **Key Methods** | **Usage Example** |
| --- | --- | --- | --- |
| `Comparable<T>` | Natural Object Ordering | `int compareTo(T o)` | List Sorting |
| `Comparator<T>` | Custom Object Comparison | `int compare(T a, T b)` | Sorting by Different Rules |
| `Serializable` | Object Serialization | — (Token) | Saving/Loading Objects |
| `Cloneable` | Cloning Objects | — (Marker) | Creating Object Copies |
| `AutoCloseable` | Automatically Closing Resources | `void close()` | **try-with-resources** |
| `Iterable<T>` | Iterating Over Collections | `Iterator<T> iterator()` | **for-each** Loop |
| Observer / EventListener | Reacting to Events | `update(), actionPerformed` | Event Handling in UI, Patterns |

### 6. Common Mistakes When Working with Standard Interfaces

**Mistake №1: Interface Not Implemented, but Functionality Required.**

For example, if you forgot to implement Serializable and try to serialize an object, you'll get a **NotSerializableException**. The same applies to **Cloneable** and calling **clone()**.

**Mistake №2: Violation of the Comparable and equals contract.**

If a.compareTo(b) == 0, but a.equals(b) is not met, collections may behave strangely. For example, TreeSet may "lose" objects.

**Mistake №3: Shallow Copying During Cloning.**

By default, the clone() method only copies the "surface layer" of an object. If you have fields that reference other objects, they are not copied deeply. This can lead to mysterious bugs.

**Mistake №4: Failure to Follow Try-With-Resources.**

If a class implements AutoCloseable but you don't use it in try-with-resources, you risk forgetting to close the resource—and getting a memory leak or file lock.

**Mistake №5: Incorrect implementation of compareTo or compare.**

If you return only **0** or **1**, rather than a negative / zero / positive number, sorting will not work correctly.
