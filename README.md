# Simulation lab - Java (one task per week)

| Folder | Task | Points | Method |
|---|---|---|---|
| Week09/Task27 | 27 | 4 | Composition method |
| Week10/Task28 | 28 | 4 | Convolution method |
| Week11/Task33 | 33 | 3 | Poisson process trajectory |

Each task is the highest-scoring one of its block in the lab book
(tasks 21-29 for weeks IX-X: tasks 27 and 28 are worth 4 points; tasks 30-33 for week XI: task 33 is worth 3).

## Run one task
```
cd Week09/Task27
javac Task27.java
java Task27
```
Or double-click `run.bat` (Windows) / run `./run.sh` (Linux, macOS) inside the task folder.
Run all three: `run_all.bat` or `./run_all.sh`. Needs JDK 8 or newer.

Each program prints sample values and compares the empirical result over 1,000,000 samples
with the theoretical value.

Note: in Task 27 the text says "sum p_j = q"; it is treated as sum p_j = 1.
