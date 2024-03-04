# Diagnose a trip

1. Run ./demo.sh. Expect two MISS events at tile 2 and one safe traveler. On a build failure check java and javac versions, temporary directory permissions and symbolic link support.
2. For exit 2, replace the input with examples/cove.txt and use 8 moves. Check row widths and the single camp before restoring a custom map. For exit 3 discard partial output and rerun with a writable destination.
3. For FAULT remove the miss list. For LIMIT increase the budget by one and compare the first different move. For CLEAR check whether water isolates the missing tile.
4. Stop on a negative balance, a jump across water, early safe credit or a missing terminal event. Keep a minimal fictional map, arguments and first unexpected line. Restart from the original map. A run stores no checkpoints.
