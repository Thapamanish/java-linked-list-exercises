# Java Linked List Exercises

**Status** · Retired practice repository, preserved as a reference.

Eleven standalone Java exercises for practicing singly linked lists. They cover reversal, finding and removing nodes, merging sorted lists, detecting cycles, and reversing nodes in groups.

Start with [reversing a list](LinkedList/01.Reverse.java), then browse the [full exercise folder](LinkedList). Compile one exercise at a time because several files use the same helper class names.

## Try the reversal example

Verified on JDK 21.

```sh
out=$(mktemp -d)
javac -d "$out" LinkedList/01.Reverse.java
java -cp "$out" Main
```

```text
10 20 30 40 50 60
60 50 40 30 20 10
```

For broader practice, see the [Java DSA Question Bank](https://github.com/Thapamanish/java-dsa-question-bank).
