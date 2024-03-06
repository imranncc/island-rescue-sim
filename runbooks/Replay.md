# Diagnose a trip

1. Run ./demo.sh. Expect two MISS events at tile 2 and one safe traveler. On a build failure check java and javac versions, temporary directory permissions and symbolic link support.
2. For exit 2, replace the input with examples/cove.txt and use 8 moves. Check row widths and the single camp before restoring a custom map. For exit 3 discard partial output and rerun with a writable destination.
3. For FAULT remove the miss list. For LIMIT increase the budget by one and compare the first different move. For CLEAR check whether water isolates the missing tile.
4. Stop on a negative balance, a jump across water, early safe credit or a missing terminal event. Keep a minimal fictional map, arguments and first unexpected line. Restart from the original map. A run stores no checkpoints.

For paid trips keep the fourth argument with the trace. Check the closing fee first, then count every MISS as a paid attempt. A party can be safe after FAULT if it reached camp earlier. If an expected DROP is missing, check capacity and confirm that the trip reached the pickup. A zero balance after an exact return is valid.

If the workshop differs, compare the first eleven lines against examples/thresholds.txt. Verify the seed and dimensions before comparing tile numbers. Stop on any disagreement between the ledger and the saved output. Preserve the original fictional fixture and record the first differing line in the report.
