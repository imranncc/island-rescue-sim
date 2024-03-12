# Recheck a saved trip

Compile with `javac --release 17 -d OUT src/*.java` in a disposable copy.

```sh
java -cp OUT TripFile capture 'SHOAL1 C? 11 2 2,3,1'
java -cp OUT TripFile inspect < examples/receipt.txt
java -cp OUT TripFile exact < examples/receipt.txt
```

The header gives version, slash-separated rows, budget, missed attempts and the [fare profile](Fares.md). The rest follows the [event contract](Format.md). Use printable ASCII and LF or CRLF. The first line allows 1440 characters, each other line 64. The record allows 103076 lines in total.

Inspect checks the ledger and declared misses. Exact also compares the engine's decisions. Both should report eleven spent and zero left. In a copy, change the tile in the MISS row from 1 to 0. Both checks should reject the altered trip. Exit 2 indicates invalid input. Discard partial output on exit 3. A valid record does not establish who wrote it.
