# Java Multithreading Concept

This repository contains a small Java example that demonstrates:

- creating multiple threads
- coordinating work with `join()`
- updating shared state safely with `AtomicInteger`

## Example

Source file:

`/home/runner/work/java-multithreading-concept/java-multithreading-concept/src/main/java/com/mddanishali/multithreading/MultithreadingDemo.java`

## Run locally

```bash
javac -d out src/main/java/com/mddanishali/multithreading/MultithreadingDemo.java
java -cp out com.mddanishali.multithreading.MultithreadingDemo
```

Expected behavior:

- worker threads run in parallel
- each worker reports when it completes
- the final counter value matches the total work done
