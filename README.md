# DSA

My data structures, algorithms and operating systems practice, mostly in Java.

| Folder | Contents |
|---|---|
| [`DAALab/`](DAALab) | Design and analysis of algorithms: sorting, shortest paths, spanning trees, dynamic programming, max flow, N-Queens, TSP and more |
| [`OSLab/`](OSLab) | Operating systems: CPU scheduling, threads, synchronization, Banker's algorithm, paging and page replacement |
| [`STS/`](STS) | Coding problems: arrays, strings, searching, backtracking and recursion |

`DAALab/` also has two subfolders: `Generalized Codes/` and `Question List/`.

## Running a program

With a JDK installed, run a single Java file directly (Java 11 or newer):

```
java STS/QuickSort.java
```

For the C programs, use GCC on Linux:

```
gcc OSLab/Part1/09_MultithreadingPthread.c -o pthread_demo -pthread
./pthread_demo
```

The lab folders have their own notes: [OS Lab part 1](OSLab/Part1/README.txt) and [part 2](OSLab/part2/README.txt).
