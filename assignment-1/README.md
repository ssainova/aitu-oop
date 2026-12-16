# ASSIGNMENT 1

UML class diagram:

```mermaid
classDiagram
    class Student {
        - String name
        - int bagSize
        + Student(String name, int bagSize)
        + setBagSize(int size) void
        + getName() String
        + getBagSize() int
    }

    class Locker {
        - int number
        - int size
        - Student owner
        + Locker(int number, int size)
        + isFree() boolean
        + getNumber() int
        + getSize() int
        + getOwner() Student
        + put(Student student) void
        + take() Student
        + getEmptySpace() int
        + toString() String
    }

    class LockerRoom {
        - Locker[] lockers
        - int count
        + LockerRoom(int capacity)
        + addLocker(int size) void
        + put(Student student) Locker
        + take(String name) Locker
        + findLockerByStudent(String name) Locker
        + printStatus() void
        + printReport() void
    }

    class Main {
        + main(String[] args)$ void
    }

    class TestRunner {
        + main(String[] args)$ void
        - printRow(int num, String input, String expected, String actual)$ void
    }

    LockerRoom "1" *-- "1..*" Locker : contains
    Locker "0..*" o-- "0..1" Student : holds bag of
    Main ..> LockerRoom : uses
    Main ..> Student : creates
    TestRunner ..> LockerRoom : tests
```