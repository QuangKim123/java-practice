# 📚 Java Question Banking — 100 Câu Hỏi Phỏng Vấn Java (Chi Tiết)

> Tổng hợp **100 câu hỏi phỏng vấn Java** phổ biến nhất, được phân loại theo **10 chủ đề**, giải thích **chi tiết** kèm ví dụ code, bảng so sánh, ưu nhược điểm, và **chú thích cập nhật Java phiên bản mới** (Java 17 – 26).

> [!TIP]
> **Java versions tham khảo:** Java 21 (LTS), Java 25 (LTS mới nhất), Java 26 (latest release tính đến 08/2026).
> Các tính năng mới sẽ được đánh dấu bằng 🆕 cùng phiên bản Java tương ứng.

---

## Mục Lục

1. [Java Core & OOP](#1-java-core--oop)
2. [Collection Framework](#2-collection-framework)
3. [Concurrency](#3-concurrency)
4. [JVM & Memory](#4-jvm--memory)
5. [Spring Framework](#5-spring-framework)
6. [Spring Security](#6-spring-security)
7. [JPA & Hibernate](#7-jpa--hibernate)
8. [Transaction](#8-transaction)
9. [Database & SQL](#9-database--sql)
10. [Microservice & System Design](#10-microservice--system-design)
11. [Bonus: DDD (Domain-Driven Design)](#bonus-ddd-domain-driven-design)
12. [Bonus: TDD (Test-Driven Development)](#bonus-tdd-test-driven-development)
13. [🎯 Bonus: Spring Batch — Xử lý hàng loạt](#-bonus-spring-batch--xử-lý-hàng-loạt)
14. [🎯 Bonus: Pro*C & Oracle Migration](#-bonus-proc--oracle-migration)
15. [🎯 Bonus: Oracle Database nâng cao](#-bonus-oracle-database-nâng-cao)

---

## 1. Java Core & OOP

### Câu 1: OOP là gì?

**OOP (Object-Oriented Programming)** là lập trình hướng đối tượng, dựa trên 4 trụ cột chính:

| Tính chất | Ý nghĩa | Ví dụ thực tế |
|---|---|---|
| **Encapsulation** | Đóng gói dữ liệu, ẩn chi tiết bên trong | Private field + public getter/setter |
| **Inheritance** | Kế thừa thuộc tính và phương thức từ class cha | `Dog extends Animal` |
| **Polymorphism** | Đa hình — cùng method nhưng hành vi khác nhau | `animal.speak()` → "Gâu gâu" hoặc "Meo meo" |
| **Abstraction** | Trừu tượng hóa — chỉ lộ ra cái cần thiết | Interface chỉ khai báo method, không cần biết bên trong |

**Mục tiêu:** Tái sử dụng code, dễ maintain, dễ mở rộng.

```java
// Ví dụ minh họa đầy đủ 4 tính chất OOP
public abstract class Animal {           // ABSTRACTION
    private String name;                  // ENCAPSULATION — ẩn field

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {             // expose qua getter
        return name;
    }

    public abstract void speak();         // ABSTRACTION — bắt buộc class con implement
}

public class Dog extends Animal {         // INHERITANCE — kế thừa Animal
    public Dog(String name) { super(name); }

    @Override
    public void speak() {                 // POLYMORPHISM — hành vi riêng
        System.out.println(getName() + " nói: Gâu gâu!");
    }
}

public class Cat extends Animal {         // INHERITANCE
    public Cat(String name) { super(name); }

    @Override
    public void speak() {                 // POLYMORPHISM
        System.out.println(getName() + " nói: Meo meo!");
    }
}

// Sử dụng polymorphism
Animal animal = new Dog("Rex");
animal.speak(); // "Rex nói: Gâu gâu!" — runtime quyết định method nào chạy
```

---

### Câu 2: Encapsulation là gì?

**Encapsulation** là ẩn dữ liệu bên trong object và chỉ expose thông qua method (getter/setter).

**Tại sao cần Encapsulation?**

| Lợi ích | Giải thích |
|---|---|
| **Kiểm soát dữ liệu** | Validation trong setter ngăn data bất hợp lệ |
| **Giảm coupling** | Class bên ngoài không phụ thuộc vào internal implementation |
| **Dễ thay đổi** | Thay đổi internal mà không ảnh hưởng code bên ngoài |
| **Bảo mật** | Không cho phép truy cập trực tiếp vào dữ liệu nhạy cảm |

```java
public class BankAccount {
    private double balance;        // ẩn field — không ai truy cập trực tiếp được
    private String accountNumber;

    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;           // chỉ cho đọc, không cho sửa trực tiếp
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Số tiền phải > 0");
        }
        this.balance += amount;   // kiểm soát dữ liệu — chỉ cho nạp số dương
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Không đủ số dư");
        }
        this.balance -= amount;   // validate trước khi thao tác
    }
}
```

> [!NOTE]
> 🆕 **Java 16+: Record** cung cấp encapsulation tự động cho immutable data. Record tự sinh getter, `equals()`, `hashCode()`, `toString()`:
> ```java
> public record Point(int x, int y) { }
> // Tự động có: x(), y(), equals(), hashCode(), toString()
> // Các field là final và private — encapsulation sẵn
> ```

---

### Câu 3: Interface vs Abstract class?

| Tiêu chí | Interface | Abstract class |
|---|---|---|
| Multiple inheritance | ✅ Hỗ trợ (implement nhiều interface) | ❌ Chỉ extends 1 class |
| Mục đích | Define **contract** (hợp đồng) | Shared **behavior** (hành vi chung) |
| State (field) | Chỉ `static final` constants | Có thể có instance field |
| Constructor | ❌ Không | ✅ Có |
| Coupling | **Loose** coupling | **Tighter** coupling |
| Default method | ✅ (Java 8+) | ✅ |
| Access modifier | `public` (implicit) | Bất kỳ (`private`, `protected`...) |

**Khi nào dùng gì?**
- **Interface:** Khi nhiều class không liên quan cần cùng khả năng (VD: `Flyable`, `Serializable`)
- **Abstract class:** Khi các class có quan hệ IS-A và cần chia sẻ code chung (VD: `Bird` → `Eagle`, `Penguin`)

```java
// Interface — define contract
public interface Flyable {
    void fly();                             // abstract method

    default void land() {                   // Java 8+: default method
        System.out.println("Đang hạ cánh");
    }

    static boolean canFly(Object obj) {     // Java 8+: static method
        return obj instanceof Flyable;
    }

    private void logFlight() {              // Java 9+: private method
        System.out.println("Logging flight");
    }
}

// Abstract class — shared behavior
public abstract class Bird {
    protected String name;
    protected String color;

    public Bird(String name, String color) {  // có constructor
        this.name = name;
        this.color = color;
    }

    public void eat() {                       // method có logic chung
        System.out.println(name + " đang ăn");
    }

    public abstract void sing();              // bắt buộc class con implement
}

// Dùng cả hai
public class Eagle extends Bird implements Flyable {
    public Eagle(String name) { super(name, "Nâu"); }

    @Override
    public void sing() { System.out.println(name + ": Chíu chíu"); }

    @Override
    public void fly() { System.out.println(name + ": Bay cao!"); }
}
```

> [!NOTE]
> 🆕 **Java 17+: Sealed Classes** cho phép giới hạn class nào được implement/extend:
> ```java
> public sealed interface Shape permits Circle, Rectangle, Triangle { }
> // CHỈ Circle, Rectangle, Triangle được implement Shape
> // → Compiler biết hết tất cả subtypes → pattern matching mạnh hơn
> ```

---

### Câu 4: Composition tốt hơn Inheritance khi nào?

Khi muốn:
- **Giảm coupling** — không phụ thuộc vào class cha
- **Tránh hierarchy phức tạp** — không cần chuỗi kế thừa sâu
- **Linh hoạt behavior runtime** — thay đổi hành vi lúc chạy
- **Tránh fragile base class problem** — thay đổi class cha không gây lỗi class con

> **"Favor composition over inheritance."** — Gang of Four

```java
// ❌ Inheritance — cứng nhắc, fragile base class problem
public class FlyingFish extends Fish {
    // Fish kế thừa từ Animal, bây giờ muốn fly thì sao?
    // Không thể extends cả Fish và Bird (Java không có multiple class inheritance)
}

// ✅ Composition — linh hoạt, thay đổi behavior runtime
public interface SwimBehavior {
    void swim();
}

public interface FlyBehavior {
    void fly();
}

public class FlyingFish {
    private SwimBehavior swimBehavior;  // HAS-A thay vì IS-A
    private FlyBehavior flyBehavior;

    public FlyingFish(SwimBehavior swim, FlyBehavior fly) {
        this.swimBehavior = swim;
        this.flyBehavior = fly;
    }

    public void swim() { swimBehavior.swim(); }
    public void fly() { flyBehavior.fly(); }

    // Có thể thay đổi behavior lúc runtime!
    public void setFlyBehavior(FlyBehavior fly) {
        this.flyBehavior = fly;
    }
}
```

**So sánh:**

| Tiêu chí | Inheritance (IS-A) | Composition (HAS-A) |
|---|---|---|
| Quan hệ | "Là một" (Dog IS-A Animal) | "Có một" (Car HAS-A Engine) |
| Flexibility | Cố định compile time | Thay đổi được runtime |
| Coupling | Chặt | Lỏng |
| Reusability | Chỉ trong hierarchy | Bất kỳ class nào |

---

### Câu 5: Overloading vs Overriding?

| Tiêu chí | Overloading | Overriding |
|---|---|---|
| Thời điểm | **Compile time** (static dispatch) | **Runtime** (dynamic dispatch) |
| Cùng method name | ✅ | ✅ |
| Parameter | **Khác** nhau (số lượng hoặc kiểu) | **Giống** nhau (cùng signature) |
| Return type | Có thể khác | Phải giống hoặc covariant |
| Xảy ra ở | Cùng 1 class (hoặc class con) | Class con override class cha |
| Annotation | Không cần | `@Override` (khuyến khích) |

```java
public class Calculator {
    // OVERLOADING — cùng tên, khác parameter
    public int add(int a, int b) { return a + b; }
    public double add(double a, double b) { return a + b; }
    public int add(int a, int b, int c) { return a + b + c; }
}

public class Animal {
    public void speak() { System.out.println("..."); }
}

public class Cat extends Animal {
    // OVERRIDING — ghi đè method của class cha
    @Override
    public void speak() { System.out.println("Meo meo!"); }
}

// Compile time: compiler chọn add(int,int) hay add(double,double) dựa trên argument type
// Runtime: JVM chọn Cat.speak() hay Animal.speak() dựa trên actual object type
Animal animal = new Cat();
animal.speak(); // "Meo meo!" — runtime polymorphism
```

---

### Câu 6: `final` keyword dùng để làm gì?

| Dùng với | Ý nghĩa | Ví dụ |
|---|---|---|
| `final variable` | Không thể gán lại giá trị | `final int MAX = 100;` |
| `final method` | Không thể override | Class con không ghi đè được |
| `final class` | Không thể kế thừa | `String`, `Integer` là final class |
| `final parameter` | Tham số không thể thay đổi trong method | `void foo(final int x)` |

```java
public final class Constants {        // không thể extends
    public static final double PI = 3.14159; // hằng số — convention: ALL_CAPS

    public final void display() {     // không thể override
        System.out.println("PI = " + PI);
    }
}

// final với reference type — reference không đổi, nhưng object vẫn mutable!
final List<String> list = new ArrayList<>();
list.add("Hello");        // ✅ OK — modify object
// list = new ArrayList<>(); // ❌ Compile error — không thể gán lại reference

// final trong lambda — effectively final
String name = "Alice";    // effectively final (không bị gán lại)
Runnable r = () -> System.out.println(name); // OK
```

---

### Câu 7: `static` được khởi tạo khi nào?

`static` field/block được khởi tạo **khi class được load vào JVM lần đầu** bởi ClassLoader.

**Thứ tự khởi tạo:**
1. Static fields (theo thứ tự khai báo)
2. Static blocks (theo thứ tự khai báo)
3. → Chỉ chạy **1 lần duy nhất** trong toàn bộ lifecycle

```java
public class Config {
    // 1. Static field — khởi tạo trước
    public static final String APP_NAME = "MyApp";

    // 2. Static block — chạy sau static fields
    static {
        System.out.println("Static block 1 chạy!");
        System.out.println("APP_NAME = " + APP_NAME);
    }

    static {
        System.out.println("Static block 2 chạy!"); // nhiều static block OK
    }

    public Config() {
        System.out.println("Constructor chạy!"); // chạy mỗi lần new
    }
}

// Khi gọi Config.APP_NAME lần đầu:
// Output:
// Static block 1 chạy!
// APP_NAME = MyApp
// Static block 2 chạy!
```

**Static method không thể truy cập instance member:**
```java
public class Example {
    private int instanceVar = 10;
    private static int staticVar = 20;

    public static void staticMethod() {
        System.out.println(staticVar);     // ✅ OK
        // System.out.println(instanceVar); // ❌ Compile error
        // — static method không có "this", không biết instance nào
    }
}
```

---

### Câu 8: Tại sao String là immutable?

**String immutable** (bất biến) mang lại:

| Lợi ích | Giải thích chi tiết |
|---|---|
| **Thread-safe** | Nhiều thread đọc an toàn, không cần sync — vì không ai thay đổi được |
| **Security** | URL, password, class name không bị thay đổi ngầm sau khi tạo |
| **String pool** | JVM cache String trong pool → tiết kiệm memory, vì biết chắc giá trị không đổi |
| **Hashcode ổn định** | Hashcode được tính 1 lần và cache → dùng làm key HashMap an toàn |
| **Class loading** | Class name là String, nếu mutable thì class loading sẽ không an toàn |

```java
// String Pool (String Intern Pool)
String s1 = "Hello";            // tạo trong pool
String s2 = "Hello";            // REUSE từ pool — không tạo mới
System.out.println(s1 == s2);   // true — cùng reference (cùng object trong pool)

String s3 = new String("Hello"); // tạo object MỚI trên heap (ngoài pool)
System.out.println(s1 == s3);    // false — khác reference
System.out.println(s1.equals(s3)); // true — cùng giá trị

// Immutable — mọi thao tác tạo object MỚI
String s4 = s1 + " World";      // tạo object MỚI, s1 KHÔNG bị thay đổi
System.out.println(s1);          // vẫn là "Hello"

// StringBuilder — mutable alternative (cho string concatenation trong loop)
StringBuilder sb = new StringBuilder("Hello");
sb.append(" World");             // modify chính object, không tạo mới
System.out.println(sb.toString()); // "Hello World"
```

> [!NOTE]
> 🆕 **Java 13+: Text Block** (`"""`) giúp viết multi-line string dễ dàng hơn:
> ```java
> String json = """
>     {
>         "name": "Alice",
>         "age": 25
>     }
>     """;
> ```
>
> 🆕 **Java 21+: String Templates** (preview) cho phép interpolation:
> ```java
> String name = "Alice";
> int age = 25;
> // String Templates (preview feature)
> String message = STR."Hello \{name}, bạn \{age} tuổi!";
> ```

---

### Câu 9: `==` vs `equals()`

| `==` | `equals()` |
|---|---|
| So sánh **reference** (địa chỉ bộ nhớ) | So sánh **giá trị logic** |
| Kiểm tra 2 biến có trỏ đến **cùng 1 object** không | Kiểm tra 2 object có **bằng nhau về mặt logic** không |
| Dùng cho **primitive** (so sánh value) và **reference** (so sánh address) | Chỉ dùng cho **object** — phải override để custom logic |
| Không thể override | **Nên override** cùng `hashCode()` |

```java
// Với primitive — == so sánh value
int a = 5, b = 5;
System.out.println(a == b);    // true — cùng value

// Với object — == so sánh reference
String s1 = new String("Hello");
String s2 = new String("Hello");
System.out.println(s1 == s2);      // false — khác reference (2 object khác nhau)
System.out.println(s1.equals(s2)); // true  — cùng giá trị logic

// Integer cache pool: -128 đến 127 được cache
Integer x = 127;
Integer y = 127;
System.out.println(x == y);       // true — cùng cached object

Integer p = 128;
Integer q = 128;
System.out.println(p == q);       // false — ngoài cache range, 2 object khác nhau
System.out.println(p.equals(q));  // true  — cùng giá trị
```

---

### Câu 10: `hashCode()` và `equals()` liên quan gì?

**Contract bắt buộc (quy tắc không được vi phạm):**

> 1. Nếu `a.equals(b) == true` → `a.hashCode() == b.hashCode()` **phải đúng**
> 2. Nếu `a.hashCode() != b.hashCode()` → `a.equals(b)` **phải là false**
> 3. Nếu `a.hashCode() == b.hashCode()` → `a.equals(b)` **có thể true hoặc false** (collision)

**Tại sao quan trọng?**
- `HashMap`, `HashSet` dùng `hashCode()` để tìm **bucket**
- Sau đó dùng `equals()` để tìm **chính xác** phần tử trong bucket
- Nếu vi phạm contract → `HashMap`/`HashSet` hoạt động sai!

```java
public class Student {
    private int id;
    private String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;                       // cùng reference
        if (o == null || getClass() != o.getClass()) return false;
        Student s = (Student) o;
        return id == s.id && Objects.equals(name, s.name); // so sánh logic
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);                    // PHẢI override cùng equals
    }
}

// Nếu KHÔNG override hashCode:
Set<Student> set = new HashSet<>();
set.add(new Student(1, "Alice"));
set.contains(new Student(1, "Alice")); // FALSE! — vì hashCode khác → khác bucket → không tìm thấy

// Khi override CẢ HAI:
set.contains(new Student(1, "Alice")); // TRUE — cùng hashCode → cùng bucket → equals true
```

> [!NOTE]
> 🆕 **Java 16+: Record** tự động generate `equals()` và `hashCode()` dựa trên tất cả component fields:
> ```java
> public record Student(int id, String name) { }
> // equals() và hashCode() tự động — không cần viết thủ công!
> new Student(1, "Alice").equals(new Student(1, "Alice")); // true
> ```

---

## 2. Collection Framework

### Câu 11: ArrayList vs LinkedList? (Chi tiết)

#### **ArrayList — Dynamic Array**

**Cấu trúc bên trong:** Mảng `Object[]` có khả năng tự mở rộng (grow). Khi full, tạo mảng mới lớn hơn (thường 1.5x) và copy toàn bộ phần tử sang.

```
ArrayList internal:
┌───┬───┬───┬───┬───┬───┬───┬───┐
│ A │ B │ C │ D │ E │   │   │   │  ← Object[] array
└───┴───┴───┴───┴───┴───┴───┴───┘
  0   1   2   3   4   5   6   7    ← index
                      ↑
                    size=5, capacity=8

Khi add("F"):
┌───┬───┬───┬───┬───┬───┬───┬───┐
│ A │ B │ C │ D │ E │ F │   │   │  ← thêm tại index 5, O(1)
└───┴───┴───┴───┴───┴───┴───┴───┘

Khi add(2, "X") — insert ở giữa:
┌───┬───┬───┬───┬───┬───┬───┬───┐
│ A │ B │ X │ C │ D │ E │ F │   │  ← phải SHIFT C,D,E,F sang phải → O(n)
└───┴───┴───┴───┴───┴───┴───┴───┘
```

**Các method chính của ArrayList:**

| Method | Mô tả | Time Complexity |
|---|---|---|
| `add(E e)` | Thêm phần tử vào cuối | **O(1)** amortized |
| `add(int index, E e)` | Chèn tại vị trí | **O(n)** — phải shift |
| `get(int index)` | Lấy phần tử theo index | **O(1)** — random access |
| `set(int index, E e)` | Thay thế phần tử | **O(1)** |
| `remove(int index)` | Xóa theo index | **O(n)** — phải shift |
| `remove(Object o)` | Xóa theo giá trị | **O(n)** — tìm + shift |
| `contains(Object o)` | Kiểm tra tồn tại | **O(n)** — linear search |
| `size()` | Số phần tử | **O(1)** |
| `isEmpty()` | Kiểm tra rỗng | **O(1)** |
| `indexOf(Object o)` | Tìm vị trí đầu tiên | **O(n)** |
| `clear()` | Xóa tất cả | **O(n)** |
| `toArray()` | Chuyển thành mảng | **O(n)** |

#### **LinkedList — Doubly Linked List**

**Cấu trúc bên trong:** Chuỗi các **Node**, mỗi node chứa: `prev` (trỏ node trước), `item` (dữ liệu), `next` (trỏ node sau).

```
LinkedList internal (Doubly Linked List):

  head                                                          tail
   ↓                                                             ↓
┌──────────┐    ┌──────────┐    ┌──────────┐    ┌──────────┐
│prev: null│←──→│prev: [A] │←──→│prev: [B] │←──→│prev: [C] │
│item: "A" │    │item: "B" │    │item: "C" │    │item: "D" │
│next: [B] │    │next: [C] │    │next: [D] │    │next: null│
└──────────┘    └──────────┘    └──────────┘    └──────────┘
    Node 0          Node 1          Node 2          Node 3

Khi addFirst("X") — thêm đầu:
┌──────────┐    ┌──────────┐    ┌──────────┐    ...
│prev: null│←──→│prev: [X] │←──→│prev: [A] │
│item: "X" │    │item: "A" │    │item: "B" │
│next: [A] │    │next: [B] │    │next: [C] │
└──────────┘    └──────────┘    └──────────┘
 Chỉ cần đổi 2 pointer → O(1)

Khi get(2) — random access:
Phải đi từ head → node 0 → node 1 → node 2 → O(n)
(hoặc từ tail nếu index > size/2 — Optimization của Java)
```

**Các method chính của LinkedList:**

| Method | Mô tả | Time Complexity |
|---|---|---|
| `add(E e)` / `addLast(E e)` | Thêm vào cuối | **O(1)** |
| `addFirst(E e)` | Thêm vào đầu | **O(1)** |
| `add(int index, E e)` | Chèn tại vị trí | **O(n)** — phải traverse đến vị trí |
| `get(int index)` | Lấy phần tử theo index | **O(n)** — phải traverse |
| `getFirst()` / `getLast()` | Lấy đầu / cuối | **O(1)** |
| `set(int index, E e)` | Thay thế | **O(n)** — traverse trước |
| `remove()` / `removeFirst()` | Xóa đầu | **O(1)** |
| `removeLast()` | Xóa cuối | **O(1)** |
| `remove(int index)` | Xóa theo index | **O(n)** — traverse |
| `contains(Object o)` | Kiểm tra tồn tại | **O(n)** |
| `peek()` / `poll()` | Queue operations | **O(1)** |
| `push()` / `pop()` | Stack operations | **O(1)** |

> [!IMPORTANT]
> LinkedList implement cả `List`, `Deque`, và `Queue` interface — nên có thể dùng như **List**, **Stack**, hoặc **Queue**.

#### **So sánh tổng hợp:**

| Tiêu chí | ArrayList | LinkedList |
|---|---|---|
| Cấu trúc dữ liệu | Dynamic array | Doubly linked list |
| Random access `get(i)` | ✅ **O(1)** | ❌ **O(n)** |
| Insert/Delete đầu | ❌ **O(n)** (shift) | ✅ **O(1)** |
| Insert/Delete cuối | ✅ **O(1)** amortized | ✅ **O(1)** |
| Insert/Delete giữa | ❌ **O(n)** (shift) | **O(n)** traverse + **O(1)** unlink |
| Memory | Ít hơn (chỉ data + ít overhead) | Nhiều hơn (~40 bytes/node: prev + next + header) |
| Cache locality | ✅ Tốt (contiguous memory) | ❌ Kém (scattered memory) |
| Iterator performance | Tốt | Tốt |
| Thread-safe | ❌ | ❌ |
| Implements | `List`, `RandomAccess` | `List`, `Deque`, `Queue` |

**Khi nào dùng gì?**

| Tình huống | Chọn |
|---|---|
| Truy cập phần tử theo index thường xuyên | **ArrayList** |
| Duyệt danh sách (iteration) | **ArrayList** (cache-friendly) |
| Insert/delete ở đầu nhiều | **LinkedList** |
| Cần dùng như Queue/Stack/Deque | **LinkedList** |
| Hầu hết các trường hợp khác | **ArrayList** (default choice) |

```java
// ArrayList — dùng khi cần random access
List<String> arrayList = new ArrayList<>();
arrayList.add("A");
arrayList.add("B");
arrayList.add("C");
String item = arrayList.get(1);    // O(1) — truy cập trực tiếp qua index

// LinkedList — dùng khi cần insert/delete đầu-cuối nhiều hoặc làm Queue
LinkedList<String> linkedList = new LinkedList<>();
linkedList.addFirst("X");          // O(1) — thêm đầu
linkedList.addLast("Y");           // O(1) — thêm cuối
linkedList.removeFirst();          // O(1) — xóa đầu

// LinkedList làm Queue (FIFO)
Queue<String> queue = new LinkedList<>();
queue.offer("Task 1");             // enqueue
queue.offer("Task 2");
String next = queue.poll();        // dequeue → "Task 1"

// LinkedList làm Stack (LIFO)
Deque<String> stack = new LinkedList<>();
stack.push("Frame 1");             // push
stack.push("Frame 2");
String top = stack.pop();          // pop → "Frame 2"
```

> [!TIP]
> **Trong thực tế:** `ArrayList` được dùng nhiều hơn ~95% trường hợp vì cache locality tốt hơn (CPU cache line). Chỉ dùng `LinkedList` khi thực sự cần Queue/Deque hoặc insert/delete đầu list rất thường xuyên.
>
> 🆕 **Java 21+:** Nếu cần immutable list, dùng `List.of()` (Java 9+):
> ```java
> List<String> immutableList = List.of("A", "B", "C"); // unmodifiable
> ```
>
> 🆕 **Java 21+: Sequenced Collections** — interface mới thống nhất truy cập first/last cho mọi ordered collection:
> ```java
> SequencedCollection<String> seq = new ArrayList<>(List.of("A", "B", "C"));
> seq.getFirst();   // "A"
> seq.getLast();     // "C"
> seq.reversed();   // reversed view
> ```

---

### Câu 12: HashMap hoạt động thế nào?

**Quy trình `put(key, value)` chi tiết:**

1. Tính `hashCode()` của key → spread bằng `(h = key.hashCode()) ^ (h >>> 16)`
2. Xác định **bucket index**: `index = hash & (n - 1)` (n = capacity, luôn là power of 2)
3. Nếu bucket trống → tạo Node mới đặt vào
4. Nếu bucket đã có entry (**collision**):
   - **Java 7:** Linked list (head insertion)
   - **Java 8+:** Linked list → **Red-black tree** khi ≥ 8 node (TREEIFY_THRESHOLD)
   - Duyệt qua chain, nếu key trùng (equals) → update value
5. Nếu `size > capacity × loadFactor` → **resize** (tăng gấp đôi capacity)

```
HashMap internal structure (Java 8+):

Bucket Array (Node<K,V>[] table):
┌───────┬───────┬───────┬───────┬───────┬───────┐
│   0   │   1   │   2   │   3   │   4   │  ...  │
│ null  │ Entry │ null  │ Entry │ null  │       │
└───────┴───┬───┴───────┴───┬───┴───────┴───────┘
            │               │
        ┌───▼───┐       ┌───▼───┐
        │"Alice"│       │"Bob"  │
        │  =90  │       │  =85  │
        │ next──│──┐    └───────┘
        └───────┘  │
                ┌──▼────┐
                │"Dave" │  ← collision: linked list
                │  =78  │
                │ next=∅│
                └───────┘

Khi linked list ≥ 8 nodes → chuyển thành Red-Black Tree → O(log n) thay vì O(n)
```

```java
Map<String, Integer> map = new HashMap<>();
map.put("Alice", 90);   // hash("Alice") → bucket 1 → đặt entry
map.put("Bob", 85);     // hash("Bob")   → bucket 3 → đặt entry
map.put("Alice", 95);   // hash("Alice") → bucket 1 → key trùng → UPDATE value 90→95

Integer score = map.get("Alice"); // hash → bucket 1 → equals check → return 95

// Các method quan trọng
map.containsKey("Alice");                     // true — O(1)
map.containsValue(95);                        // true — O(n) phải scan hết
map.getOrDefault("Unknown", 0);              // 0 — trả default nếu key không tồn tại
map.putIfAbsent("Charlie", 88);              // chỉ put nếu chưa có
map.computeIfAbsent("Delta", k -> k.length()); // compute value nếu chưa có
map.forEach((k, v) -> System.out.println(k + "=" + v));
```

---

### Câu 13: Load Factor là gì?

**Load factor** xác định khi nào HashMap cần **resize** (tăng gấp đôi capacity).

- Mặc định: **0.75** (trade-off tốt giữa space và time)
- Công thức: `size > capacity × loadFactor` → **resize**
- Resize rất tốn performance (rehash toàn bộ entries)

| Load Factor | Ý nghĩa |
|---|---|
| **Cao hơn** (0.9) | Tiết kiệm memory, nhưng nhiều collision hơn → chậm |
| **Thấp hơn** (0.5) | Ít collision, nhanh hơn, nhưng tốn memory |
| **0.75** (default) | Cân bằng tốt nhất giữa performance và memory |

```java
// Default: capacity = 16, loadFactor = 0.75
// Resize khi size > 16 * 0.75 = 12 → mở rộng capacity lên 32
Map<String, Integer> map = new HashMap<>(16, 0.75f);

// Custom: biết trước số phần tử → tránh resize
// Nếu cần lưu 100 phần tử → capacity = 100/0.75 ≈ 134 → chọn 256 (nearest power of 2)
Map<String, Integer> optimized = new HashMap<>(256);
```

---

### Câu 14: Collision trong HashMap là gì?

**Collision** xảy ra khi nhiều key có **cùng bucket index** (cùng hashCode hoặc cùng index sau hash).

**Cách giải quyết collision (Java 8+):**

| Số node trong bucket | Cấu trúc | Lookup |
|---|---|---|
| < 8 | **Linked List** | O(n) |
| ≥ 8 | **Red-Black Tree** (TREEIFY_THRESHOLD) | O(log n) |
| ≤ 6 (sau khi remove) | Quay lại **Linked List** (UNTREEIFY_THRESHOLD) | O(n) |

```java
// Ví dụ collision: 2 key khác nhau nhưng cùng bucket
// hash("AaAa") và hash("BBBB") có thể trùng trong Java!

// Tránh collision bằng cách override hashCode() tốt
@Override
public int hashCode() {
    return Objects.hash(field1, field2); // spread đều các giá trị
}
```

---

### Câu 15: Vì sao HashMap không thread-safe?

Do các thao tác **không atomic** và **không synchronized**:

| Vấn đề | Giải thích |
|---|---|
| **Resize concurrent** | Java 7: infinite loop; Java 8+: data loss |
| **Race condition** | 2 thread cùng put → overwrite nhau |
| **Data inconsistency** | size() trả giá trị sai |
| **Lost update** | Thread A và B cùng update bucket → 1 entry bị mất |

```java
// ❌ Không an toàn
Map<String, Integer> map = new HashMap<>();
// Thread 1: map.put("A", 1)  ─┐
// Thread 2: map.put("B", 2)  ─┤─→ Có thể ghi đè hoặc mất dữ liệu
// Thread 3: map.get("A")     ─┘   hoặc get() trả null dù đã put

// ✅ Giải pháp 1: ConcurrentHashMap (khuyến khích)
Map<String, Integer> safe1 = new ConcurrentHashMap<>();

// ✅ Giải pháp 2: Collections.synchronizedMap (lock toàn bộ map — chậm)
Map<String, Integer> safe2 = Collections.synchronizedMap(new HashMap<>());

// ✅ Giải pháp 3: Hashtable (legacy — không khuyến khích)
Map<String, Integer> safe3 = new Hashtable<>();
```

---

### Câu 16: ConcurrentHashMap hoạt động thế nào?

**Java 8+:** Thiết kế lock-free cho read, lock per-bucket cho write.

| Cơ chế | Giải thích |
|---|---|
| **CAS (Compare-And-Swap)** | Dùng cho thao tác trên bucket rỗng — lock-free |
| **Synchronized per bucket** | Lock chỉ 1 bucket khi cần modify — không lock toàn bộ map |
| **Volatile reads** | Đọc không cần lock — luôn thấy giá trị mới nhất |

So sánh với các Map thread-safe khác:

| Map | Cơ chế lock | Performance |
|---|---|---|
| `Hashtable` | Lock **toàn bộ** map | ❌ Rất chậm |
| `Collections.synchronizedMap` | Lock **toàn bộ** map | ❌ Chậm |
| `ConcurrentHashMap` | Lock **per bucket** | ✅ Nhanh |

```java
ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();

// Atomic operations — thread-safe mà không cần external sync
map.put("A", 1);                                    // CAS nếu bucket rỗng
map.putIfAbsent("B", 2);                           // atomic check-then-put
map.computeIfAbsent("C", k -> expensiveCompute()); // atomic compute
map.merge("A", 1, Integer::sum);                   // atomic merge: A = A + 1

// ⚠️ LƯU Ý: compound operations VẪN cần sync
// ❌ Không atomic — check-then-act
if (!map.containsKey("D")) { // Thread khác có thể put "D" ở đây!
    map.put("D", 4);
}
// ✅ Dùng putIfAbsent hoặc compute
map.putIfAbsent("D", 4); // atomic
```

> [!WARNING]
> `ConcurrentHashMap` **không cho phép null key hoặc null value** (khác `HashMap`).

---

### Câu 17: TreeMap hoạt động thế nào?

Dùng **Red-Black Tree** (cây đỏ-đen — self-balancing BST):

| Thao tác | Complexity |
|---|---|
| `get()`, `put()`, `remove()` | **O(log n)** |
| `firstKey()`, `lastKey()` | **O(log n)** |
| Iteration (in-order) | **O(n)** — sorted order |

```java
TreeMap<String, Integer> map = new TreeMap<>();
map.put("Charlie", 3);
map.put("Alice", 1);
map.put("Bob", 2);

System.out.println(map);           // {Alice=1, Bob=2, Charlie=3} — tự sắp xếp
System.out.println(map.firstKey()); // "Alice" — key nhỏ nhất
System.out.println(map.lastKey());  // "Charlie" — key lớn nhất

// Navigation methods
map.headMap("Charlie");            // {Alice=1, Bob=2} — keys < "Charlie"
map.tailMap("Bob");                // {Bob=2, Charlie=3} — keys >= "Bob"
map.subMap("Alice", "Charlie");    // {Alice=1, Bob=2} — keys trong range

// Custom ordering
TreeMap<String, Integer> desc = new TreeMap<>(Comparator.reverseOrder());
desc.putAll(map);
System.out.println(desc);          // {Charlie=3, Bob=2, Alice=1}
```

---

### Câu 18: HashSet hoạt động thế nào?

**HashSet dùng HashMap bên trong**, phần tử được lưu làm **key**, value là object dummy.

```java
// Bên trong HashSet (simplified source code)
public class HashSet<E> {
    private transient HashMap<E, Object> map;
    private static final Object PRESENT = new Object(); // dummy value

    public boolean add(E e) {
        return map.put(e, PRESENT) == null; // null = chưa có = add thành công
    }

    public boolean contains(Object o) {
        return map.containsKey(o); // delegate cho HashMap
    }

    public boolean remove(Object o) {
        return map.remove(o) == PRESENT;
    }
}

// Sử dụng
Set<String> set = new HashSet<>();
set.add("A");     // HashMap: {"A" -> PRESENT}
set.add("B");     // HashMap: {"A" -> PRESENT, "B" -> PRESENT}
set.add("A");     // đã tồn tại → return false, không thêm

System.out.println(set.size());      // 2
System.out.println(set.contains("A")); // true — O(1)
```

> [!NOTE]
> 🆕 **Java 9+:** `Set.of()` tạo immutable set:
> ```java
> Set<String> immutable = Set.of("A", "B", "C"); // unmodifiable, no duplicates, no null
> ```
>
> 🆕 **Java 10+:** `Set.copyOf()` tạo immutable copy:
> ```java
> Set<String> copy = Set.copyOf(mutableSet); // immutable copy
> ```

---

### Câu 19: Fail-fast Iterator là gì?

Nếu collection bị **modify** (add/remove) trong khi đang **iterate** → ném `ConcurrentModificationException`.

**Cơ chế:** Iterator lưu `modCount` tại thời điểm tạo. Mỗi lần `next()`, kiểm tra `modCount` hiện tại. Nếu khác → throw exception.

```java
List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C", "D"));

// ❌ Fail-fast — sẽ ném exception
try {
    for (String s : list) {
        if (s.equals("B")) {
            list.remove(s); // modify collection → ConcurrentModificationException!
        }
    }
} catch (ConcurrentModificationException e) {
    System.out.println("Caught: " + e);
}

// ✅ Cách 1: Iterator.remove() — an toàn
Iterator<String> it = list.iterator();
while (it.hasNext()) {
    if (it.next().equals("B")) {
        it.remove(); // OK — iterator tự cập nhật modCount
    }
}

// ✅ Cách 2: removeIf() (Java 8+)
list.removeIf(s -> s.equals("B")); // gọn hơn

// ✅ Cách 3: CopyOnWriteArrayList — fail-safe iterator
List<String> safeList = new CopyOnWriteArrayList<>(list);
for (String s : safeList) {
    safeList.remove(s); // OK — iterate trên snapshot, modify trên copy
}
```

---

### Câu 20: Comparable vs Comparator?

| Tiêu chí | Comparable | Comparator |
|---|---|---|
| Package | `java.lang` | `java.util` |
| Method | `compareTo(T o)` | `compare(T o1, T o2)` |
| Ordering | **Natural ordering** (mặc định) | **Custom ordering** |
| Implement ở | **Chính class đó** (thay đổi class) | **Bên ngoài** / lambda (không thay đổi class) |
| Số cách sắp xếp | **1 cách** duy nhất | **Nhiều cách** khác nhau |

```java
// Comparable — natural ordering (implement trong class)
public class Student implements Comparable<Student> {
    private String name;
    private int age;

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.age, other.age); // sắp xếp theo tuổi
    }
}

List<Student> students = new ArrayList<>();
Collections.sort(students); // dùng natural ordering (compareTo)

// Comparator — custom ordering (bên ngoài, không sửa class)
students.sort(Comparator.comparing(Student::getName));                     // theo tên
students.sort(Comparator.comparingInt(Student::getAge).reversed());       // giảm dần tuổi
students.sort(Comparator.comparing(Student::getName)
                        .thenComparingInt(Student::getAge));               // tên → tuổi

// Comparator.nullsFirst / nullsLast
students.sort(Comparator.comparing(Student::getName,
              Comparator.nullsLast(Comparator.naturalOrder())));
```

---

## 3. Concurrency

### Câu 21: `synchronized` là gì?

Dùng **monitor lock** (intrinsic lock) để đảm bảo:
- **Mutual exclusion** — chỉ 1 thread vào critical section tại 1 thời điểm
- **Visibility** — thay đổi được nhìn thấy bởi các thread khác (happens-before)

```java
public class Counter {
    private int count = 0;

    // Synchronized method — lock trên "this" object
    public synchronized void increment() {
        count++; // chỉ 1 thread vào đây tại 1 thời điểm
    }

    // Synchronized block — lock trên object cụ thể (linh hoạt hơn)
    public void decrement() {
        synchronized (this) {
            count--;
        }
    }

    // Static synchronized — lock trên Class object
    public static synchronized void staticMethod() {
        // lock trên Counter.class, không phải instance
    }
}

// ⚠️ Nhược điểm synchronized:
// - Không thể tryLock, timeout
// - Không phân biệt read/write lock
// - Chỉ lock 1 object tại 1 thời điểm
// → Giải pháp: java.util.concurrent.locks.ReentrantLock (linh hoạt hơn)
```

---

### Câu 22: `volatile` là gì?

Đảm bảo **visibility** giữa các thread — mọi thread luôn đọc giá trị **mới nhất** từ main memory.

⚠️ **Không đảm bảo atomicity** — `count++` vẫn không an toàn!

```
Không có volatile:
Thread 1 (CPU Core 1)        Thread 2 (CPU Core 2)
┌──────────────┐             ┌──────────────┐
│ CPU Cache    │             │ CPU Cache    │
│ running=true │             │ running=true │  ← cache cũ, không thấy thay đổi
└──────┬───────┘             └──────┬───────┘
       │                            │
┌──────▼────────────────────────────▼──────┐
│              Main Memory                  │
│              running=false                │  ← đã thay đổi
└───────────────────────────────────────────┘

Có volatile → mọi read/write đều qua Main Memory, bypass CPU cache
```

```java
public class SharedFlag {
    private volatile boolean running = true; // volatile → visibility đảm bảo

    public void stop() {
        running = false; // write → flush to main memory ngay
    }

    public void run() {
        while (running) {     // read → đọc từ main memory, luôn giá trị mới nhất
            // do work
        }
        System.out.println("Stopped!");
    }
}

// ⚠️ volatile KHÔNG đảm bảo atomicity
private volatile int count = 0;
count++; // KHÔNG thread-safe! — read → modify → write là 3 bước
// → Dùng AtomicInteger thay thế
```

---

### Câu 23: CAS (Compare-And-Swap) là gì?

**Compare-And-Swap** là hardware-level instruction, cơ chế **lock-free**:

```
CAS(memory, expectedValue, newValue):
    if (memory == expectedValue) {
        memory = newValue;     // update thành công
        return true;
    } else {
        return false;          // giá trị đã bị thread khác thay đổi → retry
    }
```

Dùng trong `AtomicInteger`, `AtomicReference`, `ConcurrentHashMap`...

```java
AtomicInteger count = new AtomicInteger(0);

// Bên trong incrementAndGet() — CAS loop (simplified):
// do {
//     int current = count.get();           // đọc giá trị hiện tại
//     int next = current + 1;              // tính giá trị mới
// } while (!count.compareAndSet(current, next)); // CAS: nếu chưa bị đổi → ghi
//                                                // nếu bị đổi → retry

count.incrementAndGet();                    // ++count (atomic, lock-free)
count.compareAndSet(0, 1);                  // nếu đang là 0 → đặt thành 1

// Ưu điểm CAS vs synchronized:
// ✅ Không block thread (lock-free)
// ✅ Không deadlock
// ❌ ABA problem (giá trị A→B→A, CAS nghĩ chưa đổi)
// ❌ Spin loop tốn CPU nếu contention cao
```

---

### Câu 24: Deadlock là gì?

**Deadlock** xảy ra khi 2+ thread **chờ lock của nhau vô hạn** — không ai nhường ai.

**4 điều kiện cần để deadlock (Coffman conditions):**
1. **Mutual Exclusion** — resource chỉ 1 thread dùng
2. **Hold and Wait** — giữ lock và chờ lock khác
3. **No Preemption** — không thể tước lock
4. **Circular Wait** — vòng tròn chờ đợi

```java
Object lockA = new Object();
Object lockB = new Object();

// Thread 1: lock A → chờ B
new Thread(() -> {
    synchronized (lockA) {         // giữ lockA
        Thread.sleep(100);         // chờ 1 chút
        synchronized (lockB) { }   // chờ lockB → DEADLOCK!
    }
}).start();

// Thread 2: lock B → chờ A
new Thread(() -> {
    synchronized (lockB) {         // giữ lockB
        Thread.sleep(100);
        synchronized (lockA) { }   // chờ lockA → DEADLOCK!
    }
}).start();

// ✅ Giải pháp: Luôn lock theo CÙNG THỨ TỰ
// Thread 1: lockA → lockB
// Thread 2: lockA → lockB (cùng thứ tự → không circular wait)

// ✅ Giải pháp 2: dùng tryLock() với timeout
ReentrantLock lock = new ReentrantLock();
if (lock.tryLock(1, TimeUnit.SECONDS)) { // timeout → tránh deadlock
    try { /* critical section */ }
    finally { lock.unlock(); }
}
```

---

### Câu 25: Race Condition là gì?

Xảy ra khi **nhiều thread cùng đọc/ghi shared resource** mà không có đồng bộ hóa → kết quả không deterministic.

```java
public class UnsafeCounter {
    private int count = 0;

    public void increment() {
        count++; // KHÔNG atomic! — gồm 3 bước:
        // 1. READ:   temp = count     (đọc từ memory → 5)
        // 2. MODIFY: temp = temp + 1  (tính toán → 6)
        // 3. WRITE:  count = temp     (ghi lại memory → 6)
    }
}

// Race condition scenario:
// Thread 1: READ count = 5
// Thread 2: READ count = 5     ← chưa kịp thấy Thread 1 đã modify
// Thread 1: WRITE count = 6
// Thread 2: WRITE count = 6    ← MẤT 1 lần tăng! (expected: 7)

// ✅ Fix 1: synchronized
public synchronized void increment() { count++; }

// ✅ Fix 2: AtomicInteger (lock-free, tốt hơn)
private AtomicInteger count = new AtomicInteger(0);
count.incrementAndGet();

// ✅ Fix 3: ReentrantLock
private final ReentrantLock lock = new ReentrantLock();
lock.lock();
try { count++; }
finally { lock.unlock(); }
```

---

### Câu 26: Thread Pool là gì?

**Tái sử dụng thread** thay vì tạo mới mỗi lần → giảm overhead tạo/hủy thread, tăng performance.

| Loại Pool | Mô tả | Use case |
|---|---|---|
| `newFixedThreadPool(n)` | Số thread cố định | Task count có thể dự đoán |
| `newCachedThreadPool()` | Tạo thread mới khi cần, reuse khi rảnh | Nhiều short-lived task |
| `newSingleThreadExecutor()` | 1 thread duy nhất | Task cần chạy tuần tự |
| `newScheduledThreadPool(n)` | Hỗ trợ scheduled/periodic | Cron job, timer |

```java
// Fixed Thread Pool
ExecutorService pool = Executors.newFixedThreadPool(5);

for (int i = 0; i < 100; i++) {
    int taskId = i;
    pool.submit(() -> {
        System.out.println("Task " + taskId + " on " + Thread.currentThread().getName());
    });
    // 100 task nhưng chỉ dùng 5 thread xoay vòng
}

pool.shutdown();                    // không nhận task mới, chờ task hiện tại hoàn thành
pool.awaitTermination(5, TimeUnit.SECONDS); // chờ tối đa 5s
```

> [!IMPORTANT]
> 🆕 **Java 21+: Virtual Threads** — thay đổi game hoàn toàn cho concurrency!
>
> Virtual threads là **lightweight threads** do JVM quản lý (không phải OS thread), cho phép tạo hàng **triệu** thread cùng lúc mà không tốn nhiều memory.
>
> ```java
> // Traditional OS threads — giới hạn ~1000-5000 threads
> ExecutorService pool = Executors.newFixedThreadPool(200);
>
> // 🆕 Virtual Threads (Java 21+) — tạo hàng triệu thread!
> try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
>     for (int i = 0; i < 1_000_000; i++) {
>         executor.submit(() -> {
>             // mỗi task chạy trên virtual thread riêng
>             // I/O blocking sẽ tự động yield, không block OS thread
>             Thread.sleep(Duration.ofSeconds(1));
>             return "done";
>         });
>     }
> }
>
> // Tạo virtual thread trực tiếp
> Thread vt = Thread.ofVirtual().name("my-vthread").start(() -> {
>     System.out.println("Running on virtual thread!");
> });
>
> // Spring Boot 3.2+: chỉ cần 1 dòng config
> // spring.threads.virtual.enabled=true → toàn bộ request handler chạy trên virtual threads
> ```
>
> **Khi nào dùng Virtual Threads?**
> - I/O-heavy applications (HTTP calls, DB queries, file I/O)
> - High-concurrency servers (xử lý hàng triệu request)
> - **KHÔNG phù hợp** cho CPU-intensive tasks (vẫn dùng platform threads)

---

### Câu 27: Callable vs Runnable?

| Tiêu chí | Runnable | Callable |
|---|---|---|
| Return value | ❌ `void` | ✅ Có (`V`) |
| Checked exception | ❌ Không throw | ✅ Có thể throw |
| Method | `run()` | `call()` |
| Khi nào dùng | Task không cần kết quả | Task cần trả về kết quả hoặc throw exception |

```java
// Runnable — không return, không throw checked exception
Runnable task1 = () -> {
    System.out.println("Xong!");
    // Không thể return hay throw IOException
};

// Callable — có return, có thể throw
Callable<Integer> task2 = () -> {
    if (someCondition) throw new IOException("Error!"); // OK — checked exception
    return 42; // trả về kết quả
};

ExecutorService pool = Executors.newSingleThreadExecutor();
Future<Integer> future = pool.submit(task2);
Integer result = future.get(); // 42 — blocking call
pool.shutdown();
```

---

### Câu 28: `Future` dùng để làm gì?

**Đại diện cho kết quả** của một async task. Gọi `.get()` sẽ **block** cho đến khi task hoàn thành.

```java
ExecutorService pool = Executors.newSingleThreadExecutor();

Future<String> future = pool.submit(() -> {
    Thread.sleep(2000);
    return "Kết quả từ async task";
});

System.out.println("Đang chờ...");
System.out.println(future.isDone());  // false — chưa xong

String result = future.get();         // BLOCK ở đây 2s cho đến khi có kết quả
System.out.println(result);           // "Kết quả từ async task"

// Timeout
String result2 = future.get(3, TimeUnit.SECONDS); // timeout 3s → TimeoutException nếu quá

// Cancel
future.cancel(true); // cancel task đang chạy
```

---

### Câu 29: CompletableFuture khác gì Future?

| Future | CompletableFuture |
|---|---|
| Chỉ `.get()` (**blocking**) | Chaining, async pipeline (**non-blocking**) |
| Không combine được | ✅ Combine nhiều future |
| Không handle exception | ✅ `exceptionally()`, `handle()` |
| Blocking | **Non-blocking** (callback-based) |

```java
// ✅ Chaining — pipeline xử lý tuần tự
CompletableFuture.supplyAsync(() -> "Hello")          // async: chạy trên ForkJoinPool
    .thenApply(s -> s + " World")                      // transform
    .thenApply(String::toUpperCase)                    // transform
    .thenAccept(System.out::println);                  // consume → "HELLO WORLD"

// ✅ Combine 2 async tasks
CompletableFuture<String> userFuture = CompletableFuture.supplyAsync(() -> fetchUser());
CompletableFuture<List<Order>> ordersFuture = CompletableFuture.supplyAsync(() -> fetchOrders());

userFuture.thenCombine(ordersFuture, (user, orders) ->
    user.getName() + " có " + orders.size() + " đơn hàng"
).thenAccept(System.out::println);

// ✅ Exception handling
CompletableFuture.supplyAsync(() -> riskyOperation())
    .thenApply(result -> process(result))
    .exceptionally(ex -> {
        System.err.println("Error: " + ex.getMessage());
        return fallbackValue;
    });

// ✅ Chờ tất cả hoàn thành
CompletableFuture.allOf(future1, future2, future3).join();

// ✅ Lấy kết quả nhanh nhất
CompletableFuture.anyOf(future1, future2, future3)
    .thenAccept(result -> System.out.println("First: " + result));
```

> [!NOTE]
> 🆕 **Java 21+: Structured Concurrency** (finalized in Java 25) — quản lý concurrent tasks an toàn hơn:
> ```java
> try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
>     Subtask<String> user = scope.fork(() -> fetchUser());
>     Subtask<List<Order>> orders = scope.fork(() -> fetchOrders());
>
>     scope.join();            // chờ tất cả subtask
>     scope.throwIfFailed();   // throw nếu có task fail
>
>     // Cả 2 task đều thành công
>     return new Response(user.get(), orders.get());
>     // Nếu 1 task fail → tự động cancel task còn lại!
> }
> ```

---

### Câu 30: AtomicInteger dùng để làm gì?

**Update atomic** mà không cần `synchronized`. Dùng CAS (Compare-And-Swap) bên trong.

```java
AtomicInteger count = new AtomicInteger(0);

// Thread-safe operations — không cần synchronized
count.incrementAndGet();         // ++count (atomic) → return new value
count.getAndIncrement();         // count++ (atomic) → return old value
count.decrementAndGet();         // --count
count.addAndGet(5);              // count += 5
count.compareAndSet(5, 10);      // if (count == 5) count = 10
count.updateAndGet(x -> x * 2); // count = count * 2 (Java 8+)
count.accumulateAndGet(3, Integer::sum); // count = count + 3

// Atomic classes khác:
AtomicLong atomicLong = new AtomicLong();
AtomicBoolean atomicBoolean = new AtomicBoolean();
AtomicReference<String> atomicRef = new AtomicReference<>("initial");

// Java 8+: LongAdder — performance tốt hơn AtomicLong khi contention cao
LongAdder adder = new LongAdder();
adder.increment(); // mỗi thread update counter riêng, sum() khi cần
adder.sum();       // tổng tất cả counters
```

---

## 4. JVM & Memory

### Câu 31: JVM gồm gì?

| Thành phần | Vai trò |
|---|---|
| **ClassLoader** | Load `.class` file vào memory |
| **Runtime Memory** | Stack, Heap, Method Area, PC Register, Native Method Stack |
| **Execution Engine** | Thực thi bytecode (Interpreter + JIT Compiler) |
| **Garbage Collector** | Tự động thu hồi bộ nhớ không còn dùng |

```
┌─────────────────────────────────────────────────┐
│                      JVM                         │
│                                                  │
│  ┌────────────────────────────────────────────┐  │
│  │             ClassLoader Subsystem           │  │
│  │  Bootstrap → Extension → Application        │  │
│  └────────────────────┬───────────────────────┘  │
│                       │ load .class              │
│  ┌────────────────────▼───────────────────────┐  │
│  │             Runtime Memory Areas            │  │
│  │  ┌────────┐  ┌──────┐  ┌──────────────┐   │  │
│  │  │ Stack  │  │ Heap │  │ Method Area  │   │  │
│  │  │(per    │  │(shared│  │ (PermGen →   │   │  │
│  │  │thread) │  │ all   │  │  Metaspace)  │   │  │
│  │  └────────┘  │threads│  └──────────────┘   │  │
│  │              └──────┘                      │  │
│  │  ┌──────────────┐  ┌────────────────────┐  │  │
│  │  │ PC Register  │  │ Native Method Stack│  │  │
│  │  └──────────────┘  └────────────────────┘  │  │
│  └────────────────────────────────────────────┘  │
│                                                  │
│  ┌────────────────────────────────────────────┐  │
│  │            Execution Engine                 │  │
│  │  Interpreter → JIT Compiler → GC            │  │
│  └────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────┘
```

> [!NOTE]
> 🆕 **Java 8+:** PermGen (permanent generation) đã bị thay bằng **Metaspace** — nằm ngoài heap, tự mở rộng theo native memory. Không còn lỗi `java.lang.OutOfMemoryError: PermGen space`.

---

### Câu 32: Stack vs Heap?

| Tiêu chí | Stack | Heap |
|---|---|---|
| Lưu gì | Local variables, method frames, references | Object instances, arrays |
| Phạm vi | **Thread riêng** (mỗi thread 1 stack) | **Shared** giữa tất cả threads |
| Tốc độ | Nhanh (LIFO, pointer trỏ đỉnh stack) | Chậm hơn (GC quản lý) |
| Kích thước | Nhỏ, cố định (`-Xss`, default ~512KB-1MB) | Lớn, configurable (`-Xms`, `-Xmx`) |
| Lỗi | `StackOverflowError` (đệ quy sâu) | `OutOfMemoryError` (heap đầy) |
| Lifecycle | Tự giải phóng khi method return | GC thu hồi khi không còn reference |

```java
public void example() {
    int x = 10;                    // x (primitive) → Stack
    String s = "Hello";            // s (reference) → Stack, "Hello" (object) → Heap (String pool)
    List<Integer> list = new ArrayList<>();
    //  list (reference) → Stack
    //  ArrayList object → Heap
    //  Mỗi Integer element → Heap
}
// Khi method return → Stack frame bị pop, x, s, list reference biến mất
// ArrayList object trên Heap → eligible for GC (nếu không còn reference nào trỏ đến)
```

---

### Câu 33: Memory Leak trong Java là gì?

Object **không còn dùng** nhưng **vẫn được reference** → GC không thể thu hồi.

**Các nguyên nhân phổ biến:**

| Nguyên nhân | Ví dụ |
|---|---|
| **Static collection** không clear | `static List` tích lũy data |
| **Listener/callback** không unregister | EventListener không remove |
| **Unclosed resources** | InputStream, Connection không close |
| **Inner class giữ reference** | Non-static inner class giữ reference đến outer class |
| **ThreadLocal** không remove | ThreadLocal trong thread pool |
| **Custom cache** không evict | Map tích lũy vô hạn |

```java
// ❌ Memory leak — static collection
public class Cache {
    private static final Map<String, byte[]> cache = new HashMap<>();

    public void loadData(String key) {
        cache.put(key, new byte[1024 * 1024]); // 1MB mỗi lần
        // Không bao giờ remove → memory tăng liên tục → OOM
    }
}

// ✅ Fix: dùng bounded cache với eviction policy
// Guava Cache: maximumSize, expireAfterAccess...
// hoặc WeakHashMap — GC tự thu hồi khi cần

// ❌ Memory leak — unclosed resources
public void readFile() {
    InputStream is = new FileInputStream("file.txt");
    // quên close → resource leak
}

// ✅ Fix: try-with-resources (Java 7+)
public void readFile() {
    try (InputStream is = new FileInputStream("file.txt")) {
        // tự động close khi ra khỏi block
    }
}
```

---

### Câu 34 – 40: GC, ClassLoader, JIT, Platform Independence, References

*(Các câu 34-40 giữ nguyên nội dung cốt lõi nhưng được bổ sung thêm chi tiết)*

#### Câu 34: GC (Garbage Collector) là gì?

**Garbage Collector** tự động **reclaim memory** từ các object không còn được tham chiếu (unreachable objects).

**Các GC algorithms phổ biến:**

| GC | Đặc điểm | Use case |
|---|---|---|
| **Serial GC** | Single thread, stop-the-world | Ứng dụng nhỏ, client |
| **Parallel GC** | Multi-thread, throughput-focused | Batch processing |
| **G1 GC** (default Java 9+) | Region-based, balanced | General purpose |
| **ZGC** (Java 15+) | Ultra-low latency (<1ms pause) | Large heap, low latency |
| **Shenandoah** | Concurrent, low pause | Low latency alternative |

```java
public void example() {
    String s = new String("Hello"); // object trên Heap
    s = null;                        // không còn reference → eligible for GC
    System.gc();                     // GỢI Ý JVM chạy GC (không đảm bảo)
}
```

> [!NOTE]
> 🆕 **Java 21+: Generational ZGC** — thêm generation cho ZGC, giảm memory footprint hơn nữa.
> 🆕 **Java 25+: G1 GC improvements** — throughput cải thiện đáng kể.

---

#### Câu 35: Minor GC vs Major GC?

| Tiêu chí | Minor GC | Major GC (Full GC) |
|---|---|---|
| Vùng nhớ | **Young Generation** (Eden + Survivor) | **Old Generation** (+ sometimes Young) |
| Tốc độ | Nhanh (milliseconds) | Chậm (có thể seconds) |
| Tần suất | Thường xuyên | Ít hơn |
| Stop-the-world | Ngắn | Dài hơn |

```
Heap Memory (G1 GC — Java 9+ default):
┌──────────────────────────────────────────────────┐
│ Young Generation          │   Old Generation      │
│ ┌────────┬──────┬──────┐  │                       │
│ │  Eden  │  S0  │  S1  │  │  (long-lived objects) │
│ │ (new   │(from)│ (to) │  │                       │
│ │objects)│      │      │  │                       │
│ └────────┴──────┴──────┘  │                       │
│  ← Minor GC (STW ngắn) →  │  ← Major GC (STW dài)│
└──────────────────────────────────────────────────┘

Object lifecycle:
1. New object → Eden
2. Minor GC → surviving objects → Survivor (S0/S1)
3. Sau nhiều lần survive (age threshold) → Old Generation
4. Old Gen đầy → Major GC
```

---

#### Câu 36: OutOfMemoryError — Nguyên nhân?

| Nguyên nhân | Giải pháp |
|---|---|
| **Memory leak** | Tìm leak bằng VisualVM, JFR, heap dump |
| **Heap quá nhỏ** | Tăng `-Xmx` (max heap) |
| **Load lớn** | Pagination, streaming, lazy loading |
| **Cache không giới hạn** | Bounded cache (Guava, Caffeine) |
| **Metaspace đầy** | Tăng `-XX:MaxMetaspaceSize` hoặc fix classloader leak |

---

#### Câu 37: ClassLoader là gì?

Load `.class` file vào JVM. Tuân theo **delegation model** (cha trước, con sau).

| ClassLoader | Load từ |
|---|---|
| **Bootstrap** | `java.base` module (core Java classes) |
| **Platform** (Extension) | `java.se` modules |
| **Application** | Classpath của ứng dụng |

---

#### Câu 38: JIT Compiler là gì?

**Just-In-Time Compiler** biên dịch **hot** bytecode thành **native machine code** tại runtime.

```
Source (.java) → javac → Bytecode (.class) → JVM Interpreter (chậm)
                                            → JIT (khi method "hot") → Native Code (nhanh)
```

> [!NOTE]
> 🆕 **Java 25+: Project Leyden** — AOT (Ahead-of-Time) compilation cải thiện startup time đáng kể cho applications.

---

#### Câu 39: Tại sao Java platform independent?

Bytecode là trung gian, JVM trên mỗi platform thực thi bytecode → **"Write once, run anywhere"**.

---

#### Câu 40: Strong vs Weak vs Soft Reference?

| Loại | GC thu hồi khi nào? | Use case |
|---|---|---|
| **Strong** | Không (khi còn reference) | Bình thường |
| **Soft** | Khi sắp hết memory | Cache |
| **Weak** | Bất cứ lúc nào (next GC) | WeakHashMap, listener |
| **Phantom** | Sau khi finalize | Resource cleanup |

```java
// Strong — GC không thu hồi
Object strong = new Object();

// Weak — GC thu hồi bất cứ lúc nào
WeakReference<Object> weak = new WeakReference<>(new Object());
weak.get(); // có thể null

// Soft — GC thu hồi khi sắp OOM
SoftReference<byte[]> soft = new SoftReference<>(new byte[1024 * 1024]);
soft.get(); // giữ lại cho đến khi cần memory
```

---

## 5. Spring Framework

### Câu 41: IoC (Inversion of Control) là gì?

**Spring quản lý object lifecycle** (tạo, inject, destroy) thay vì developer tự tạo.

```java
// ❌ Không dùng IoC — tự tạo, coupling chặt
public class OrderService {
    private PaymentService payment = new PaymentService(); // hard-coded dependency
    // Nếu đổi sang StripePaymentService → phải sửa code
}

// ✅ Dùng IoC — Spring quản lý
@Service
public class OrderService {
    private final PaymentService payment; // interface, không biết implementation cụ thể

    public OrderService(PaymentService payment) { // Spring inject tự động
        this.payment = payment;
    }
}
```

---

### Câu 42: Dependency Injection là gì?

**3 cách inject:**

| Cách | Ưu điểm | Nhược điểm |
|---|---|---|
| **Constructor** (✅ Recommended) | Immutable, testable, fail-fast | Verbose nếu nhiều dependency |
| **Setter** | Optional dependency | Mutable, có thể quên inject |
| **Field** (❌ Avoid) | Code ngắn | Không testable, ẩn dependency |

```java
// ✅ Constructor Injection — khuyến khích nhất
@Service
public class OrderService {
    private final PaymentService paymentService;
    private final NotificationService notificationService;

    // Spring tự detect constructor duy nhất (không cần @Autowired từ Spring 4.3+)
    public OrderService(PaymentService paymentService,
                       NotificationService notificationService) {
        this.paymentService = paymentService;
        this.notificationService = notificationService;
    }
}
```

---

### Câu 43 – 50: Bean Lifecycle, Scope, Spring Boot, AOP...

*(Các câu 43-50 giữ nguyên nội dung cốt lõi nhưng được format lại)*

#### Câu 43: Bean Lifecycle?

```
1. Instantiate       → Spring tạo object (constructor)
2. Populate Properties → Inject dependencies (@Autowired)
3. BeanNameAware     → setBeanName()
4. BeanFactoryAware  → setBeanFactory()
5. Pre-Init          → BeanPostProcessor.postProcessBeforeInitialization()
6. Init              → @PostConstruct / InitializingBean.afterPropertiesSet()
7. Post-Init         → BeanPostProcessor.postProcessAfterInitialization()
8. Ready to use      → Bean sẵn sàng
9. Destroy           → @PreDestroy / DisposableBean.destroy()
```

---

#### Câu 44: Bean Scope?

| Scope | Mô tả | Annotation |
|---|---|---|
| **Singleton** (default) | 1 instance cho toàn container | `@Scope("singleton")` |
| **Prototype** | Instance mới mỗi lần request | `@Scope("prototype")` |
| **Request** | 1 instance per HTTP request | `@RequestScope` |
| **Session** | 1 instance per HTTP session | `@SessionScope` |

---

#### Câu 45: Singleton Bean có thread-safe không?

**Không mặc định.** Phải tự xử lý shared mutable state.

```java
// ❌ Không thread-safe
@Service
public class CounterService {
    private int count = 0; // shared mutable state!
    public void increment() { count++; } // race condition
}

// ✅ Thread-safe
@Service
public class SafeCounterService {
    private final AtomicInteger count = new AtomicInteger(0);
    public void increment() { count.incrementAndGet(); }
}

// ✅ Hoặc dùng stateless bean (không có mutable state)
@Service
public class CalculatorService {
    public int add(int a, int b) { return a + b; } // stateless — thread-safe
}
```

---

#### Câu 46: Spring Boot là gì?

| Tính năng | Mô tả |
|---|---|
| **Auto Configuration** | Tự cấu hình dựa trên classpath |
| **Embedded Server** | Tomcat/Jetty/Undertow tích hợp sẵn |
| **Starter Dependencies** | Bundle dependency (`spring-boot-starter-web`) |
| **Actuator** | Health check, metrics, monitoring |

```java
@SpringBootApplication // = @Configuration + @EnableAutoConfiguration + @ComponentScan
public class MyApp {
    public static void main(String[] args) {
        SpringApplication.run(MyApp.class, args);
    }
}
```

> [!NOTE]
> 🆕 **Spring Boot 3.2+ (2024+):** Hỗ trợ **Virtual Threads** chỉ cần 1 dòng config:
> ```properties
> spring.threads.virtual.enabled=true
> ```
> Tất cả request handlers tự động chạy trên virtual threads → throughput tăng mạnh cho I/O-heavy apps.
>
> 🆕 **Spring Boot 3.x:** Yêu cầu **Java 17+**, chuyển sang **Jakarta EE** namespace (`javax.*` → `jakarta.*`).

---

#### Câu 47: Auto Configuration hoạt động sao?

Dựa vào classpath + `@Conditional` annotations:
- `@ConditionalOnClass` — khi class tồn tại trên classpath
- `@ConditionalOnMissingBean` — khi chưa có bean nào
- `@ConditionalOnProperty` — khi property được set

---

#### Câu 48: DispatcherServlet là gì?

**Front Controller** — nhận tất cả HTTP request, điều phối đến Controller phù hợp.

```
Client → DispatcherServlet → HandlerMapping → Controller → ViewResolver → Response
```

---

#### Câu 49: Filter vs Interceptor?

| Tiêu chí | Filter | Interceptor |
|---|---|---|
| Level | **Servlet** container | **Spring** context |
| Thực thi | **Trước** DispatcherServlet | **Trước/sau** Controller |
| Access Spring beans | ❌ Khó | ✅ Dễ |

---

#### Câu 50: AOP (Aspect-Oriented Programming) là gì?

Tách **cross-cutting concerns** (logging, transaction, security) ra khỏi business logic.

```java
@Aspect
@Component
public class LoggingAspect {
    @Around("execution(* com.example.service.*.*(..))")
    public Object logTime(ProceedingJoinPoint jp) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = jp.proceed();
        System.out.println(jp.getSignature() + " took " + (System.currentTimeMillis() - start) + "ms");
        return result;
    }
}
```

---

## 6. Spring Security

### Câu 51: Authentication vs Authorization?

| Tiêu chí | Authentication | Authorization |
|---|---|---|
| Câu hỏi | **Bạn là ai?** (Who?) | **Bạn được làm gì?** (What?) |
| Tiếng Việt | Xác thực | Phân quyền |
| Ví dụ | Login username/password, JWT | Kiểm tra role ADMIN/USER |
| Thứ tự | **Trước** | **Sau** authentication |
| HTTP Code | `401 Unauthorized` | `403 Forbidden` |

> [!NOTE]
> 🆕 **Spring Security 6.x (Spring Boot 3+):** API thay đổi đáng kể — dùng `SecurityFilterChain` bean thay vì extends `WebSecurityConfigurerAdapter` (deprecated):
> ```java
> @Bean
> public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
>     return http
>         .authorizeHttpRequests(auth -> auth
>             .requestMatchers("/admin/**").hasRole("ADMIN")
>             .requestMatchers("/public/**").permitAll()
>             .anyRequest().authenticated()
>         )
>         .httpBasic(Customizer.withDefaults())
>         .build();
> }
> ```

---

### Câu 52-53: JWT là gì? Gồm gì?

**JSON Web Token** — stateless authentication, gồm 3 phần: `Header.Payload.Signature`

| Phần | Nội dung |
|---|---|
| **Header** | Algorithm + type |
| **Payload** | Claims (user info, exp, iat...) |
| **Signature** | Chống giả mạo |

---

### Câu 54: Vì sao JWT stateless?

Server **không lưu session** — mọi thông tin nằm trong token. Verify chỉ cần secret key.

---

### Câu 55: JWT logout xử lý sao?

| Giải pháp | Mô tả |
|---|---|
| **Blacklist** | Lưu token đã logout vào Redis |
| **Short-lived token** | Access token 15 phút + Refresh token |
| **Token versioning** | User có version, đổi version = invalidate all tokens |

---

### Câu 56: CSRF là gì?

**Cross-Site Request Forgery** — tấn công giả request từ user hợp lệ. Phòng chống bằng CSRF token.

> REST API dùng JWT → thường **disable CSRF** (vì JWT không dùng cookie).

---

### Câu 57: CORS là gì?

**Cross-Origin Resource Sharing** — kiểm soát request từ domain khác.

---

### Câu 58: BCrypt dùng để làm gì?

Hash password an toàn — mỗi lần hash cho kết quả khác nhau (nhờ random salt).

---

### Câu 59: OAuth2 là gì?

Authorization framework — cho phép app bên thứ 3 truy cập resource thay user mà không cần biết password.

---

### Câu 60: Security Filter Chain là gì?

Chuỗi filter xử lý security cho mỗi HTTP request.

```
Request → SecurityContextPersistenceFilter → UsernamePasswordAuthFilter
       → AuthorizationFilter → ExceptionTranslationFilter → Controller
```

---

## 7. JPA & Hibernate

### Câu 61: ORM là gì?

**Object-Relational Mapping** — mapping Java object ↔ database table.

```java
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(unique = true)
    private String email;
}
```

---

### Câu 62: Hibernate vs JPA?

| JPA | Hibernate |
|---|---|
| **Specification** (đặc tả) | **Implementation** (triển khai) |
| Interface/API | Framework thực thi JPA |
| `jakarta.persistence.*` | `org.hibernate.*` |

---

### Câu 63: Persistence Context là gì?

**Cache Level 1** — quản lý entity trong 1 transaction. Cùng `find()` 2 lần → chỉ 1 SQL query.

---

### Câu 64: Dirty Checking là gì?

Hibernate **tự detect** entity thay đổi → tự generate **UPDATE SQL** khi flush/commit.

```java
@Transactional
public void updateUser(Long id) {
    User user = em.find(User.class, id);
    user.setName("New Name"); // CHỈ CẦN SET — không cần gọi save()
    // Hibernate tự: UPDATE users SET name = 'New Name' WHERE id = ?
}
```

---

### Câu 65: `flush()` dùng để làm gì?

Sync thay đổi trong Persistence Context xuống DB (gửi SQL) — nhưng **chưa commit**.

---

### Câu 66: Detach Entity là gì?

Entity không còn được PC quản lý. Thay đổi **không được track**. Dùng `merge()` để re-attach.

---

### Câu 67: N+1 Query Problem là gì?

1 query lấy danh sách cha + N query lấy từng con → performance tệ!

```java
// ❌ N+1: 1 + 10 = 11 queries
List<Department> depts = em.createQuery("FROM Department").getResultList(); // 1 query
for (Department d : depts) {
    d.getEmployees().size(); // 10 queries (mỗi dept 1 query)
}

// ✅ Fix: Fetch Join — 1 query duy nhất
List<Department> depts = em.createQuery(
    "FROM Department d JOIN FETCH d.employees"
).getResultList(); // 1 query with JOIN
```

---

### Câu 68: Fetch Join dùng để làm gì?

Load association trong **1 query duy nhất** → giải quyết N+1.

---

### Câu 69: LAZY vs EAGER Loading?

| LAZY | EAGER |
|---|---|
| Load **khi truy cập** (on demand) | Load **ngay lập tức** |
| ✅ Performance tốt (default) | ❌ Có thể load thừa |
| ⚠️ `LazyInitializationException` ngoài session | Không có vấn đề này |

---

### Câu 70: Cascade dùng để làm gì?

Lan truyền operation từ entity cha sang entity con.

```java
@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
private List<OrderItem> items;
// persist Order → tự persist OrderItem
// remove Order → tự remove OrderItem
```

---

## 8. Transaction

### Câu 71: ACID là gì?

| Tính chất | Ý nghĩa |
|---|---|
| **Atomicity** | Tất cả hoặc không gì cả |
| **Consistency** | DB luôn hợp lệ sau transaction |
| **Isolation** | Transaction độc lập nhau |
| **Durability** | Data đã commit không mất |

---

### Câu 72: @Transactional hoạt động thế nào?

Spring dùng **Proxy + AOP** bọc method:

```
proxy.method() {
    1. Begin transaction
    2. Gọi method thật
    3. OK → COMMIT
    4. Exception → ROLLBACK
}
```

⚠️ **Self-invocation** (gọi `this.method()`) **không qua proxy** → `@Transactional` không hoạt động!

---

### Câu 73-74: Propagation?

| Propagation | Hành vi |
|---|---|
| `REQUIRED` (default) | Dùng tx hiện tại, chưa có → tạo mới |
| `REQUIRES_NEW` | Luôn tạo tx mới, tạm dừng tx cũ |
| `NESTED` | Savepoint trong tx hiện tại |
| `SUPPORTS` | Dùng tx nếu có, không thì chạy không tx |

---

### Câu 75-77: Isolation Level, Dirty Read, Phantom Read

| Level | Dirty Read | Non-repeatable Read | Phantom Read |
|---|---|---|---|
| `READ_UNCOMMITTED` | ✅ | ✅ | ✅ |
| `READ_COMMITTED` | ❌ | ✅ | ✅ |
| `REPEATABLE_READ` | ❌ | ❌ | ✅ |
| `SERIALIZABLE` | ❌ | ❌ | ❌ |

---

### Câu 78-80: Optimistic vs Pessimistic Locking, SELECT FOR UPDATE

| Optimistic | Pessimistic |
|---|---|
| `@Version` column | `SELECT FOR UPDATE` |
| Check conflict khi update | Lock row ngay lập tức |
| Tốt khi ít conflict | Tốt khi nhiều conflict |
| `OptimisticLockException` | Thread khác chờ |

---

## 9. Database & SQL

### Câu 81-83: Index, Composite Index, Clustered vs Non-clustered

**Index** = data structure (B-Tree) giúp query nhanh hơn (O(log n) thay vì O(n)).

**Composite Index** tuân theo **leftmost prefix rule**.

| Clustered (PK) | Non-clustered |
|---|---|
| Data sorted theo index | Index riêng, trỏ đến data |
| 1 duy nhất per table | Nhiều |

---

### Câu 84: INNER JOIN vs LEFT JOIN?

| INNER JOIN | LEFT JOIN |
|---|---|
| Chỉ row **matching** cả 2 bảng | Giữ **toàn bộ** bảng trái, NULL nếu không match |

---

### Câu 85: WHERE vs HAVING?

| WHERE | HAVING |
|---|---|
| Lọc **trước** GROUP BY (trên row) | Lọc **sau** GROUP BY (trên aggregate) |

---

### Câu 86-87: Normalization vs Denormalization

| Normalization | Denormalization |
|---|---|
| Giảm redundancy, tách bảng | Gộp bảng, chấp nhận redundancy |
| Write tốt, Read cần JOIN | Read nhanh, Write phức tạp |

---

### Câu 88-89: Query Performance, Explain Plan

**Nguyên nhân query chậm:** Missing index, full scan, bad join, large dataset, SELECT *.

**Explain Plan:** Phân tích execution plan → xem type (ALL = full scan, ref/eq_ref = dùng index).

---

### Câu 90: Connection Pool là gì?

Pool chứa DB connection tái sử dụng. Default Spring Boot: **HikariCP**.

```yaml
spring:
  datasource:
    hikari:
      minimum-idle: 5
      maximum-pool-size: 20
      connection-timeout: 30000
```

---

## 10. Microservice & System Design

### Câu 91-93: Microservice — Ưu nhược điểm

**Ưu điểm:** Scalable riêng, deploy độc lập, dễ maintain, tech diversity.

**Nhược điểm:** Distributed complexity, monitoring khó (cần tracing), transaction khó (Saga), eventual consistency.

---

### Câu 94: API Gateway là gì?

Entry point duy nhất — routing, auth, rate limiting, load balancing.

---

### Câu 95: Service Discovery là gì?

Tìm service dynamic runtime — không hardcode URL. Dùng Eureka, Consul, hoặc Kubernetes DNS.

---

### Câu 96: Saga Pattern là gì?

Quản lý distributed transaction bằng chuỗi local transaction + compensation khi fail.

```
Create Order → Reserve Stock → Process Payment → ✅ Done
                     ↓ fail
         Cancel Stock ← Cancel Order (compensation)
```

---

### Câu 97: Eventual Consistency là gì?

Dữ liệu đồng bộ **sau một khoảng thời gian** (không ngay lập tức). Trade-off cho availability + partition tolerance (CAP theorem).

---

### Câu 98: Idempotency là gì?

Request gửi **nhiều lần** vẫn **cùng kết quả**. Quan trọng trong distributed system (network retry).

```java
// Dùng idempotency key
@PostMapping("/transfer")
public void transfer(TransferRequest req) {
    if (transactionRepo.existsByKey(req.getIdempotencyKey())) {
        return; // đã xử lý → skip
    }
    processTransfer(req);
    transactionRepo.save(req.getIdempotencyKey());
}
```

---

### Câu 99: Redis dùng để làm gì?

| Use case | Ví dụ |
|---|---|
| **Cache** | Cache query result |
| **Distributed Lock** | Redisson RLock |
| **Session Store** | Multi-instance session |
| **Rate Limiting** | Sliding window counter |
| **Pub/Sub** | Event messaging |
| **Queue** | Task queue |

---

### Câu 100: CI/CD là gì?

| Phase | Mô tả |
|---|---|
| **CI** (Continuous Integration) | Auto build + test mỗi push |
| **CD** (Continuous Delivery) | Auto deploy staging |
| **CD** (Continuous Deployment) | Auto deploy production |

---

## 🆕 Bonus: Tính Năng Java Mới Đáng Chú Ý (Java 17 – 26)

### Records (Java 16+, finalized)

Immutable data class tự sinh constructor, getter, `equals()`, `hashCode()`, `toString()`:

```java
// Trước Records — viết 50+ dòng boilerplate
public class Point {
    private final int x;
    private final int y;
    // constructor, getters, equals, hashCode, toString...
}

// Với Records — 1 dòng
public record Point(int x, int y) { }

Point p = new Point(1, 2);
p.x();              // 1 (accessor, không phải getX())
p.toString();        // "Point[x=1, y=2]"
```

### Sealed Classes (Java 17+, finalized)

Giới hạn class nào được extends/implements:

```java
public sealed interface Shape permits Circle, Rectangle, Triangle { }

public record Circle(double radius) implements Shape { }
public record Rectangle(double w, double h) implements Shape { }
public final class Triangle implements Shape { /* ... */ }
// Không class nào khác được implement Shape!
```

### Pattern Matching (Java 21+)

```java
// Pattern matching cho instanceof (Java 16+)
if (obj instanceof String s) {
    System.out.println(s.length()); // không cần cast
}

// Pattern matching cho switch (Java 21+)
String describe(Shape shape) {
    return switch (shape) {
        case Circle c   -> "Circle r=" + c.radius();
        case Rectangle r -> "Rect " + r.w() + "x" + r.h();
        case Triangle t  -> "Triangle";
    };
}

// 🆕 Java 23+: Primitive pattern matching trong switch
String classify(int status) {
    return switch (status) {
        case 200 -> "OK";
        case 404 -> "Not Found";
        case int s when s >= 500 -> "Server Error";
        default -> "Unknown";
    };
}
```

### Virtual Threads (Java 21+, finalized)

Lightweight threads cho high-concurrency I/O:

```java
// Tạo 1 triệu virtual threads!
try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
    for (int i = 0; i < 1_000_000; i++) {
        executor.submit(() -> {
            Thread.sleep(Duration.ofSeconds(1));
            return "done";
        });
    }
}
```

### Structured Concurrency (Java 25, finalized)

Quản lý concurrent subtasks an toàn:

```java
try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
    var user = scope.fork(() -> fetchUser());
    var orders = scope.fork(() -> fetchOrders());
    scope.join().throwIfFailed();
    return new Response(user.get(), orders.get());
}
```

### Scoped Values (Java 25, finalized)

Thay thế ThreadLocal, tối ưu cho virtual threads:

```java
private static final ScopedValue<User> CURRENT_USER = ScopedValue.newInstance();

ScopedValue.where(CURRENT_USER, authenticatedUser)
    .run(() -> handleRequest()); // CURRENT_USER accessible trong scope này
```

### Các cải tiến khác

| Java Version | Feature |
|---|---|
| **Java 21** | Sequenced Collections, String Templates (preview) |
| **Java 22** | Unnamed Variables (`_`), Stream Gatherers (preview) |
| **Java 25** | Compact Object Headers, Flexible Constructor Bodies |
| **Java 26** | HTTP/3 support, G1 GC improvements |

---

## 11. DDD — Domain-Driven Design

### DDD là gì?

**Domain-Driven Design (DDD)** là một phương pháp thiết kế phần mềm tập trung vào **business domain** (lĩnh vực nghiệp vụ), đặt **domain logic** làm trung tâm thay vì công nghệ. DDD được giới thiệu bởi **Eric Evans** trong cuốn sách cùng tên (2003).

**Tại sao cần DDD?**

| Vấn đề không có DDD | Giải pháp DDD mang lại |
|---|---|
| Code lộn xộn, business logic nằm rải rác | Domain logic tập trung trong Domain Layer |
| Developer và Business team nói "khác tiếng" | **Ubiquitous Language** — ngôn ngữ chung |
| Khó mở rộng khi domain phức tạp | **Bounded Context** — chia nhỏ domain |
| Anemic Domain Model (entity chỉ có getter/setter) | **Rich Domain Model** — entity có behavior |
| Coupling chặt giữa các module | Tách biệt context, giao tiếp qua event/API |

> [!IMPORTANT]
> DDD **KHÔNG phải** framework hay library. Đây là **tập hợp các nguyên tắc và patterns** giúp thiết kế phần mềm phản ánh đúng business domain.

---

### Các khái niệm cốt lõi của DDD

#### 1. Ubiquitous Language (Ngôn ngữ chung)

Toàn bộ team (developer, BA, PO, domain expert) **sử dụng cùng một ngôn ngữ** để mô tả business domain. Ngôn ngữ này xuất hiện trong code, tài liệu, và giao tiếp hàng ngày.

```java
// ❌ Không dùng Ubiquitous Language — technical terms
public class DataProcessor {
    public void processRecord(Map<String, Object> data) {
        data.put("status", "2"); // status 2 là gì??
        updateDatabase(data);
    }
}

// ✅ Dùng Ubiquitous Language — business terms
public class OrderService {
    public void placeOrder(Order order) {           // "đặt hàng" — ai cũng hiểu
        order.confirm();                             // "xác nhận đơn"
        inventory.reserveStock(order.getItems());    // "giữ hàng"
        paymentGateway.chargeCustomer(order.getTotal()); // "thanh toán"
    }
}
// → Developer đọc code = đọc business flow
```

---

#### 2. Bounded Context (Ngữ cảnh giới hạn)

Một **ranh giới rõ ràng** mà bên trong đó, một model (domain) có **ý nghĩa nhất quán**. Cùng một thuật ngữ có thể có nghĩa khác nhau ở context khác nhau.

```
Ví dụ: thuật ngữ "Product"

┌──────────────────────┐    ┌──────────────────────┐    ┌──────────────────────┐
│   Catalog Context     │    │   Order Context       │    │   Shipping Context   │
│                       │    │                       │    │                      │
│  Product:             │    │  Product:             │    │  Product:            │
│  - name               │    │  - productId          │    │  - productId         │
│  - description         │    │  - quantity           │    │  - weight            │
│  - price               │    │  - unitPrice          │    │  - dimensions        │
│  - images              │    │  - discount           │    │  - fragile           │
│  - categories          │    │                       │    │                      │
│  (thông tin hiển thị)  │    │  (thông tin mua hàng) │    │  (thông tin vận chuyển)│
└──────────────────────┘    └──────────────────────┘    └──────────────────────┘
         ↕                           ↕                           ↕
    Giao tiếp qua API, Event, hoặc Anti-Corruption Layer
```

```java
// Catalog Context — Product có đầy đủ thông tin mô tả
package com.example.catalog.domain;

public class Product {
    private ProductId id;
    private String name;
    private String description;
    private Money price;
    private List<Category> categories;
    private List<Image> images;
}

// Order Context — Product chỉ cần id, giá, số lượng
package com.example.order.domain;

public class OrderItem {
    private ProductId productId;    // chỉ reference, KHÔNG import catalog.Product
    private int quantity;
    private Money unitPrice;
    private Money discount;
}

// → Mỗi context có MODEL RIÊNG cho "Product", tránh god class
```

---

#### 3. Entity

Object được định danh bởi **identity** (ID), không phải bởi attributes. Hai entity có cùng attribute nhưng **khác ID** → là 2 entity khác nhau.

```java
@Entity
public class Order {
    @Id
    private OrderId id;           // IDENTITY — phân biệt order
    private CustomerId customerId;
    private OrderStatus status;
    private Money totalAmount;
    private List<OrderItem> items;
    private LocalDateTime createdAt;

    // Entity CÓ BEHAVIOR (Rich Domain Model)
    public void addItem(Product product, int quantity) {
        if (status != OrderStatus.DRAFT) {
            throw new IllegalStateException("Chỉ thêm item khi đơn hàng ở trạng thái DRAFT");
        }
        items.add(new OrderItem(product.getId(), quantity, product.getPrice()));
        recalculateTotal();
    }

    public void confirm() {
        if (items.isEmpty()) {
            throw new DomainException("Đơn hàng phải có ít nhất 1 sản phẩm");
        }
        this.status = OrderStatus.CONFIRMED;
        // Raise domain event
        registerEvent(new OrderConfirmedEvent(this.id));
    }

    public void cancel(String reason) {
        if (status == OrderStatus.SHIPPED) {
            throw new DomainException("Không thể hủy đơn đã giao");
        }
        this.status = OrderStatus.CANCELLED;
        registerEvent(new OrderCancelledEvent(this.id, reason));
    }

    private void recalculateTotal() {
        this.totalAmount = items.stream()
            .map(OrderItem::getSubtotal)
            .reduce(Money.ZERO, Money::add);
    }
}
```

> [!TIP]
> **Entity vs Anemic Domain Model:**
> - ❌ **Anemic**: Entity chỉ có getter/setter, business logic nằm ở Service → vi phạm OOP
> - ✅ **Rich**: Entity chứa behavior, tự validate invariants → đúng tinh thần DDD

---

#### 4. Value Object

Object được định danh bởi **giá trị attributes**, không có identity riêng. Hai value object có **cùng attributes** → **bằng nhau**. Value Object là **immutable**.

```java
// Value Object — immutable, equality by value
public record Money(BigDecimal amount, Currency currency) {

    public Money {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Số tiền không được âm");
        }
        Objects.requireNonNull(currency);
    }

    public Money add(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new DomainException("Không thể cộng 2 loại tiền tệ khác nhau");
        }
        return new Money(this.amount.add(other.amount), this.currency);
    }

    public Money multiply(int quantity) {
        return new Money(this.amount.multiply(BigDecimal.valueOf(quantity)), this.currency);
    }

    public static final Money ZERO = new Money(BigDecimal.ZERO, Currency.getInstance("VND"));
}

// Value Object cho Address
public record Address(String street, String city, String province, String zipCode) {
    // 2 Address cùng giá trị → bằng nhau (nhờ Record tự generate equals/hashCode)
}

// Sử dụng
Money price1 = new Money(new BigDecimal("100000"), Currency.getInstance("VND"));
Money price2 = new Money(new BigDecimal("100000"), Currency.getInstance("VND"));
System.out.println(price1.equals(price2)); // true — equality by value
```

**Entity vs Value Object:**

| Tiêu chí | Entity | Value Object |
|---|---|---|
| Định danh | Bởi **ID** | Bởi **attributes** |
| Mutable? | Có thể thay đổi state | **Immutable** — tạo mới khi cần thay đổi |
| Equality | So sánh **ID** | So sánh **tất cả fields** |
| Lifecycle | Có vòng đời riêng (create, update, delete) | Gắn liền với Entity |
| Ví dụ | Order, Customer, Product | Money, Address, DateRange, Email |

---

#### 5. Aggregate & Aggregate Root

**Aggregate** là một nhóm Entity và Value Object được gom lại thành **1 đơn vị consistency** (nhất quán). **Aggregate Root** là entity chính, đóng vai trò **gateway** — mọi thay đổi bên trong aggregate phải đi qua root.

```
Aggregate: Order
┌──────────────────────────────────────────────┐
│                                              │
│   ┌──────────────┐                           │
│   │    Order      │  ← Aggregate Root         │
│   │  (Entity)     │                           │
│   │  - id         │                           │
│   │  - status     │                           │
│   │  - total      │                           │
│   └──────┬───────┘                           │
│          │ contains                          │
│   ┌──────▼───────┐   ┌──────────────┐        │
│   │  OrderItem   │   │  OrderItem   │        │
│   │ (Entity/VO)  │   │ (Entity/VO)  │        │
│   │ - productId  │   │ - productId  │        │
│   │ - quantity   │   │ - quantity   │        │
│   │ - price      │   │ - price      │        │
│   └──────────────┘   └──────────────┘        │
│                                              │
│   ┌──────────────┐                           │
│   │ ShippingAddr │  ← Value Object            │
│   │ - street     │                           │
│   │ - city       │                           │
│   └──────────────┘                           │
└──────────────────────────────────────────────┘

Quy tắc:
1. Bên ngoài CHỈ reference Aggregate Root (Order), KHÔNG trực tiếp access OrderItem
2. Mọi thay đổi OrderItem PHẢI đi qua Order (root)
3. 1 transaction = 1 aggregate (không cross-aggregate transaction)
```

```java
// Aggregate Root — Order
public class Order {
    private OrderId id;
    private List<OrderItem> items = new ArrayList<>();   // bên trong aggregate
    private Address shippingAddress;                      // value object

    // ✅ Thao tác OrderItem PHẢI qua Order (Aggregate Root)
    public void addItem(ProductId productId, int quantity, Money price) {
        OrderItem item = new OrderItem(productId, quantity, price);
        this.items.add(item);
        this.recalculateTotal();
    }

    public void removeItem(ProductId productId) {
        items.removeIf(item -> item.getProductId().equals(productId));
        recalculateTotal();
    }

    // ❌ KHÔNG expose list để bên ngoài modify trực tiếp
    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items); // immutable view
    }
}

// ❌ Sai: truy cập trực tiếp OrderItem từ bên ngoài
// orderItemRepository.save(new OrderItem(...)); // KHÔNG! OrderItem không có repo riêng

// ✅ Đúng: thao tác qua Aggregate Root
// order.addItem(productId, 2, price);
// orderRepository.save(order); // save toàn bộ aggregate
```

---

#### 6. Repository (DDD Repository Pattern)

**Abstraction cho data access** — domain layer chỉ biết interface, không biết database technology.

```java
// Domain Layer — chỉ define interface
public interface OrderRepository {
    Order findById(OrderId id);
    void save(Order order);
    void delete(Order order);
    List<Order> findByCustomerId(CustomerId customerId);
}

// Infrastructure Layer — implementation cụ thể
@Repository
public class JpaOrderRepository implements OrderRepository {
    @PersistenceContext
    private EntityManager em;

    @Override
    public Order findById(OrderId id) {
        return em.find(Order.class, id);
    }

    @Override
    public void save(Order order) {
        em.persist(order);
    }
}

// → Domain layer KHÔNG phụ thuộc vào JPA, Hibernate, hay bất kỳ DB nào
// → Có thể swap sang MongoDB, Redis... mà không sửa domain code
```

---

#### 7. Domain Event

**Sự kiện xảy ra trong domain** — dùng để giao tiếp giữa các Bounded Context hoặc trigger side effects.

```java
// Domain Event
public record OrderConfirmedEvent(
    OrderId orderId,
    CustomerId customerId,
    Money totalAmount,
    LocalDateTime occurredAt
) {
    public OrderConfirmedEvent(OrderId orderId, CustomerId customerId, Money totalAmount) {
        this(orderId, customerId, totalAmount, LocalDateTime.now());
    }
}

// Raise event trong Entity
public class Order {
    public void confirm() {
        this.status = OrderStatus.CONFIRMED;
        // Đăng ký domain event
        registerEvent(new OrderConfirmedEvent(this.id, this.customerId, this.totalAmount));
    }
}

// Event Handler — lắng nghe event ở context khác
@Component
public class OrderConfirmedHandler {

    @EventListener
    public void handle(OrderConfirmedEvent event) {
        // Gửi email xác nhận
        emailService.sendOrderConfirmation(event.customerId(), event.orderId());
        // Tạo shipping request
        shippingService.createShipment(event.orderId());
    }
}
```

---

#### 8. Domain Service

Chứa **business logic không thuộc về bất kỳ entity nào cụ thể** — thường liên quan đến nhiều entity hoặc aggregate.

```java
// Domain Service — logic liên quan nhiều entity
public class PricingService {

    public Money calculateFinalPrice(Order order, Customer customer, List<Promotion> promotions) {
        Money basePrice = order.getTotalAmount();

        // Áp dụng VIP discount
        if (customer.isVip()) {
            basePrice = basePrice.applyDiscount(Percentage.of(10));
        }

        // Áp dụng promotions
        for (Promotion promo : promotions) {
            if (promo.isApplicable(order)) {
                basePrice = promo.apply(basePrice);
            }
        }

        return basePrice;
    }
}

// Phân biệt: Domain Service vs Application Service
// Domain Service: business logic (PricingService, TransferService)
// Application Service: orchestration (OrderApplicationService)
```

---

#### 9. Application Service (Use Case)

**Orchestrator** — điều phối flow, gọi domain objects, KHÔNG chứa business logic.

```java
@Service
@Transactional
public class OrderApplicationService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final PricingService pricingService;
    private final EventPublisher eventPublisher;

    // Use case: Place Order
    public OrderId placeOrder(PlaceOrderCommand command) {
        // 1. Load domain objects
        Customer customer = customerRepository.findById(command.customerId());
        Order order = Order.create(customer.getId());

        // 2. Delegate business logic cho domain
        for (var item : command.items()) {
            order.addItem(item.productId(), item.quantity(), item.price());
        }

        // 3. Domain service cho cross-entity logic
        Money finalPrice = pricingService.calculateFinalPrice(order, customer, getPromotions());

        // 4. Confirm order
        order.confirm();

        // 5. Persist
        orderRepository.save(order);

        // 6. Publish domain events
        eventPublisher.publishAll(order.getDomainEvents());

        return order.getId();
    }
}
```

---

#### Layered Architecture trong DDD

```
┌─────────────────────────────────────────────────────────┐
│                   Presentation Layer                     │
│              (Controller, REST API, UI)                   │
├─────────────────────────────────────────────────────────┤
│                   Application Layer                      │
│        (Application Service, Use Case, DTO, Command)     │
│        → Điều phối flow, KHÔNG chứa business logic       │
├─────────────────────────────────────────────────────────┤
│                     Domain Layer                         │
│    (Entity, Value Object, Aggregate, Domain Service,     │
│     Repository Interface, Domain Event)                  │
│    → TRUNG TÂM — chứa TẤT CẢ business logic            │
│    → KHÔNG phụ thuộc bất kỳ layer nào khác              │
├─────────────────────────────────────────────────────────┤
│                  Infrastructure Layer                    │
│     (JPA Repository Impl, External API, Message Queue,   │
│      Email Service, File Storage)                        │
│     → Implement các interface từ Domain Layer            │
└─────────────────────────────────────────────────────────┘

Quy tắc phụ thuộc (Dependency Rule):
  Presentation → Application → Domain ← Infrastructure
  Domain KHÔNG import bất kỳ layer nào khác!
```

---

#### DDD: Khi nào nên dùng?

| ✅ Nên dùng | ❌ Không nên dùng |
|---|---|
| Domain phức tạp, nhiều business rules | CRUD đơn giản (todo app, blog) |
| Cần collaboration chặt chẽ với domain expert | Team nhỏ, deadline gấp |
| System dài hạn, cần maintain nhiều năm | Prototype, MVP |
| Microservices architecture | Monolith nhỏ |

---

## 12. TDD — Test-Driven Development

### TDD là gì?

**Test-Driven Development (TDD)** là phương pháp phát triển phần mềm theo vòng lặp ngắn: **viết test TRƯỚC, viết code SAU**. TDD được phổ biến bởi **Kent Beck**.

### Vòng lặp Red-Green-Refactor

```
       ┌──────────┐
       │  1. RED   │  Viết test → test FAIL (chưa có code)
       └────┬─────┘
            │
       ┌────▼─────┐
       │ 2. GREEN  │  Viết code TỐI THIỂU để test PASS
       └────┬─────┘
            │
       ┌────▼──────┐
       │3. REFACTOR │  Cải thiện code, giữ test PASS
       └────┬──────┘
            │
            └──→ Lặp lại từ bước 1
```

| Phase | Mô tả | Thời gian |
|---|---|---|
| 🔴 **RED** | Viết 1 test mô tả behavior mong muốn → chạy → **FAIL** | 1-3 phút |
| 🟢 **GREEN** | Viết code **tối thiểu** (chỉ đủ để test pass) → chạy → **PASS** | 3-5 phút |
| 🔵 **REFACTOR** | Cải thiện code (remove duplication, clean up) → chạy → vẫn **PASS** | 2-5 phút |

> [!IMPORTANT]
> Vòng lặp Red-Green-Refactor nên **rất ngắn** (vài phút). Nếu mất > 10 phút cho 1 cycle → bạn đang viết quá nhiều code 1 lúc.

---

### Ví dụ TDD chi tiết: Xây dựng Calculator

#### Bước 1: 🔴 RED — Viết test trước

```java
// CalculatorTest.java — viết test TRƯỚC khi có class Calculator
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void shouldAddTwoNumbers() {
        Calculator calc = new Calculator();  // ❌ COMPILE ERROR — chưa có class!
        assertEquals(5, calc.add(2, 3));
    }
}
// → Chạy test → FAIL (RED) ← đúng mong đợi!
```

#### Bước 2: 🟢 GREEN — Viết code tối thiểu

```java
// Calculator.java — viết code TỐI THIỂU để test pass
public class Calculator {
    public int add(int a, int b) {
        return a + b;   // chỉ đủ để test pass, không thêm gì thừa
    }
}
// → Chạy test → PASS (GREEN) ✅
```

#### Bước 3: Thêm test mới → 🔴 RED → 🟢 GREEN → 🔵 REFACTOR

```java
// Thêm test cho subtract
@Test
void shouldSubtractTwoNumbers() {
    Calculator calc = new Calculator();
    assertEquals(1, calc.subtract(3, 2));
}
// → FAIL (RED) — chưa có method subtract

// Viết code
public int subtract(int a, int b) {
    return a - b;
}
// → PASS (GREEN) ✅

// Thêm test cho divide
@Test
void shouldThrowWhenDivideByZero() {
    Calculator calc = new Calculator();
    assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
}

// Viết code
public double divide(int a, int b) {
    if (b == 0) throw new ArithmeticException("Cannot divide by zero");
    return (double) a / b;
}

// 🔵 REFACTOR: extract common setup
class CalculatorTest {
    private final Calculator calc = new Calculator(); // extract field

    @Test void shouldAdd()      { assertEquals(5, calc.add(2, 3)); }
    @Test void shouldSubtract() { assertEquals(1, calc.subtract(3, 2)); }
    @Test void shouldDivide()   { assertEquals(2.5, calc.divide(5, 2)); }
    @Test void shouldThrowWhenDivideByZero() {
        assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
    }
}
```

---

### Ví dụ TDD thực tế: Domain Service với Mocking

```java
// 🔴 RED — Viết test cho OrderService.placeOrder()
@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock private OrderRepository orderRepository;
    @Mock private InventoryService inventoryService;
    @Mock private PaymentGateway paymentGateway;

    @InjectMocks
    private OrderService orderService;

    @Test
    void shouldPlaceOrderSuccessfully() {
        // Given (Arrange)
        OrderRequest request = new OrderRequest("CUST-1", List.of(
            new OrderItemRequest("PROD-1", 2, new BigDecimal("50000"))
        ));
        when(inventoryService.isAvailable("PROD-1", 2)).thenReturn(true);
        when(paymentGateway.charge(any(), any())).thenReturn(PaymentResult.success());

        // When (Act)
        OrderId orderId = orderService.placeOrder(request);

        // Then (Assert)
        assertNotNull(orderId);
        verify(inventoryService).reserveStock("PROD-1", 2);
        verify(paymentGateway).charge(eq("CUST-1"), eq(new BigDecimal("100000")));
        verify(orderRepository).save(any(Order.class));
    }

    @Test
    void shouldRejectOrderWhenOutOfStock() {
        // Given
        OrderRequest request = new OrderRequest("CUST-1", List.of(
            new OrderItemRequest("PROD-1", 100, new BigDecimal("50000"))
        ));
        when(inventoryService.isAvailable("PROD-1", 100)).thenReturn(false);

        // When & Then
        assertThrows(OutOfStockException.class, () -> orderService.placeOrder(request));
        verify(paymentGateway, never()).charge(any(), any()); // payment KHÔNG được gọi
        verify(orderRepository, never()).save(any());          // order KHÔNG được lưu
    }

    @Test
    void shouldRollbackWhenPaymentFails() {
        // Given
        OrderRequest request = new OrderRequest("CUST-1", List.of(
            new OrderItemRequest("PROD-1", 2, new BigDecimal("50000"))
        ));
        when(inventoryService.isAvailable("PROD-1", 2)).thenReturn(true);
        when(paymentGateway.charge(any(), any())).thenReturn(PaymentResult.failed("Insufficient funds"));

        // When & Then
        assertThrows(PaymentFailedException.class, () -> orderService.placeOrder(request));
        verify(inventoryService).releaseStock("PROD-1", 2); // stock được release lại
    }
}
```

```java
// 🟢 GREEN — Viết OrderService đủ để pass tests
@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final InventoryService inventoryService;
    private final PaymentGateway paymentGateway;

    public OrderService(OrderRepository repo, InventoryService inv, PaymentGateway pay) {
        this.orderRepository = repo;
        this.inventoryService = inv;
        this.paymentGateway = pay;
    }

    public OrderId placeOrder(OrderRequest request) {
        // Check stock
        for (var item : request.items()) {
            if (!inventoryService.isAvailable(item.productId(), item.quantity())) {
                throw new OutOfStockException(item.productId());
            }
        }

        // Reserve stock
        for (var item : request.items()) {
            inventoryService.reserveStock(item.productId(), item.quantity());
        }

        // Charge payment
        BigDecimal total = request.items().stream()
            .map(i -> i.price().multiply(BigDecimal.valueOf(i.quantity())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        PaymentResult result = paymentGateway.charge(request.customerId(), total);
        if (!result.isSuccess()) {
            // Rollback stock
            for (var item : request.items()) {
                inventoryService.releaseStock(item.productId(), item.quantity());
            }
            throw new PaymentFailedException(result.reason());
        }

        // Create and save order
        Order order = Order.create(request.customerId(), request.items());
        orderRepository.save(order);
        return order.getId();
    }
}
```

---

### Các loại Test trong TDD

```
                          ┌───────────────────┐
                          │  E2E Tests        │  ← Ít nhất, chậm nhất
                          │ (Integration Test) │
                       ┌──┴───────────────────┴──┐
                       │   Integration Tests      │
                       │ (Service + DB, API test)  │
                    ┌──┴──────────────────────────┴──┐
                    │       Unit Tests                │  ← Nhiều nhất, nhanh nhất
                    │  (Pure logic, isolated, mocked) │
                    └─────────────────────────────────┘
                           Test Pyramid
```

| Loại | Tốc độ | Scope | Ví dụ |
|---|---|---|---|
| **Unit Test** | ⚡ Rất nhanh (ms) | 1 class/method | `CalculatorTest`, `OrderTest` |
| **Integration Test** | 🔄 Trung bình (s) | Nhiều component + DB | `OrderRepositoryTest` |
| **E2E Test** | 🐢 Chậm (s-min) | Toàn bộ system | `PlaceOrderE2ETest` |

```java
// Unit Test — nhanh, isolated, dùng mock
@Test
void unitTest() {
    when(mockRepo.findById(1L)).thenReturn(Optional.of(testUser));
    User user = userService.getUser(1L);
    assertEquals("Alice", user.getName());
}

// Integration Test — Spring context + real DB
@SpringBootTest
@Transactional
class OrderRepositoryIntegrationTest {
    @Autowired private OrderRepository orderRepository;

    @Test
    void shouldSaveAndFindOrder() {
        Order order = Order.create("CUST-1");
        orderRepository.save(order);

        Order found = orderRepository.findById(order.getId());
        assertNotNull(found);
        assertEquals("CUST-1", found.getCustomerId());
    }
}

// E2E Test — full HTTP request
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class OrderE2ETest {
    @Autowired private TestRestTemplate restTemplate;

    @Test
    void shouldPlaceOrderViaAPI() {
        var request = new OrderRequest("CUST-1", List.of(/*...*/));
        ResponseEntity<OrderResponse> response = restTemplate
            .postForEntity("/api/orders", request, OrderResponse.class);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody().orderId());
    }
}
```

---

### Annotations phổ biến trong JUnit 5

| Annotation | Mô tả |
|---|---|
| `@Test` | Đánh dấu method là test |
| `@BeforeEach` | Chạy trước **mỗi** test method |
| `@AfterEach` | Chạy sau **mỗi** test method |
| `@BeforeAll` | Chạy 1 lần trước **tất cả** tests (static) |
| `@AfterAll` | Chạy 1 lần sau **tất cả** tests (static) |
| `@DisplayName` | Tên hiển thị cho test |
| `@Disabled` | Bỏ qua test |
| `@ParameterizedTest` | Test với nhiều bộ input |
| `@Nested` | Nhóm test liên quan |
| `@Tag` | Gắn tag để filter |
| `@ExtendWith` | Register extension (VD: MockitoExtension) |

```java
class UserServiceTest {

    @BeforeEach
    void setUp() {
        // Chạy trước mỗi test — khởi tạo data
    }

    @Nested
    @DisplayName("Khi tạo user mới")
    class WhenCreatingUser {

        @Test
        @DisplayName("nên thành công với data hợp lệ")
        void shouldCreateUserSuccessfully() { /* ... */ }

        @Test
        @DisplayName("nên fail khi email đã tồn tại")
        void shouldFailWhenEmailExists() { /* ... */ }
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "invalid-email", "a@", "@b.com"})
    @DisplayName("nên reject email không hợp lệ")
    void shouldRejectInvalidEmail(String email) {
        assertThrows(InvalidEmailException.class,
            () -> userService.createUser("Alice", email));
    }
}
```

---

### Assertion Methods thông dụng

```java
// JUnit 5 Assertions
assertEquals(expected, actual);            // so sánh bằng
assertNotEquals(a, b);                      // so sánh khác
assertTrue(condition);                     // kiểm tra true
assertFalse(condition);                    // kiểm tra false
assertNull(object);                        // kiểm tra null
assertNotNull(object);                     // kiểm tra not null
assertThrows(Exception.class, () -> { });  // kiểm tra throw exception
assertDoesNotThrow(() -> { });             // kiểm tra KHÔNG throw
assertTimeout(Duration.ofSeconds(1), () -> { }); // timeout
assertAll(                                 // kiểm tra TẤT CẢ (không dừng sớm)
    () -> assertEquals("Alice", user.getName()),
    () -> assertEquals(25, user.getAge()),
    () -> assertNotNull(user.getEmail())
);

// AssertJ — fluent, readable assertions (khuyến khích)
assertThat(user.getName()).isEqualTo("Alice");
assertThat(list).hasSize(3).contains("A", "B").doesNotContain("D");
assertThat(user.getAge()).isGreaterThan(18).isLessThan(65);
assertThatThrownBy(() -> service.delete(null))
    .isInstanceOf(IllegalArgumentException.class)
    .hasMessageContaining("null");
```

---

### Mockito — Framework Mocking phổ biến nhất

```java
// Tạo mock
@Mock private UserRepository userRepository;     // annotation
UserRepository mockRepo = mock(UserRepository.class); // manual

// Stub — định nghĩa behavior
when(mockRepo.findById(1L)).thenReturn(Optional.of(user));
when(mockRepo.findByEmail("a@b.com")).thenThrow(new NotFoundException());
when(mockRepo.save(any(User.class))).thenAnswer(invocation -> {
    User saved = invocation.getArgument(0);
    saved.setId(1L); // simulate auto-generated ID
    return saved;
});

// Verify — kiểm tra method ĐÃ được gọi
verify(mockRepo).save(any(User.class));           // đã gọi save() 1 lần
verify(mockRepo, times(2)).findById(anyLong());   // đã gọi findById() 2 lần
verify(mockRepo, never()).delete(any());           // KHÔNG gọi delete()

// Argument Captor — capture argument để verify chi tiết
ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
verify(mockRepo).save(captor.capture());
User savedUser = captor.getValue();
assertEquals("Alice", savedUser.getName());
assertEquals("alice@mail.com", savedUser.getEmail());
```

---

### TDD Best Practices

| Practice | Mô tả |
|---|---|
| **Test behavior, not implementation** | Test **kết quả** (what), không test **cách thực hiện** (how) |
| **One assertion per concept** | Mỗi test tập trung vào **1 behavior** |
| **Arrange-Act-Assert (AAA)** | Cấu trúc rõ ràng: Setup → Execute → Verify |
| **Given-When-Then** | Tương tự AAA, dùng trong BDD style |
| **FIRST principles** | **F**ast, **I**ndependent, **R**epeatable, **S**elf-validating, **T**imely |
| **Test naming convention** | `should_ExpectedResult_When_Condition()` hoặc `givenX_whenY_thenZ()` |
| **Don't mock what you don't own** | Wrap 3rd party API, mock wrapper thay vì mock trực tiếp |

```java
// ✅ Test behavior
@Test
void shouldRejectOrderWhenCustomerBlacklisted() {
    // Given
    given(customerRepo.findById("C1")).willReturn(blacklistedCustomer);

    // When & Then
    assertThatThrownBy(() -> orderService.placeOrder(orderRequest))
        .isInstanceOf(CustomerBlacklistedException.class)
        .hasMessageContaining("blacklisted");
}

// ❌ Test implementation (brittle — dễ break khi refactor)
@Test
void shouldCallValidateMethodBeforeSaving() {
    orderService.placeOrder(request);
    verify(validator).validate(request); // nếu refactor bỏ validator → test break
}
```

---

### TDD: Khi nào nên dùng?

| ✅ Nên dùng | ❌ Có thể skip |
|---|---|
| Business logic phức tạp | UI/layout code |
| Code cần maintain lâu dài | Prototype nhanh |
| API contract | Exploratory/spike code |
| Fixing bugs (viết test reproduce bug trước) | Simple CRUD (auto-generated) |
| Domain service, validation | Infrastructure wiring |

> [!TIP]
> **TDD + DDD** là combo cực mạnh:
> - TDD giúp bạn **thiết kế API** (interface) tốt hơn vì bạn là "consumer đầu tiên"
> - DDD giúp bạn biết **test cái gì** (domain logic, business rules)
> - Domain Entity/Value Object dễ unit test (pure logic, không dependency)
> - Application Service test bằng mock (verify orchestration)

---

## 🎯 Bonus: Spring Batch — Xử lý hàng loạt

> [!IMPORTANT]
> Phần này dành riêng cho dự án **LG U+ Wafful** — yêu cầu phát triển **Java Batch** trên nền tảng framework nội bộ. Spring Batch là nền tảng cốt lõi mà Wafful framework được xây dựng trên.

### Câu B1: Spring Batch là gì? Khi nào dùng?

**Spring Batch** là framework xử lý hàng loạt (batch processing) của Spring, dùng để xử lý **lượng lớn dữ liệu** mà không cần tương tác người dùng.

**Khi nào dùng Batch Processing?**

| Tình huống | Ví dụ thực tế |
|---|---|
| Xử lý dữ liệu lớn định kỳ | Tính cước viễn thông hàng tháng (LG U+) |
| ETL (Extract-Transform-Load) | Đồng bộ dữ liệu giữa các hệ thống |
| Tạo báo cáo hàng loạt | Xuất hóa đơn, báo cáo cuối ngày |
| Migration dữ liệu | Chuyển đổi data từ hệ thống cũ sang mới |
| File processing | Đọc/ghi CSV, XML, flat files |

**Đặc điểm chính:**
- Xử lý **không tương tác** (headless) — chạy tự động, không cần UI
- Hỗ trợ **restart/retry** — resume từ điểm dừng khi lỗi
- **Chunk-based processing** — xử lý theo từng chunk, tiết kiệm memory
- **Transaction management** — mỗi chunk là 1 transaction
- **Parallel processing** — hỗ trợ multi-thread, partitioning

---

### Câu B2: Kiến trúc Spring Batch gồm những gì?

```
Spring Batch Architecture:

┌─────────────────────────────────────────────────────────────┐
│                      JobLauncher                            │
│              (khởi chạy Job với JobParameters)               │
└──────────────────────┬──────────────────────────────────────┘
                       │
                       ▼
┌─────────────────────────────────────────────────────────────┐
│                         Job                                 │
│    (đại diện cho 1 quy trình batch hoàn chỉnh)              │
│                                                             │
│  ┌──────────┐   ┌──────────┐   ┌──────────┐                │
│  │  Step 1  │──→│  Step 2  │──→│  Step 3  │                │
│  └──────────┘   └──────────┘   └──────────┘                │
│       │                                                     │
│       ▼                                                     │
│  ┌──────────────────────────────────┐                       │
│  │         Chunk-Oriented Step       │                       │
│  │  ┌────────┐ ┌──────────┐ ┌──────┐│                       │
│  │  │ Reader │→│Processor │→│Writer││                       │
│  │  └────────┘ └──────────┘ └──────┘│                       │
│  └──────────────────────────────────┘                       │
└─────────────────────────────────────────────────────────────┘
                       │
                       ▼
┌─────────────────────────────────────────────────────────────┐
│                   JobRepository                             │
│       (lưu metadata: status, step execution, restart)       │
└─────────────────────────────────────────────────────────────┘
```

| Component | Vai trò |
|---|---|
| **Job** | Đại diện cho 1 batch process hoàn chỉnh, chứa nhiều Step |
| **Step** | 1 bước trong Job — có thể là Chunk-oriented hoặc Tasklet |
| **ItemReader** | Đọc dữ liệu từ nguồn (DB, file, queue...) |
| **ItemProcessor** | Xử lý/biến đổi dữ liệu (validate, transform, filter) |
| **ItemWriter** | Ghi kết quả (insert DB, tạo file, gọi API...) |
| **JobLauncher** | Khởi chạy Job với các tham số |
| **JobRepository** | Lưu trữ metadata (execution status, restart info) |
| **JobParameters** | Tham số truyền vào Job (ngày chạy, file path...) |

---

### Câu B3: Chunk-Oriented Processing hoạt động thế nào?

**Chunk-oriented** = xử lý dữ liệu theo **từng nhóm (chunk)**, không phải từng record một.

```
Chunk Processing Flow (chunk-size = 3):

     ItemReader          ItemProcessor        ItemWriter
    ┌──────────┐        ┌──────────────┐     ┌──────────┐
    │ read()→A │───────→│ process(A)→A'│     │          │
    │ read()→B │───────→│ process(B)→B'│────→│ write    │
    │ read()→C │───────→│ process(C)→C'│     │([A',B',C'])│
    └──────────┘        └──────────────┘     └──────────┘
         ↑                                        │
         │           ◄── 1 transaction ──►        │
         │                                        │
    ┌──────────┐        ┌──────────────┐     ┌──────────┐
    │ read()→D │───────→│ process(D)→D'│     │          │
    │ read()→E │───────→│ process(E)→E'│────→│ write    │
    │ read()→F │───────→│ process(F)→F'│     │([D',E',F'])│
    └──────────┘        └──────────────┘     └──────────┘
         ↑                                        │
         │           ◄── 1 transaction ──►        │
         ...
    │ read()→null │ → END (không còn data)
```

**Lợi ích chunk processing:**
- **Memory efficient** — chỉ giữ chunk-size items trong memory
- **Transaction control** — mỗi chunk commit 1 lần, lỗi chỉ rollback chunk đó
- **Restart** — biết chunk nào đã xong, resume từ chunk tiếp theo

```java
@Configuration
@EnableBatchProcessing
public class BatchConfig {

    @Bean
    public Job billingJob(JobRepository jobRepository, Step billingStep) {
        return new JobBuilder("billingJob", jobRepository)
                .start(billingStep)
                .build();
    }

    @Bean
    public Step billingStep(JobRepository jobRepository,
                            PlatformTransactionManager txManager,
                            ItemReader<UsageRecord> reader,
                            ItemProcessor<UsageRecord, BillingRecord> processor,
                            ItemWriter<BillingRecord> writer) {
        return new StepBuilder("billingStep", jobRepository)
                .<UsageRecord, BillingRecord>chunk(100, txManager) // chunk size = 100
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .faultTolerant()
                .retryLimit(3)                    // retry tối đa 3 lần
                .retry(DeadlockLoserDataAccessException.class)
                .skipLimit(10)                    // skip tối đa 10 records lỗi
                .skip(ValidationException.class)
                .build();
    }
}
```

---

### Câu B4: Tasklet vs Chunk-oriented Step khác gì?

| Tiêu chí | Tasklet | Chunk-Oriented |
|---|---|---|
| Cách xử lý | Chạy 1 lần duy nhất (single operation) | Đọc-xử lý-ghi theo chunk |
| Use case | Cleanup files, gọi stored procedure, tạo thư mục | Xử lý data lớn (ETL, migration) |
| Transaction | 1 transaction cho toàn bộ | 1 transaction per chunk |
| Restart | Khó restart (phải tự implement) | Tự động restart từ chunk dở |
| Memory | Phụ thuộc implementation | Kiểm soát tốt qua chunk size |

```java
// Tasklet — dùng cho operation đơn giản
@Bean
public Step cleanupStep(JobRepository jobRepository, PlatformTransactionManager txManager) {
    return new StepBuilder("cleanupStep", jobRepository)
            .tasklet((contribution, chunkContext) -> {
                // Xóa file tạm sau khi xử lý xong
                Files.deleteIfExists(Path.of("/tmp/billing_temp.csv"));
                log.info("Cleanup completed");
                return RepeatStatus.FINISHED;  // FINISHED = chạy 1 lần
                // return RepeatStatus.CONTINUABLE; // lặp lại cho đến khi FINISHED
            }, txManager)
            .build();
}

// Job với cả Tasklet và Chunk steps
@Bean
public Job fullJob(JobRepository repo, Step extractStep, Step transformStep, Step cleanupStep) {
    return new JobBuilder("fullJob", repo)
            .start(extractStep)          // Step 1: Chunk — đọc file CSV
            .next(transformStep)         // Step 2: Chunk — transform + ghi DB
            .next(cleanupStep)           // Step 3: Tasklet — cleanup files
            .build();
}
```

---

### Câu B5: ItemReader, ItemProcessor, ItemWriter là gì?

#### **ItemReader** — Đọc dữ liệu

| Built-in Reader | Nguồn dữ liệu |
|---|---|
| `JdbcCursorItemReader` | DB qua JDBC Cursor (forward-only, low memory) |
| `JdbcPagingItemReader` | DB qua JDBC Paging (thread-safe) |
| `JpaPagingItemReader` | DB qua JPA |
| `FlatFileItemReader` | File CSV, fixed-width, delimited |
| `StaxEventItemReader` | XML file |
| `JsonItemReader` | JSON file |
| `KafkaItemReader` | Kafka topic |

```java
// JdbcCursorItemReader — đọc từ Oracle DB (phổ biến trong dự án LG U+)
@Bean
public JdbcCursorItemReader<UsageRecord> reader(DataSource dataSource) {
    return new JdbcCursorItemReaderBuilder<UsageRecord>()
            .name("usageReader")
            .dataSource(dataSource)
            .sql("SELECT user_id, call_duration, data_usage, billing_date " +
                 "FROM T_USAGE_HISTORY " +
                 "WHERE billing_date = ? AND process_flag = 'N' " +
                 "ORDER BY user_id")
            .preparedStatementSetter(ps -> ps.setDate(1, billingDate))
            .rowMapper((rs, rowNum) -> UsageRecord.builder()
                    .userId(rs.getString("user_id"))
                    .callDuration(rs.getLong("call_duration"))
                    .dataUsage(rs.getLong("data_usage"))
                    .billingDate(rs.getDate("billing_date").toLocalDate())
                    .build())
            .fetchSize(1000)  // Oracle: set fetchSize lớn để giảm round-trip
            .build();
}

// FlatFileItemReader — đọc từ file CSV
@Bean
public FlatFileItemReader<UsageRecord> csvReader() {
    return new FlatFileItemReaderBuilder<UsageRecord>()
            .name("csvReader")
            .resource(new FileSystemResource("/data/usage_202608.csv"))
            .delimited()
            .delimiter(",")
            .names("userId", "callDuration", "dataUsage", "billingDate")
            .targetType(UsageRecord.class)
            .linesToSkip(1)      // skip header
            .build();
}
```

#### **ItemProcessor** — Xử lý/biến đổi dữ liệu

```java
@Component
public class BillingProcessor implements ItemProcessor<UsageRecord, BillingRecord> {

    @Override
    public BillingRecord process(UsageRecord usage) throws Exception {
        // Return null → bỏ qua record này (filtered out)
        if (usage.getCallDuration() == 0 && usage.getDataUsage() == 0) {
            return null;  // skip record không có sử dụng
        }

        // Transform: tính cước dựa trên usage
        double callCharge = usage.getCallDuration() * 1.5;  // 1.5 won/giây
        double dataCharge = usage.getDataUsage() * 0.01;    // 0.01 won/KB
        double totalCharge = callCharge + dataCharge;

        return BillingRecord.builder()
                .userId(usage.getUserId())
                .callCharge(callCharge)
                .dataCharge(dataCharge)
                .totalCharge(totalCharge)
                .billingDate(usage.getBillingDate())
                .status("CALCULATED")
                .build();
    }
}

// Composite Processor — chain nhiều processor
@Bean
public CompositeItemProcessor<UsageRecord, BillingRecord> compositeProcessor() {
    return new CompositeItemProcessorBuilder<UsageRecord, BillingRecord>()
            .delegates(List.of(
                    validationProcessor,    // Step 1: validate
                    transformProcessor,     // Step 2: transform
                    enrichmentProcessor     // Step 3: enrich data
            ))
            .build();
}
```

#### **ItemWriter** — Ghi kết quả

```java
// JdbcBatchItemWriter — ghi vào Oracle DB
@Bean
public JdbcBatchItemWriter<BillingRecord> writer(DataSource dataSource) {
    return new JdbcBatchItemWriterBuilder<BillingRecord>()
            .dataSource(dataSource)
            .sql("INSERT INTO T_BILLING (user_id, call_charge, data_charge, " +
                 "total_charge, billing_date, status, created_at) " +
                 "VALUES (:userId, :callCharge, :dataCharge, " +
                 ":totalCharge, :billingDate, :status, SYSDATE)")
            .beanMapped()  // map field name → :parameter
            .build();
}

// CompositeItemWriter — ghi vào nhiều đích
@Bean
public CompositeItemWriter<BillingRecord> compositeWriter() {
    return new CompositeItemWriterBuilder<BillingRecord>()
            .delegates(List.of(
                    dbWriter,       // ghi DB
                    fileWriter,     // ghi file backup
                    kafkaWriter     // gửi event notification
            ))
            .build();
}
```

---

### Câu B6: JobParameters và JobInstance, JobExecution là gì?

```
Job Instance & Execution:

 Job "billingJob"
     │
     ├── JobInstance (billingDate=2026-08-01)  ← "lần chạy logic"
     │       ├── JobExecution #1 (FAILED)      ← lần thực thi thứ 1 — lỗi
     │       └── JobExecution #2 (COMPLETED)   ← lần thực thi thứ 2 — thành công
     │
     └── JobInstance (billingDate=2026-08-02)  ← "lần chạy logic" khác
             └── JobExecution #3 (COMPLETED)
```

| Concept | Ý nghĩa |
|---|---|
| **JobParameters** | Tham số truyền vào Job (ngày chạy, file path...) — quyết định identity |
| **JobInstance** | = Job + JobParameters — đại diện cho 1 lần chạy logic duy nhất |
| **JobExecution** | 1 lần thực thi thực tế của JobInstance — có thể retry nhiều lần |
| **StepExecution** | 1 lần thực thi của Step — track read/write/skip count |
| **ExecutionContext** | Key-value store để share data giữa steps hoặc lưu state restart |

```java
// Truyền JobParameters khi chạy Job
JobParameters params = new JobParametersBuilder()
        .addString("billingDate", "2026-08-01")
        .addLong("runId", System.currentTimeMillis()) // unique per run
        .toJobParameters();

jobLauncher.run(billingJob, params);

// Đọc JobParameters trong Step
@Bean
@StepScope  // QUAN TRỌNG: cần @StepScope để inject late-binding parameters
public JdbcCursorItemReader<UsageRecord> reader(
        @Value("#{jobParameters['billingDate']}") String billingDate,
        DataSource dataSource) {
    // billingDate được inject từ JobParameters
    return new JdbcCursorItemReaderBuilder<UsageRecord>()
            .sql("SELECT * FROM T_USAGE WHERE billing_date = '" + billingDate + "'")
            .dataSource(dataSource)
            .build();
}
```

> [!WARNING]
> **@StepScope** là bắt buộc khi dùng `#{jobParameters['...']}`. Nếu không có @StepScope, Bean được tạo lúc startup → JobParameters chưa có giá trị → null.

---

### Câu B7: Skip, Retry, và Restart trong Spring Batch?

**Error Handling Strategy:**

| Chiến lược | Khi nào dùng | Ví dụ |
|---|---|---|
| **Skip** | Record lỗi không critical, bỏ qua được | Data validation fail |
| **Retry** | Lỗi tạm thời, thử lại có thể thành công | DB deadlock, network timeout |
| **Restart** | Job bị crash giữa chừng, chạy lại từ điểm dừng | Server restart, OOM |

```java
@Bean
public Step resilientStep(JobRepository jobRepository, PlatformTransactionManager txManager) {
    return new StepBuilder("resilientStep", jobRepository)
            .<Input, Output>chunk(100, txManager)
            .reader(reader)
            .processor(processor)
            .writer(writer)
            .faultTolerant()            // bật fault tolerance
            // --- Skip ---
            .skipLimit(50)              // tối đa skip 50 records
            .skip(ValidationException.class)      // skip khi validation lỗi
            .skip(FlatFileParseException.class)    // skip khi parse file lỗi
            .noSkip(DatabaseException.class)       // KHÔNG skip lỗi DB
            // --- Retry ---
            .retryLimit(3)              // retry tối đa 3 lần per item
            .retry(DeadlockLoserDataAccessException.class)  // retry khi deadlock
            .retry(OptimisticLockingFailureException.class) // retry khi OL fail
            .noRetry(NullPointerException.class)   // KHÔNG retry NPE
            // --- Listener ---
            .listener(skipListener)     // log skipped items
            .build();
}

// SkipListener — log các record bị skip
@Component
public class BatchSkipListener implements SkipListener<UsageRecord, BillingRecord> {
    @Override
    public void onSkipInRead(Throwable t) {
        log.warn("Skipped record in READ: {}", t.getMessage());
    }

    @Override
    public void onSkipInProcess(UsageRecord item, Throwable t) {
        log.warn("Skipped record in PROCESS: userId={}, error={}",
                item.getUserId(), t.getMessage());
    }

    @Override
    public void onSkipInWrite(BillingRecord item, Throwable t) {
        log.warn("Skipped record in WRITE: userId={}, error={}",
                item.getUserId(), t.getMessage());
    }
}
```

**Restart mechanism:**
```java
// Job được restart tự động nếu fail
// Spring Batch biết chạy đến Step nào, chunk nào → resume
// Cần cấu hình:
@Bean
public Step restartableStep() {
    return new StepBuilder("step1", jobRepository)
            .<Input, Output>chunk(100, txManager)
            .reader(reader)      // Reader phải support restart (implement ItemStream)
            .writer(writer)
            .allowStartIfComplete(false)  // default: không chạy lại step đã COMPLETED
            .startLimit(3)               // giới hạn số lần start step (default: Integer.MAX_VALUE)
            .build();
}
```

---

### Câu B8: Parallel Processing trong Spring Batch?

Có 4 cách chạy song song:

| Cách | Mô tả | Use case |
|---|---|---|
| **Multi-threaded Step** | 1 Step chạy nhiều thread | Tăng throughput cho 1 step |
| **Parallel Steps** | Nhiều Step chạy song song | Các step độc lập nhau |
| **Partitioning** | Chia data thành partitions, mỗi partition 1 thread | Data có thể phân chia (theo ID range, region) |
| **Remote Chunking** | Gửi chunk đến remote worker xử lý | Distributed processing |

```java
// 1. Multi-threaded Step — đơn giản nhất
@Bean
public Step multiThreadStep() {
    return new StepBuilder("multiThreadStep", jobRepository)
            .<Input, Output>chunk(100, txManager)
            .reader(reader)           // ⚠️ Reader PHẢI thread-safe!
            .processor(processor)
            .writer(writer)
            .taskExecutor(taskExecutor())  // chạy multi-thread
            .throttleLimit(4)              // tối đa 4 thread đồng thời
            .build();
}

@Bean
public TaskExecutor taskExecutor() {
    SimpleAsyncTaskExecutor executor = new SimpleAsyncTaskExecutor("batch-");
    executor.setConcurrencyLimit(4);
    return executor;
}

// 2. Parallel Steps — nhiều step chạy cùng lúc
@Bean
public Job parallelJob() {
    Flow flow1 = new FlowBuilder<SimpleFlow>("flow1")
            .start(stepA).build();
    Flow flow2 = new FlowBuilder<SimpleFlow>("flow2")
            .start(stepB).build();

    return new JobBuilder("parallelJob", jobRepository)
            .start(new FlowBuilder<SimpleFlow>("parallelFlow")
                    .split(new SimpleAsyncTaskExecutor())
                    .add(flow1, flow2)    // stepA và stepB chạy song song
                    .build())
            .end()
            .build();
}

// 3. Partitioning — chia dữ liệu theo range
@Bean
public Step masterStep() {
    return new StepBuilder("masterStep", jobRepository)
            .partitioner("workerStep", partitioner())  // chia data
            .step(workerStep())                         // step xử lý mỗi partition
            .gridSize(4)                                // 4 partitions
            .taskExecutor(taskExecutor())
            .build();
}

@Bean
public Partitioner partitioner() {
    // Chia data theo user_id range
    ColumnRangePartitioner partitioner = new ColumnRangePartitioner();
    partitioner.setColumn("user_id");
    partitioner.setTable("T_USAGE_HISTORY");
    partitioner.setDataSource(dataSource);
    return partitioner;
}
```

> [!WARNING]
> **Multi-threaded Step:** `JdbcCursorItemReader` **KHÔNG** thread-safe! Dùng `JdbcPagingItemReader` hoặc wrap bằng `SynchronizedItemStreamReader` khi chạy multi-thread.

---

### Câu B9: Scheduling Job — Lên lịch chạy batch thế nào?

```java
// Cách 1: @Scheduled (Spring built-in)
@Component
@EnableScheduling
public class BatchScheduler {

    private final JobLauncher jobLauncher;
    private final Job billingJob;

    @Scheduled(cron = "0 0 2 * * *")  // chạy lúc 2:00 AM hàng ngày
    public void runBillingJob() throws Exception {
        JobParameters params = new JobParametersBuilder()
                .addString("billingDate", LocalDate.now().minusDays(1).toString())
                .addLong("timestamp", System.currentTimeMillis())
                .toJobParameters();

        JobExecution execution = jobLauncher.run(billingJob, params);
        log.info("Job finished with status: {}", execution.getStatus());
    }
}

// Cách 2: Quartz Scheduler (cho scheduling phức tạp hơn)
// Cách 3: External scheduler (Jenkins, Airflow, cron, Kubernetes CronJob)
```

---

### Câu B10: Spring Batch Best Practices cho dự án LG U+?

| Thực hành | Lý do |
|---|---|
| **Set fetchSize lớn** cho Oracle Reader | Giảm DB round-trip (Oracle default fetchSize = 10, nên set 1000+) |
| **Dùng JdbcBatchItemWriter** thay vì JPA | Performance tốt hơn gấp nhiều lần cho batch insert |
| **Chunk size 100–1000** | Quá nhỏ → nhiều transaction overhead; quá lớn → memory + rollback lâu |
| **Không dùng JPA cho batch** | JPA persistence context tốn memory, flush/clear phức tạp |
| **Log execution context** | Dễ debug, biết step nào lỗi, record nào skip |
| **Idempotent design** | Job có thể restart, nên write phải idempotent (upsert thay vì insert) |
| **Externalize SQL** | Tách SQL ra file `.xml` hoặc constants — dễ review và maintain |
| **Test với data thực tế** | Batch thường lỗi khi data edge case — test với production-like data |

```java
// Best Practice: Idempotent writer (MERGE thay vì INSERT — Oracle)
@Bean
public JdbcBatchItemWriter<BillingRecord> idempotentWriter(DataSource dataSource) {
    return new JdbcBatchItemWriterBuilder<BillingRecord>()
            .dataSource(dataSource)
            .sql("MERGE INTO T_BILLING tgt " +
                 "USING (SELECT :userId AS user_id, :billingDate AS billing_date FROM DUAL) src " +
                 "ON (tgt.user_id = src.user_id AND tgt.billing_date = src.billing_date) " +
                 "WHEN MATCHED THEN UPDATE SET total_charge = :totalCharge, status = :status " +
                 "WHEN NOT MATCHED THEN INSERT (user_id, total_charge, billing_date, status) " +
                 "VALUES (:userId, :totalCharge, :billingDate, :status)")
            .beanMapped()
            .build();
}
```

---

## 🎯 Bonus: Pro*C & Oracle Migration

> [!IMPORTANT]
> Dự án LG U+ yêu cầu **đọc hiểu code Pro\*C** để migration sang **Java Batch**. Phần này giúp bạn nắm bản chất Pro\*C và cách mapping sang Java.

### Câu M1: Pro*C là gì? Tại sao dự án viễn thông Hàn Quốc dùng nhiều?

**Pro\*C** là một precompiler của Oracle cho phép **nhúng câu lệnh SQL trực tiếp vào mã nguồn C/C++**.

```
Pro*C Workflow:

  source.pc  ──→  Pro*C Precompiler  ──→  source.c  ──→  C Compiler  ──→  executable
  (C + SQL)        (convert SQL to       (pure C +       (gcc/cc)        (binary)
                    Oracle OCI calls)     OCI calls)
```

**Tại sao viễn thông Hàn dùng nhiều?**
- Hệ thống billing/charging **xây từ 2000s** → C/Pro\*C là lựa chọn tốt nhất thời đó
- **Performance cực cao** — C + truy vấn Oracle trực tiếp
- Chạy trên **Unix/AIX mainframe** — ổn định nhưng khó maintain
- Bây giờ cần **modernize** → chuyển sang Java vì: dễ recruit, dễ maintain, ecosystem lớn

---

### Câu M2: Cú pháp Pro*C cơ bản — đọc hiểu thế nào?

```c
/* Pro*C source file: billing_calc.pc */

#include <stdio.h>
#include <string.h>

/* Host variables — biến C dùng trong SQL */
EXEC SQL BEGIN DECLARE SECTION;
    char    user_id[20];
    long    call_duration;
    long    data_usage;
    double  total_charge;
    char    billing_date[11];
    int     process_count;
    VARCHAR err_msg[256];       /* VARCHAR — kiểu Oracle đặc biệt */
EXEC SQL END DECLARE SECTION;

/* SQLCA — SQL Communication Area (error handling) */
EXEC SQL INCLUDE SQLCA;

int main() {
    /* 1. Connect Oracle */
    EXEC SQL CONNECT :username IDENTIFIED BY :password;

    if (sqlca.sqlcode != 0) {
        printf("Connect failed: %s\n", sqlca.sqlerrm.sqlerrmc);
        return -1;
    }

    /* 2. Declare Cursor — giống ItemReader trong Spring Batch */
    EXEC SQL DECLARE usage_cursor CURSOR FOR
        SELECT user_id, call_duration, data_usage, billing_date
        FROM T_USAGE_HISTORY
        WHERE billing_date = :billing_date
          AND process_flag = 'N'
        ORDER BY user_id;

    EXEC SQL OPEN usage_cursor;

    /* 3. Fetch loop — giống chunk processing */
    process_count = 0;
    while (1) {
        EXEC SQL FETCH usage_cursor
            INTO :user_id, :call_duration, :data_usage, :billing_date;

        if (sqlca.sqlcode == 1403) break;  /* NOT FOUND = end of data */
        if (sqlca.sqlcode != 0) {
            printf("Fetch error: %d\n", sqlca.sqlcode);
            break;
        }

        /* 4. Process — giống ItemProcessor */
        total_charge = (call_duration * 1.5) + (data_usage * 0.01);

        /* 5. Insert result — giống ItemWriter */
        EXEC SQL INSERT INTO T_BILLING
            (user_id, total_charge, billing_date, status)
            VALUES (:user_id, :total_charge, :billing_date, 'CALCULATED');

        /* 6. Update flag */
        EXEC SQL UPDATE T_USAGE_HISTORY
            SET process_flag = 'Y'
            WHERE user_id = :user_id
              AND billing_date = :billing_date;

        process_count++;

        /* Commit mỗi 1000 records — giống chunk-size */
        if (process_count % 1000 == 0) {
            EXEC SQL COMMIT;
            printf("Committed %d records\n", process_count);
        }
    }

    EXEC SQL CLOSE usage_cursor;
    EXEC SQL COMMIT;  /* commit phần còn lại */
    EXEC SQL DISCONNECT;

    printf("Total processed: %d records\n", process_count);
    return 0;
}
```

---

### Câu M3: Mapping Pro*C → Java Batch như thế nào?

Bảng mapping chuyển đổi:

| Pro*C | Java / Spring Batch | Ghi chú |
|---|---|---|
| `EXEC SQL CONNECT` | `DataSource` (HikariCP) | Connection pooling tự động |
| `EXEC SQL DECLARE CURSOR` | `JdbcCursorItemReader` | Spring quản lý cursor |
| `EXEC SQL OPEN cursor` | Reader tự open khi Step bắt đầu | Lifecycle do Spring quản lý |
| `EXEC SQL FETCH cursor INTO` | `reader.read()` + `RowMapper` | Tự động map column → object |
| Logic tính toán trong C | `ItemProcessor.process()` | Business logic |
| `EXEC SQL INSERT/UPDATE` | `JdbcBatchItemWriter` | Batch insert hiệu quả |
| `EXEC SQL COMMIT` (mỗi N records) | Chunk commit (chunk-size = N) | Transaction per chunk |
| `sqlca.sqlcode` error check | Exception handling + Skip/Retry | Declarative error handling |
| Host variables (`:var`) | Java objects / DTO | Type-safe |
| `VARCHAR` | `String` | Tự động convert |
| `EXEC SQL INCLUDE SQLCA` | Spring exception translation | `DataAccessException` hierarchy |

```java
// Pro*C CURSOR → Java ItemReader
@Bean
@StepScope
public JdbcCursorItemReader<UsageRecord> usageReader(
        DataSource dataSource,
        @Value("#{jobParameters['billingDate']}") String billingDate) {

    return new JdbcCursorItemReaderBuilder<UsageRecord>()
            .name("usageReader")
            .dataSource(dataSource)
            // Pro*C: EXEC SQL DECLARE ... SELECT ... WHERE billing_date = :billing_date
            .sql("SELECT user_id, call_duration, data_usage, billing_date " +
                 "FROM T_USAGE_HISTORY " +
                 "WHERE billing_date = ? AND process_flag = 'N' " +
                 "ORDER BY user_id")
            .preparedStatementSetter(ps -> ps.setString(1, billingDate))
            // Pro*C: FETCH ... INTO :user_id, :call_duration, ...
            .rowMapper((rs, rowNum) -> new UsageRecord(
                    rs.getString("user_id"),
                    rs.getLong("call_duration"),
                    rs.getLong("data_usage"),
                    rs.getString("billing_date")))
            .fetchSize(1000)
            .build();
}

// Pro*C logic tính cước → Java Processor
@Component
public class BillingCalculator implements ItemProcessor<UsageRecord, BillingRecord> {
    @Override
    public BillingRecord process(UsageRecord usage) {
        // Pro*C: total_charge = (call_duration * 1.5) + (data_usage * 0.01);
        double totalCharge = (usage.getCallDuration() * 1.5)
                           + (usage.getDataUsage() * 0.01);
        return new BillingRecord(usage.getUserId(), totalCharge,
                                usage.getBillingDate(), "CALCULATED");
    }
}
```

---

### Câu M4: SQLCA là gì? Error handling trong Pro*C?

**SQLCA (SQL Communication Area)** là struct chứa thông tin kết quả sau mỗi câu SQL.

| Field | Ý nghĩa | Java tương đương |
|---|---|---|
| `sqlca.sqlcode` | 0 = OK, 1403 = NOT FOUND, < 0 = ERROR | `SQLException.getErrorCode()` |
| `sqlca.sqlerrm.sqlerrmc` | Nội dung lỗi (error message) | `SQLException.getMessage()` |
| `sqlca.sqlerrd[2]` | Số rows affected | `PreparedStatement.executeUpdate()` return |
| `sqlca.sqlwarn[0]` | 'W' nếu có warning | Logger warning |

```c
/* Pro*C error handling patterns */
EXEC SQL INSERT INTO T_BILLING VALUES (...);

if (sqlca.sqlcode != 0) {
    if (sqlca.sqlcode == -1) {
        /* ORA-00001: unique constraint violated — duplicate key */
        printf("Duplicate record, skipping\n");
    } else if (sqlca.sqlcode == -1403 || sqlca.sqlcode == 1403) {
        /* No data found */
        printf("No data\n");
    } else {
        /* Other error */
        printf("Error: %d - %s\n", sqlca.sqlcode, sqlca.sqlerrm.sqlerrmc);
        EXEC SQL ROLLBACK;
        exit(-1);
    }
}
```

**Mapping sang Java:**
```java
// Spring tự động translate SQLException → DataAccessException
try {
    jdbcTemplate.update(sql, params);
} catch (DuplicateKeyException e) {
    // ORA-00001 → DuplicateKeyException
    log.warn("Duplicate record, skipping: {}", e.getMessage());
} catch (DataAccessException e) {
    // Mọi DB error khác
    log.error("Database error: {}", e.getMessage());
    throw e;
}

// Trong Spring Batch — dùng Skip policy
.faultTolerant()
.skip(DuplicateKeyException.class)  // tương đương if sqlcode == -1 → skip
.skipLimit(100)
```

---

### Câu M5: Array Processing trong Pro*C là gì? Java tương đương?

**Array processing** = xử lý nhiều records trong 1 lần gọi SQL (bulk operation).

```c
/* Pro*C Array Insert — insert 100 records 1 lần */
EXEC SQL BEGIN DECLARE SECTION;
    char   user_id_arr[100][20];   /* array of 100 user_ids */
    double charge_arr[100];
    int    arr_size;
EXEC SQL END DECLARE SECTION;

/* Fill arrays */
arr_size = 100;
for (int i = 0; i < arr_size; i++) {
    strcpy(user_id_arr[i], /* ... */);
    charge_arr[i] = /* ... */;
}

/* Array insert — 100 records trong 1 round-trip */
EXEC SQL FOR :arr_size
    INSERT INTO T_BILLING (user_id, total_charge)
    VALUES (:user_id_arr, :charge_arr);

printf("Inserted: %d rows\n", sqlca.sqlerrd[2]);
```

**Java tương đương — Batch Insert:**
```java
// JdbcBatchItemWriter đã tự động batch insert
// Hoặc dùng JdbcTemplate.batchUpdate() trực tiếp:
jdbcTemplate.batchUpdate(
    "INSERT INTO T_BILLING (user_id, total_charge) VALUES (?, ?)",
    new BatchPreparedStatementSetter() {
        @Override
        public void setValues(PreparedStatement ps, int i) throws SQLException {
            ps.setString(1, records.get(i).getUserId());
            ps.setDouble(2, records.get(i).getTotalCharge());
        }
        @Override
        public int getBatchSize() {
            return records.size();  // tương đương arr_size
        }
    });
```

---

### Câu M6: Migration checklist — Quy trình chuyển đổi Pro*C → Java?

| Bước | Mô tả | Deliverable |
|---|---|---|
| **1. Phân tích** | Đọc code Pro*C, hiểu business logic, SQL, flow | Tài liệu phân tích (mapping document) |
| **2. Thiết kế** | Mapping Pro*C → Spring Batch components | Technical design document |
| **3. Tạo DTO** | Định nghĩa Java classes cho host variables | DTO / Record classes |
| **4. Implement Reader** | Convert CURSOR → ItemReader | Reader config |
| **5. Implement Processor** | Convert C logic → Java Processor | Processor class |
| **6. Implement Writer** | Convert INSERT/UPDATE → ItemWriter | Writer config |
| **7. Error handling** | Map sqlca.sqlcode → Skip/Retry policy | Fault tolerance config |
| **8. Testing** | So sánh output Pro*C vs Java (data comparison) | Test report |
| **9. Performance tuning** | Đảm bảo Java version không chậm hơn Pro*C | Performance benchmark |

> [!TIP]
> **Tip quan trọng khi migration:**
> - **Giữ nguyên SQL** — Nếu SQL trong Pro\*C đúng, copy sang Java y nguyên. Đừng "tối ưu" SQL khi migration.
> - **So sánh output** — Chạy cả 2 version (Pro\*C và Java) với cùng input data, diff kết quả.
> - **Chú ý data type** — C `long` (4/8 bytes) ≠ Java `long` (8 bytes); C `char[20]` → Java `String` (cẩn thận trailing spaces).

---

## 🎯 Bonus: Oracle Database nâng cao

> [!IMPORTANT]
> Pro\*C gắn chặt với **Oracle Database**. Phần này bổ sung kiến thức Oracle SQL/PL-SQL cần thiết cho dự án.

### Câu O1: MERGE statement (UPSERT) trong Oracle?

**MERGE** = INSERT nếu chưa có, UPDATE nếu đã tồn tại (idempotent — rất quan trọng cho batch).

```sql
-- MERGE (UPSERT) — rất phổ biến trong batch processing
MERGE INTO T_BILLING tgt
USING (
    SELECT 'USER001' AS user_id, 150.0 AS total_charge,
           '2026-08-01' AS billing_date
    FROM DUAL
) src
ON (tgt.user_id = src.user_id AND tgt.billing_date = src.billing_date)
WHEN MATCHED THEN
    UPDATE SET tgt.total_charge = src.total_charge,
               tgt.updated_at = SYSDATE
WHEN NOT MATCHED THEN
    INSERT (user_id, total_charge, billing_date, created_at)
    VALUES (src.user_id, src.total_charge, src.billing_date, SYSDATE);
```

**Tại sao dùng MERGE trong batch?**
- Job restart → insert lại record đã insert → lỗi duplicate key
- MERGE giải quyết: nếu đã có → update, chưa có → insert
- → **Idempotent**: chạy bao nhiêu lần cũng cho kết quả giống nhau

---

### Câu O2: Oracle Cursor — FOR loop vs BULK COLLECT?

```sql
-- Cách 1: Cursor FOR loop — đơn giản nhưng chậm (row-by-row)
BEGIN
    FOR rec IN (SELECT user_id, total_charge FROM T_BILLING
                WHERE status = 'CALCULATED')
    LOOP
        -- Xử lý từng record → context switch giữa SQL engine và PL/SQL engine
        UPDATE T_BILLING SET status = 'INVOICED'
        WHERE user_id = rec.user_id;
    END LOOP;
END;

-- Cách 2: BULK COLLECT + FORALL — nhanh gấp nhiều lần
DECLARE
    TYPE t_user_ids IS TABLE OF T_BILLING.user_id%TYPE;
    v_user_ids t_user_ids;
BEGIN
    -- BULK COLLECT: đọc tất cả vào memory 1 lần
    SELECT user_id BULK COLLECT INTO v_user_ids
    FROM T_BILLING
    WHERE status = 'CALCULATED';

    -- FORALL: update tất cả trong 1 round-trip
    FORALL i IN 1..v_user_ids.COUNT
        UPDATE T_BILLING SET status = 'INVOICED'
        WHERE user_id = v_user_ids(i);

    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Updated: ' || SQL%ROWCOUNT || ' rows');
END;

-- Cách 3: BULK COLLECT với LIMIT (cho data lớn — tránh OOM)
DECLARE
    CURSOR c_billing IS
        SELECT user_id FROM T_BILLING WHERE status = 'CALCULATED';
    TYPE t_user_ids IS TABLE OF T_BILLING.user_id%TYPE;
    v_user_ids t_user_ids;
    v_limit CONSTANT PLS_INTEGER := 10000;
BEGIN
    OPEN c_billing;
    LOOP
        FETCH c_billing BULK COLLECT INTO v_user_ids LIMIT v_limit;
        EXIT WHEN v_user_ids.COUNT = 0;

        FORALL i IN 1..v_user_ids.COUNT
            UPDATE T_BILLING SET status = 'INVOICED'
            WHERE user_id = v_user_ids(i);

        COMMIT;  -- commit mỗi batch
    END LOOP;
    CLOSE c_billing;
END;
```

> [!TIP]
> **BULK COLLECT + FORALL** giảm context switch giữa SQL engine và PL/SQL engine → nhanh hơn **10–50x** so với row-by-row processing.

---

### Câu O3: Oracle Hints — tối ưu query cho batch?

| Hint | Mục đích | Dùng khi |
|---|---|---|
| `/*+ FULL(t) */` | Force full table scan | Batch đọc toàn bộ bảng |
| `/*+ INDEX(t idx_name) */` | Force dùng index cụ thể | Optimizer chọn sai index |
| `/*+ PARALLEL(t, 4) */` | Parallel execution | Table lớn, batch processing |
| `/*+ APPEND */` | Direct-path insert (bypass buffer cache) | Bulk insert nhanh |
| `/*+ USE_HASH(a b) */` | Force hash join | Join bảng lớn |
| `/*+ LEADING(a b) */` | Force join order | Optimizer chọn sai thứ tự join |

```sql
-- Batch processing query với hints
SELECT /*+ PARALLEL(u, 4) FULL(u) */
       user_id, call_duration, data_usage
FROM T_USAGE_HISTORY u
WHERE billing_date = '2026-08-01'
  AND process_flag = 'N';

-- Direct-path insert (nhanh hơn conventional insert)
INSERT /*+ APPEND */ INTO T_BILLING_ARCHIVE
SELECT * FROM T_BILLING WHERE billing_date < '2026-01-01';
COMMIT;  -- PHẢI commit sau APPEND hint

-- Trong Java / Spring Batch:
@Bean
public JdbcCursorItemReader<UsageRecord> readerWithHint(DataSource ds) {
    return new JdbcCursorItemReaderBuilder<UsageRecord>()
            .sql("SELECT /*+ PARALLEL(u, 4) */ user_id, call_duration " +
                 "FROM T_USAGE_HISTORY u WHERE billing_date = ?")
            .dataSource(ds)
            .build();
}
```

---

### Câu O4: Partition Table trong Oracle — tại sao quan trọng cho batch?

**Partitioning** chia bảng lớn thành nhiều phần nhỏ (partitions) dựa trên giá trị cột.

```sql
-- Range Partitioning theo billing_date — phổ biến nhất cho batch
CREATE TABLE T_USAGE_HISTORY (
    user_id       VARCHAR2(20),
    call_duration NUMBER,
    data_usage    NUMBER,
    billing_date  DATE,
    process_flag  CHAR(1) DEFAULT 'N'
)
PARTITION BY RANGE (billing_date) (
    PARTITION p_202607 VALUES LESS THAN (DATE '2026-08-01'),
    PARTITION p_202608 VALUES LESS THAN (DATE '2026-09-01'),
    PARTITION p_202609 VALUES LESS THAN (DATE '2026-10-01'),
    PARTITION p_max    VALUES LESS THAN (MAXVALUE)
);

-- Query chỉ quét partition liên quan → cực nhanh!
SELECT * FROM T_USAGE_HISTORY
WHERE billing_date BETWEEN DATE '2026-08-01' AND DATE '2026-08-31';
-- Oracle tự động chỉ scan partition p_202608 → PARTITION PRUNING

-- Xóa data cũ siêu nhanh — DROP partition thay vì DELETE
ALTER TABLE T_USAGE_HISTORY DROP PARTITION p_202607;
-- Nhanh hơn DELETE triệu records gấp hàng nghìn lần!
```

**Lợi ích cho batch processing:**

| Lợi ích | Giải thích |
|---|---|
| **Partition pruning** | Query chỉ scan partition cần thiết → nhanh hơn rất nhiều |
| **Parallel partition scan** | Mỗi partition scan trên 1 thread riêng |
| **Partition-wise join** | Join 2 bảng partitioned cùng key → mỗi partition join riêng |
| **Easy archiving** | Drop partition = xóa data cũ instantly |
| **Independent maintenance** | Rebuild index, gather stats per partition |

---

### Câu O5: Sequence, ROWNUM, và ROWID trong Oracle?

```sql
-- Sequence — tạo ID tự tăng (thay vì auto-increment của MySQL)
CREATE SEQUENCE SEQ_BILLING_ID
    START WITH 1
    INCREMENT BY 1
    CACHE 1000           -- CACHE quan trọng cho batch performance!
    NOCYCLE;

-- Sử dụng trong INSERT
INSERT INTO T_BILLING (billing_id, user_id, total_charge)
VALUES (SEQ_BILLING_ID.NEXTVAL, 'USER001', 150.0);

-- ROWNUM — giới hạn kết quả (tương đương LIMIT trong MySQL)
SELECT * FROM (
    SELECT user_id, total_charge, ROWNUM AS rn
    FROM T_BILLING
    WHERE status = 'CALCULATED'
    ORDER BY total_charge DESC
) WHERE rn <= 100;  -- top 100

-- Oracle 12c+: FETCH FIRST (cú pháp chuẩn SQL, dễ đọc hơn)
SELECT user_id, total_charge
FROM T_BILLING
WHERE status = 'CALCULATED'
ORDER BY total_charge DESC
FETCH FIRST 100 ROWS ONLY;

-- ROWID — địa chỉ vật lý của row (nhanh nhất để access 1 row)
SELECT ROWID, user_id FROM T_BILLING WHERE user_id = 'USER001';
-- ROWID dùng trong batch để update nhanh (tránh index lookup):
UPDATE T_BILLING SET status = 'INVOICED'
WHERE ROWID = 'AAAoR5AAEAAAqGsAAA';  -- truy cập trực tiếp, không qua index
```

> [!TIP]
> **Sequence CACHE:** Trong batch insert, luôn set `CACHE` lớn (100–1000). Mỗi lần hết cache, Oracle phải ghi vào redo log để lấy batch NEXTVAL mới → bottleneck nếu CACHE quá nhỏ.

---

### Câu O6: Oracle PL/SQL cơ bản — Stored Procedure cho batch?

```sql
-- Stored Procedure tính cước — có thể được gọi từ Java
CREATE OR REPLACE PROCEDURE SP_CALC_BILLING (
    p_billing_date  IN  DATE,
    p_result_count  OUT NUMBER,
    p_error_code    OUT NUMBER,
    p_error_msg     OUT VARCHAR2
) IS
    v_commit_count  NUMBER := 0;
    v_total_count   NUMBER := 0;
BEGIN
    p_error_code := 0;
    p_error_msg  := 'SUCCESS';

    FOR rec IN (
        SELECT user_id, call_duration, data_usage
        FROM T_USAGE_HISTORY
        WHERE billing_date = p_billing_date
          AND process_flag = 'N'
    ) LOOP
        INSERT INTO T_BILLING (user_id, total_charge, billing_date, status)
        VALUES (rec.user_id,
                (rec.call_duration * 1.5) + (rec.data_usage * 0.01),
                p_billing_date,
                'CALCULATED');

        UPDATE T_USAGE_HISTORY
        SET process_flag = 'Y'
        WHERE user_id = rec.user_id
          AND billing_date = p_billing_date;

        v_total_count := v_total_count + 1;
        v_commit_count := v_commit_count + 1;

        IF v_commit_count >= 1000 THEN
            COMMIT;
            v_commit_count := 0;
        END IF;
    END LOOP;

    COMMIT;
    p_result_count := v_total_count;

EXCEPTION
    WHEN OTHERS THEN
        ROLLBACK;
        p_error_code := SQLCODE;
        p_error_msg  := SQLERRM;
END;
/

-- Gọi từ Java:
```

```java
// Gọi Stored Procedure từ Java (Spring JdbcTemplate)
@Repository
public class BillingProcedureCaller {

    private final JdbcTemplate jdbcTemplate;

    public int callCalcBilling(LocalDate billingDate) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
                .withProcedureName("SP_CALC_BILLING")
                .declareParameters(
                        new SqlParameter("p_billing_date", Types.DATE),
                        new SqlOutParameter("p_result_count", Types.NUMERIC),
                        new SqlOutParameter("p_error_code", Types.NUMERIC),
                        new SqlOutParameter("p_error_msg", Types.VARCHAR)
                );

        Map<String, Object> result = jdbcCall.execute(
                Map.of("p_billing_date", Date.valueOf(billingDate)));

        int errorCode = ((Number) result.get("p_error_code")).intValue();
        if (errorCode != 0) {
            throw new RuntimeException("SP Error: " + result.get("p_error_msg"));
        }

        return ((Number) result.get("p_result_count")).intValue();
    }
}

// Gọi SP trong Spring Batch Tasklet
@Bean
public Step storedProcStep(JobRepository jobRepository, PlatformTransactionManager txManager) {
    return new StepBuilder("spStep", jobRepository)
            .tasklet((contribution, chunkContext) -> {
                String billingDate = chunkContext.getStepContext()
                        .getJobParameters().get("billingDate").toString();
                int count = billingProcedureCaller.callCalcBilling(
                        LocalDate.parse(billingDate));
                log.info("SP processed {} records", count);
                return RepeatStatus.FINISHED;
            }, txManager)
            .build();
}
```

---

### Câu O7: Oracle Data Types thường gặp trong Pro*C → Java mapping?

| Oracle Type | Pro*C (C Type) | Java Type | Lưu ý |
|---|---|---|---|
| `NUMBER` | `int`, `long`, `double` | `Integer`, `Long`, `BigDecimal` | Dùng `BigDecimal` cho tiền tệ |
| `VARCHAR2(n)` | `char[n+1]` | `String` | Pro*C pad spaces, Java không |
| `CHAR(n)` | `char[n+1]` | `String` | Luôn fixed-length, Java cần `.trim()` |
| `DATE` | `char[20]` / `VARCHAR` | `LocalDate` / `LocalDateTime` | Oracle DATE có cả time component |
| `TIMESTAMP` | `VARCHAR` | `LocalDateTime` | Precision đến nanosecond |
| `CLOB` | Không trực tiếp | `String` / `Clob` | Large text data |
| `BLOB` | `unsigned char[]` | `byte[]` / `Blob` | Binary data |
| `NUMBER(1)` (flag) | `int` / `char` | `boolean` | `1/0` hoặc `'Y'/'N'` |

> [!WARNING]
> **Cẩn thận khi migration:**
> - Pro*C `CHAR(10)` → `"ABC       "` (padded with spaces) → Java `String.trim()` cần thiết
> - Pro*C `NUMBER` không có precision → Java dùng `BigDecimal` an toàn nhất
> - Oracle `DATE` chứa cả giờ phút giây → dùng `LocalDateTime` thay vì `LocalDate` nếu cần

---

### Câu O8: Explain Plan — đọc execution plan thế nào?

```sql
-- Xem execution plan
EXPLAIN PLAN FOR
SELECT u.user_id, u.call_duration, b.total_charge
FROM T_USAGE_HISTORY u
JOIN T_BILLING b ON u.user_id = b.user_id
WHERE u.billing_date = DATE '2026-08-01'
  AND u.process_flag = 'N';

-- Hiển thị plan
SELECT * FROM TABLE(DBMS_XPLAN.DISPLAY());
```

```
-------------------------------------------------------------------
| Id | Operation                    | Name       | Rows | Cost |
-------------------------------------------------------------------
|  0 | SELECT STATEMENT             |            | 1000 |  245 |
|  1 |  HASH JOIN                   |            | 1000 |  245 |
|  2 |   TABLE ACCESS BY INDEX ROWID| T_USAGE    |  500 |  123 |
|* 3 |    INDEX RANGE SCAN          | IDX_DATE   |  500 |   10 |
|  4 |   TABLE ACCESS FULL          | T_BILLING  | 5000 |  122 |
-------------------------------------------------------------------

Predicate Information:
  3 - access("U"."BILLING_DATE"=DATE '2026-08-01'
             AND "U"."PROCESS_FLAG"='N')
```

**Cách đọc execution plan:**

| Thuật ngữ | Ý nghĩa | Tốt / Xấu |
|---|---|---|
| `TABLE ACCESS FULL` | Full table scan | ⚠️ Xấu cho OLTP, OK cho batch lớn |
| `INDEX RANGE SCAN` | Scan một phần index | ✅ Tốt — sử dụng index hiệu quả |
| `INDEX UNIQUE SCAN` | Tìm chính xác 1 row qua unique index | ✅ Tốt nhất |
| `HASH JOIN` | Join bằng hash table | ✅ Tốt cho bảng lớn |
| `NESTED LOOPS` | Join kiểu loop trong loop | ✅ Tốt khi driving table nhỏ |
| `SORT MERGE JOIN` | Sort cả 2 bảng rồi merge | ⚠️ Tốn memory nếu data lớn |
| `Cost` | Ước lượng chi phí (thấp hơn = tốt hơn) | So sánh tương đối |
| `Rows` | Ước lượng số rows xử lý | Nếu sai lệch nhiều → cần gather stats |

---

### Câu O9: Oracle-specific SQL thường gặp trong Pro*C?

```sql
-- DECODE — if-else inline (Oracle-specific, dùng CASE thay thế chuẩn hơn)
SELECT user_id,
       DECODE(status, 'A', 'Active', 'I', 'Inactive', 'Unknown') AS status_text
FROM T_USERS;

-- NVL — thay thế NULL (tương đương COALESCE chuẩn SQL)
SELECT NVL(phone_number, 'N/A') FROM T_USERS;
SELECT NVL2(phone_number, 'Has phone', 'No phone') FROM T_USERS;

-- SYSDATE — ngày hiện tại
SELECT SYSDATE FROM DUAL;
SELECT SYSDATE - 1 FROM DUAL;   -- hôm qua
SELECT ADD_MONTHS(SYSDATE, -3) FROM DUAL;  -- 3 tháng trước

-- TO_DATE / TO_CHAR — convert date
SELECT TO_DATE('2026-08-01', 'YYYY-MM-DD') FROM DUAL;
SELECT TO_CHAR(SYSDATE, 'YYYYMMDD HH24:MI:SS') FROM DUAL;

-- DUAL — dummy table (Oracle-specific)
SELECT 1 + 1 FROM DUAL;  -- = 2
SELECT SEQ_ID.NEXTVAL FROM DUAL;

-- CONNECT BY — hierarchical query (Oracle-specific)
-- Tạo dãy số 1-100:
SELECT LEVEL AS num FROM DUAL CONNECT BY LEVEL <= 100;

-- Listagg — aggregate strings (Oracle 11g+)
SELECT department,
       LISTAGG(employee_name, ', ') WITHIN GROUP (ORDER BY employee_name) AS members
FROM T_EMPLOYEES
GROUP BY department;

-- Analytic Functions (Window Functions) — rất phổ biến trong billing
SELECT user_id, billing_date, total_charge,
       SUM(total_charge) OVER (PARTITION BY user_id ORDER BY billing_date) AS running_total,
       ROW_NUMBER() OVER (PARTITION BY user_id ORDER BY billing_date DESC) AS rn,
       LAG(total_charge) OVER (PARTITION BY user_id ORDER BY billing_date) AS prev_charge
FROM T_BILLING;
```

---

### Câu O10: Connection Pool và Oracle — cấu hình cho batch?

```yaml
# application.yml — Spring Boot + HikariCP + Oracle
spring:
  datasource:
    url: jdbc:oracle:thin:@//hostname:1521/SERVICE_NAME
    username: batch_user
    password: ${DB_PASSWORD}
    driver-class-name: oracle.jdbc.OracleDriver
    hikari:
      maximum-pool-size: 10        # batch thường cần ít connection hơn web app
      minimum-idle: 2
      connection-timeout: 30000    # 30s
      idle-timeout: 600000         # 10 minutes
      max-lifetime: 1800000        # 30 minutes
      pool-name: BatchPool
      # Oracle-specific
      data-source-properties:
        oracle.jdbc.defaultRowPrefetch: 1000    # tương đương fetchSize
        oracle.net.CONNECT_TIMEOUT: 10000
        oracle.jdbc.ReadTimeout: 300000         # 5 min — batch query có thể lâu
```

```java
// Monitoring connection pool trong batch
@Component
public class PoolMonitorListener implements JobExecutionListener {
    private final HikariDataSource dataSource;

    @Override
    public void beforeJob(JobExecution jobExecution) {
        log.info("Pool active: {}, idle: {}, total: {}",
                dataSource.getHikariPoolMXBean().getActiveConnections(),
                dataSource.getHikariPoolMXBean().getIdleConnections(),
                dataSource.getHikariPoolMXBean().getTotalConnections());
    }

    @Override
    public void afterJob(JobExecution jobExecution) {
        log.info("Job {} finished: {}, duration: {}s",
                jobExecution.getJobInstance().getJobName(),
                jobExecution.getStatus(),
                Duration.between(jobExecution.getStartTime(),
                        jobExecution.getEndTime()).getSeconds());
    }
}
```

---

## 📝 Tổng Kết

| Chủ đề | Câu | Nội dung chính |
|---|---|---|
| Java Core & OOP | 1 – 10 | OOP 4 trụ cột, String, final, static, equals/hashCode |
| Collection Framework | 11 – 20 | ArrayList, LinkedList (chi tiết), HashMap, ConcurrentHashMap |
| Concurrency | 21 – 30 | synchronized, volatile, CAS, Thread pool, Virtual Threads |
| JVM & Memory | 31 – 40 | JVM architecture, GC, Stack/Heap, Memory leak |
| Spring Framework | 41 – 50 | IoC, DI, Bean lifecycle, AOP, Spring Boot |
| Spring Security | 51 – 60 | JWT, OAuth2, CSRF, CORS, BCrypt |
| JPA & Hibernate | 61 – 70 | ORM, N+1 Problem, Lazy/Eager, Cascade |
| Transaction | 71 – 80 | ACID, Propagation, Isolation, Locking |
| Database & SQL | 81 – 90 | Index, JOIN, Normalization, Connection Pool |
| Microservice | 91 – 100 | Saga, Redis, CI/CD, Idempotency |
| **DDD** | Bonus | Ubiquitous Language, Bounded Context, Aggregate, Entity, Value Object |
| **TDD** | Bonus | Red-Green-Refactor, JUnit 5, Mockito, Test Pyramid |
| 🎯 **Spring Batch** | B1 – B10 | Chunk processing, Reader/Processor/Writer, Skip/Retry, Parallel, Scheduling |
| 🎯 **Pro*C Migration** | M1 – M6 | Pro*C syntax, SQLCA, Mapping Pro*C → Java, Array processing, Checklist |
| 🎯 **Oracle Database** | O1 – O10 | MERGE, BULK COLLECT, Hints, Partition, PL/SQL, Execution Plan |

> [!TIP]
> **Mẹo ôn thi:**
> 1. 📖 Đọc hiểu concept → giải thích bằng lời như đang giải thích cho đồng nghiệp
> 2. ⌨️ Gõ lại ví dụ code — không copy paste
> 3. 🔗 Liên kết các concept với nhau (VD: HashMap → hashCode → equals → collision)
> 4. 🆕 Nắm các tính năng Java mới (Records, Virtual Threads, Pattern Matching)
> 5. 💻 Practice coding interview trên LeetCode/HackerRank
> 6. 🏗️ Thực hành DDD bằng cách thiết kế domain model cho 1 bài toán thực tế
> 7. 🧪 Áp dụng TDD cho mọi feature mới — viết test trước, code sau
> 8. 🎯 **Dự án LG U+:** Tập trung ôn Spring Batch + Oracle SQL + đọc hiểu Pro*C
> 9. 📊 **Migration:** Luyện mapping Pro*C cursor → Spring Batch Reader, C logic → Processor
> 10. 🗄️ **Oracle:** Nắm vững MERGE, Partition, Execution Plan, PL/SQL stored procedure
